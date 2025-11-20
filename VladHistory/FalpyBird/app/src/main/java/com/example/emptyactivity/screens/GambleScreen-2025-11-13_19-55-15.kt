package com.example.emptyactivity.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults.cardColors
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.emptyactivity.helpers.DisplayGivenList
import com.example.emptyactivity.helpers.rememberMutableStateListOf
import com.example.emptyactivity.LocalNavController
import com.example.emptyactivity.R
import com.example.emptyactivity.sprites.SpriteFactory
import kotlin.collections.iterator
import kotlin.random.Random

// The dictionary of rarities
// For now it is numbers, but it could be sprites
enum class BirdRarity(val displayName: String, val color: Color, val chance: Float) {
    COMMON("Common", Color(0xFF808080), 0.60f),
    RARE("Rare", Color(0xFF4169E1), 0.30f),
    EPIC("Epic", Color(0xFF9370DB), 0.08f),
    LEGENDARY("Legendary", Color(0xFFFFD700), 0.02f)
}

@Composable
fun GambleScreen() {
    val nav = LocalNavController.current
    val spriteSheet = ImageBitmap.imageResource(R.drawable.flappybird)

    // The list of previous rolls
    val previousRollList = rememberMutableStateListOf<Int>()

    // State for the current rolled number
    val rolledNumber = rememberSaveable { mutableIntStateOf(0) }

    // State for the highest rolled number
    val highestNumber = rememberSaveable { mutableIntStateOf(0) }

    Box (modifier = Modifier.fillMaxSize()) {
        Canvas(Modifier.fillMaxSize()){
            val background = SpriteFactory.BG_NIGHT
            val backgroundRatio = background.size.width.toFloat() / background.size.height
            val backgroundHeight = size.height
            val backgroundWidth = backgroundHeight * backgroundRatio
            val horizontalOffset = ((size.width - backgroundWidth) / 2f).toInt()

            drawImage(image = spriteSheet, srcOffset = background.offset, srcSize = background.size, dstOffset = IntOffset(horizontalOffset, 0), dstSize = IntSize(backgroundWidth.toInt(), backgroundHeight.toInt()))
        }

        IconButton(onClick = {
            nav.popBackStack()
        }, modifier = Modifier.align(Alignment.TopStart).padding(8.dp)) {
            Icon(
                Icons.Default.ArrowBack,
                contentDescription = "Back"
            )
        }

        // Column to hold the whole screen. Probably turn into a row when rotating
        Column(Modifier.padding(start = 25.dp, end = 25.dp, top = 50.dp)) {
            // Column that holds the chances for each of the possible things to roll
            Column(
                Modifier
                    .background(color = Color.Transparent)
                    .fillMaxWidth()
                    .padding(5.dp)
            ) {
                Text("Rarity (Chance): Values")

                Column {
                    for (rarity in rarities) {
                        Text(rarity.key + ": " + rarity.value)
                    }
                }
            }

            // Card that holds what you got from your roll.
            // Maybe add animation when time permits in the project.
            Card(
                Modifier.fillMaxWidth(),
                colors = cardColors(
                    containerColor = Color.White.copy(alpha = 0.5f)
                )
            ) {
                Text(
                    text = "" + if (rolledNumber.intValue > 0) rolledNumber.intValue else "",
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally),
                    fontSize = 100.sp
                )
            }

            // Button to roll a new item
            Button(
                onClick = {
                    // Get a new value
                    rolledNumber.intValue = rollForNumber()

                    // If it is bigger than the last highest value, set it as the highest value
                    if (rolledNumber.intValue > highestNumber.intValue) {
                        highestNumber.intValue = rolledNumber.intValue
                    }

                    // Set it at the top of the Previous Roll list
                    previousRollList.add(0, rolledNumber.intValue)
                },
                Modifier.align(Alignment.CenterHorizontally)
            ) {
                Text("Roll New Number") // Rolls for numbers right now, but could be rolling for
                // sprites in the context of a game for final project
            }

            Column(
                Modifier
                    .background(color = Color.Transparent)
                    .fillMaxWidth()
                    .padding(5.dp)
            ) {
                Text("Highest Roll: " + if (highestNumber.intValue > 0) highestNumber.intValue else "")

                Text("Previous Rolls:")

                // LazyColumn that shows your previous rolls
                // Probably should change to LazyRow when rotating
                // Technically the "Display a list of information inputted by user" part of the assignment
                DisplayGivenList(previousRollList)
            }
        }
    }
}

// Function to roll for the rarities and get a number of that rarity
fun rollForNumber(): Int {
    // Instance of Random
    val randomGenerator = Random.Default

    // Get a random rarity number from 1 to 100
    val rarityNumber = randomGenerator.nextInt(1,101)

    // If the rarity you got is 1/100, you got Legendary
    if (rarityNumber == BirdRarity.LEGENDARY) {
        return randomGenerator.nextInt(LEG_MIN, LEG_MAX)
    }

    // If the rarity you got is 5/100, you got Epic
    if (rarityNumber < BirdRarity.EPIC) {
        return randomGenerator.nextInt(EPIC_MIN, EPIC_MAX)
    }

    // If the rarity you got is 10/100, you got Rare
    if (rarityNumber < BirdRarity.RARE) {
        return randomGenerator.nextInt(RARE_MIN, RARE_MAX)
    }

    // If the rarity you got is 25/100, you got Uncommon
    if (rarityNumber < UNCOMMON) {
        return randomGenerator.nextInt(UNC_MIN, UNC_MAX)
    }

    // If you got one of the other 59/100, you got Common
    return randomGenerator.nextInt(COM_MIN, COM_MAX)
}