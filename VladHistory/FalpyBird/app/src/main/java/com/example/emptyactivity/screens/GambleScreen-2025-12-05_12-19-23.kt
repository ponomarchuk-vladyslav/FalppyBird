package com.example.emptyactivity.screens
// Main Code: Greg & Vlad
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults.cardColors
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.emptyactivity.LocalCoinsViewModel
import com.example.emptyactivity.LocalNavController
import com.example.emptyactivity.R
import com.example.emptyactivity.Routes
import com.example.emptyactivity.entities.Bird
import com.example.emptyactivity.factories.AuthViewModelFactory
import com.example.emptyactivity.helpers.Location
import com.example.emptyactivity.items.CoinDisplay
import com.example.emptyactivity.items.CoinsWithViewModel
import com.example.emptyactivity.sealedClasses.BirdColor
import com.example.emptyactivity.sprites.SpriteFactory
import com.example.emptyactivity.sprites.SpriteFactory.renderBackgroundHorizontalFill
import com.example.emptyactivity.sprites.SpriteFactory.renderSprite
import com.example.emptyactivity.viewModels.AuthViewModel
import kotlin.math.abs
import kotlin.random.Random

@Composable
fun GambleScreen(authViewModel: AuthViewModel = viewModel(factory = AuthViewModelFactory())) {
    val nav = LocalNavController.current
    val spriteSheet = ImageBitmap.imageResource(R.drawable.flappybird)
    val coinsViewModel = LocalCoinsViewModel.current

    val coinsToRoll = 150

    var showInsufficientCoinsMessage by rememberSaveable { mutableStateOf(false) }

    var showAlreadyHaveBirdMessage by rememberSaveable { mutableStateOf(false) }

    // To see if the screen is currently rolling or not.
    var isRolling by rememberSaveable { mutableStateOf(false) }

    val weightedBirdColors = listOf(
        WeightedBirdColor(BirdColor.Red, 1.0),
        WeightedBirdColor(BirdColor.Yellow, 1.0),
        WeightedBirdColor(BirdColor.Blue, 1.0)
    )

    // List of all possible bird colors to roll at the moment.
    // Add more colors to this list if we add more colors later
    val possibleBirdColors: List<BirdColor> = listOf(
        BirdColor.Red,
        BirdColor.Yellow,
        BirdColor.Blue
    )

    val amountOfBirdsInList: Int = 19

    // Generate a list of random Birds to roll
    val birdsToRoll: SnapshotStateList<Bird> = remember { mutableStateListOf<Bird>() }


    val displayMetrics = LocalContext.current.resources.displayMetrics

    val screenHeight = displayMetrics.heightPixels

    val screenWidth = displayMetrics.widthPixels

    // A list of DrawScopes used to render the background and the birds
    var thingsToDraw by remember {
        mutableStateOf(
            listOf<DrawScope.() -> Unit>()
        )
    }

    // Keeps track of whether the rolled stopped or not, meaning stuff needs to happen after
    // the roll stopped
    var stoppedRolling by rememberSaveable { mutableStateOf(false) }

    // Copied from GameScreen
    // Basically, updates and renders all the birds from the rolling
    LaunchedEffect(isRolling) {
        if (!isRolling) return@LaunchedEffect

        if (birdsToRoll.isEmpty()) {
            // Add a certain amount of birds to the list
            birdsToRoll.addAll( makeRandomBirds(
                    amountOfBirdsInList,
                    screenHeight,
                    possibleBirdColors
                )
            )
        }

        var lastTime = 0L

        // Whether or not to start slowing down the birds (reached a high enough speed)
        var shouldSlowDown = false

        while (true) {
            withFrameNanos { time ->
                if (lastTime != 0L) {
                    // Get the difference between now and the last time this was run.
                    // Basically, it compensates for lower-end machines, making everything
                    // look relatively smooth no matter how performant the machine is.
                    val deltaTime = (time - lastTime) / 1_000_000_000f // seconds

                    // Update each bird in the roll list
                    birdsToRoll.forEach { bird ->
                        bird.update(deltaTime)
                    }

                    // After the birds reach a certain velocity, make their movements slow down
                    if (birdsToRoll[0].velocity >= 750f) {
                        birdsToRoll.forEach { bird ->
                            bird.gravity = 0f

                            shouldSlowDown = true
                        }
                    }

                    // If the birds reached a high enough speed, slow them down
                    if (shouldSlowDown) {
                        birdsToRoll.forEach { bird ->
                            // I played around with this number until I got one that stops
                            // perfectly in the center of the bordered card
                            bird.velocity -= 2.5f
                        }
                    }

                    // If the birds have stopped moving, it is no longer rolling.
                    if (birdsToRoll[0].velocity <= 0) {
                        isRolling = false

                        stoppedRolling = true

                        return@withFrameNanos
                    }

                    // A list to hold everything that is needed to be drawn
                    val output = mutableListOf<DrawScope.() -> Unit>()

                    // After updating each bird, now render each bird in the roll list
                    // I decided not to include both the update and render one after the other,
                    // because I think it might work weird if the update takes a bit long and not
                    // all birds are rendered at the same time because of it.
                    birdsToRoll.forEach { bird ->
                        bird.render(spriteSheet).forEach { birdThing ->
                            output += birdThing
                        }
                    }

                    thingsToDraw = output
                }

                lastTime = time
            }
        }
    }

    LaunchedEffect(stoppedRolling) {
        if(stoppedRolling) {
            // Get the closest bird to the center of the screen, which means it is the bird
            // that you got.
            val closestBird = findClosestBird(birdsToRoll, screenWidth / 2)

            // Current user is set in login no matter which option the user chose,
            // so it is not null
            val currentUser = authViewModel.currentUser().value!!

            // If the user already has this bird
            if (currentUser.unlockedSkins.containsValue(closestBird.birdColor.javaClass.name)) {
                // Show them a message about how they already have the bird.
                // If we choose to give them a different reward later, this is where it would go
                showAlreadyHaveBirdMessage = true
            } else {
                authViewModel.updateUnlockedSkins(closestBird.birdColor)
            }

            birdsToRoll.clear()

            stoppedRolling = false
        } else {
            return@LaunchedEffect
        }
    }

    Box (modifier = Modifier.fillMaxSize()) {
        Canvas(Modifier.fillMaxSize()){
            renderBackgroundHorizontalFill(spriteSheet = spriteSheet, sprite = SpriteFactory.BG_NIGHT, UseGround = false)

            // Basically, this draws all things to draw on the canvas.
            // The things to draw for this screen are only the background
            // and the birds in the roll list
            thingsToDraw.forEach { thing ->
                thing(this)
            }
        }

        if (!isRolling) {
            // These three composables before the Column are the things to see at the top of the screen.
            // I tried making them a Row, but then they would not align correctly.
            IconButton(onClick = {
                nav.popBackStack()
            }, modifier = Modifier.padding(8.dp)) {
                Icon(
                    Icons.Default.ArrowBack,
                    contentDescription = "Back"
                )
            }
        }

        Card(modifier = Modifier.align(Alignment.TopCenter).padding(16.dp)){
            CoinsWithViewModel(coinsViewModel = coinsViewModel, animate = true, animationDuration = 800)
        }

        if (!isRolling) {
            IconButton(
                onClick = {
                    // Navigate to settings
                    nav.navigate(Routes.Settings)
                },
                modifier = Modifier.align(Alignment.TopEnd).padding(16.dp)
            ) {
                Icon(Icons.Default.Settings, contentDescription = "Settings")
            }
        }


        // Column to hold the whole screen. Probably turn into a row when rotating
        Column(Modifier.padding(start = 5.dp, end = 5.dp).align(Alignment.Center)) {
            // Card that holds what you got from your roll.
            // Maybe add animation when time permits in the project.
            Card(
                Modifier.fillMaxWidth(),
                colors = cardColors(
                    containerColor = Color.White.copy(alpha = 0.5f)
                )
            ) {
                // This card is the square that defines what bird the user landed on.
                Card(
                    Modifier.width(150.dp).align(Alignment.CenterHorizontally),
                    border = BorderStroke(10.dp, Color.Black),
                    colors = cardColors(
                        containerColor = Color.White.copy(alpha = 0f)
                    )
                ) {
                    Text(
                        text = "",
                        modifier = Modifier
                            .align(Alignment.CenterHorizontally),
                        fontSize = 100.sp
                    )
                }
            }

            if (!isRolling) {
                // Button to roll a new item
                // Changed to a clickable card because a button would not let me modify its colors.
                Card(
                    Modifier
                        .padding(10.dp)
                        .clickable {
                            showInsufficientCoinsMessage = false
                            showAlreadyHaveBirdMessage = false

                            if (coinsViewModel.substractCoins(coinsToRoll)) {
                                isRolling = true
                            } else {
                                showInsufficientCoinsMessage = true
                            }
                        }
                        .align(Alignment.CenterHorizontally)
                        .width(75.dp)
                        .height(30.dp),
                    colors = cardColors(
                        containerColor = Color.White.copy(alpha = 0.5f)
                    )
                ) {
                    // Box to align the coins in the center of the card
                    Box(
                        Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "TAP TO ROLL",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            CoinDisplay(coinsToRoll)
                        }
                    }
                }

                Card(
                    Modifier
                        .padding(10.dp)
                        //.aling(Alignment.CenterHorizontally)
                        .fillMaxWidth(0.9f),
                    colors = cardColors(
                        containerColor = Color.White.copy(alpha = 0.7f)
                    )
                ) {
                    Column(
                        Modifier.padding(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Bird Chances",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 8.dp)
                        ) {
                            Canvas(
                                modifier = Modifier
                                    .size(40.dp)
                                    .align(Alignment.CenterStart)
                            ) {
                                val scale = 3f
                                val spriteWidth = BirdColor.Red.sprite1.size.width * scale
                                val spriteHeight = BirdColor.Red.sprite1.size.height * scale
                                renderSprite(
                                    spriteSheet = spriteSheet,
                                    sprite = BirdColor.Red.sprite1,
                                    x = 0f,
                                    y = 0f,
                                    width = spriteWidth,
                                    height = spriteHeight
                                )
                            }
                            Text(
                                text = "Red Bird: ${calculatePercentage(weightedBirdColors, BirdColor.Red)}",
                                fontSize = 16.sp,
                                color = Color.Black,
                                modifier = Modifier.align(Alignment.Center)
                            )
                        }
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 4.dp)
                        ) {
                            Canvas(
                                modifier = Modifier
                                    .size(40.dp)
                                    .align(Alignment.CenterStart)
                            ) {
                                val scale = 3f
                                val spriteWidth = BirdColor.Yellow.sprite1.size.width * scale
                                val spriteHeight = BirdColor.Yellow.sprite1.size.height * scale
                                renderSprite(
                                    spriteSheet = spriteSheet,
                                    sprite = BirdColor.Yellow.sprite1,
                                    x = 0f,
                                    y = 0f,
                                    width = spriteWidth,
                                    height = spriteHeight
                                )
                            }
                            Text(
                                text = "Yellow Bird: ${calculatePercentage(weightedBirdColors, BirdColor.Yellow)}",
                                fontSize = 16.sp,
                                color = Color.Black,
                                modifier = Modifier.align(Alignment.Center)
                            )
                        }
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 4.dp)
                        ) {
                            Canvas(
                                modifier = Modifier
                                    .size(40.dp)
                                    .align(Alignment.CenterStart)
                            ) {
                                val scale = 3f
                                val spriteWidth = BirdColor.Blue.sprite1.size.width * scale
                                val spriteHeight = BirdColor.Blue.sprite1.size.height * scale
                                renderSprite(
                                    spriteSheet = spriteSheet,
                                    sprite = BirdColor.Blue.sprite1,
                                    x = 0f,
                                    y = 0f,
                                    width = spriteWidth,
                                    height = spriteHeight
                                )
                            }
                            Text(
                                text = "Blue Bird: ${calculatePercentage(weightedBirdColors, BirdColor.Blue)}",
                                fontSize = 16.sp,
                                color = Color.Black,
                                modifier = Modifier.align(Alignment.Center)
                            )
                        }
                    }
                }
            }

            if (showInsufficientCoinsMessage || showAlreadyHaveBirdMessage) {
                val message: String = if (showInsufficientCoinsMessage)
                    "You do not have enough coins to roll."
                else "You already own this bird."

                Text(
                    text = message,
                    color = Color.Red,
                    fontSize = 23.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
            }
        }

        if (!isRolling) {
            // These 2 composables are buttons that appear at the bottom of the screen. As explained
            // above, it can not be a Row since it messes up the alignments.
            IconButton(
                onClick = {
                    nav.navigate(Routes.Main)
                },
                modifier = Modifier.align(Alignment.BottomStart).padding(16.dp)
            ) {
                Icon(
                    Icons.Default.Home,
                    "Main"
                )
            }

            Box(
                modifier = Modifier
                    .size(64.dp)
                    .clickable(
                        indication = null,
                        interactionSource = remember { MutableInteractionSource() }
                    ) {
                        nav.navigate(Routes.Library)
                    }
                    .align(Alignment.BottomEnd)
            ) {
                Text(
                    text = "\uD83D\uDCD6",
                    fontSize = 48.sp,
                    modifier = Modifier.align(Alignment.Center)
                )
            }
        }
    }
}

fun makeRandomBirds(amountOfBirds: Int, screenHeight: Int, possibleBirdColors: List<BirdColor>): SnapshotStateList<Bird> {
    val birdList: SnapshotStateList<Bird> = mutableStateListOf<Bird>()

    for (i in 0..amountOfBirds - 1) {
        birdList.add(
            Bird(
                Location(0f - 500f * i, (screenHeight / 2).toFloat() - 75f),
                gravity = 50f,
                jumpVelocity = 0f,
                // The "until" parameter for Random.nextInt is exclusive, so we don't need
                // to remove 1 from the size of a list even if it is an index.
                birdColor = possibleBirdColors[
                    Random.nextInt(
                        from = 0,
                        until = possibleBirdColors.size
                    )
                ],
                isGambleBird = true
            )
        )
    }

    return birdList
}

fun findClosestBird(birds: List<Bird>, targetValue: Int): Bird {
    var closestBird = birds[0]

    birds.forEach { bird ->
        closestBird = findClosestBirdToValue(closestBird, bird, targetValue)
    }

    return closestBird
}

fun findClosestBirdToValue(bird1: Bird, bird2: Bird, targetValue: Int): Bird {
    val difference1: Float = abs(targetValue - bird1.location.x)
    val difference2: Float = abs(targetValue - bird2.location.x)

    return if (difference1 < difference2) {
        bird1
    } else {
        bird2
    }
}

data class WeightedBirdColor(val color: BirdColor, val weight: Double)

fun calculatePercentage(weightedColors: List<WeightedBirdColor>, targetColor: BirdColor): String {
    val totalWeight = weightedColors.sumOf { it.weight }
    val colorWeight = weightedColors.find { it.color == targetColor }?.weight ?: 0.0
    val percentage = (colorWeight / totalWeight) * 100
    return "%.1f%%".format(percentage)
}

fun selectWeightedRandomBird(weightedColors: List<WeightedBirdColor>): BirdColor {
    val totalWeight = weightedColors.sumOf { it.weight }
    val randomValue = Random.nextDouble(0.0, totalWeight)

    var cumulativeWeight = 0.0
    for (weightedColor in weightedColors) {
        cumulativeWeight += weightedColor.weight
        if (randomValue <= cumulativeWeight) {
            return weightedColor.color
        }
    }

    return weightedColors.first().color
}