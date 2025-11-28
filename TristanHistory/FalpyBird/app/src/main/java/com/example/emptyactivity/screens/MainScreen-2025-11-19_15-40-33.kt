package com.example.emptyactivity.screens

import android.util.MutableInt
import androidx.compose.animation.core.animate
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import com.example.emptyactivity.R
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.emptyactivity.LocalNavController
import com.example.emptyactivity.sprites.SpriteFactory
import com.example.emptyactivity.Routes
import com.example.emptyactivity.factories.AuthViewModelFactory
import com.example.emptyactivity.entities.Bird
import com.example.emptyactivity.helpers.Location
import com.example.emptyactivity.helpers.Sprites
import com.example.emptyactivity.items.Coins
import com.example.emptyactivity.sprites.SpriteFactory.renderBackgroundFill
import com.example.emptyactivity.sprites.SpriteFactory.renderBackgroundHorizontalFill
import kotlinx.coroutines.delay
import com.example.emptyactivity.viewModels.AuthViewModel

@Composable
fun MainScreen(
    authViewModel: AuthViewModel = viewModel(factory= AuthViewModelFactory())
) {
    val nav = LocalNavController.current
    val spriteSheet = ImageBitmap.imageResource(R.drawable.flappybird) // to change into sprites class
//
//    val bird = remember { Bird(location = Location(x = 40f, y = 200f)) }
//
//    var frameCounter by remember { mutableStateOf(0) }
//    var lastUpdateTime by remember { mutableStateOf(System.currentTimeMillis()) }
//
//    LaunchedEffect(Unit) {
//        while(true){ // test code do not use this in productionj pls thx ;)
//            val currentTime = System.currentTimeMillis()
//            val deltaTime = currentTime - lastUpdateTime
//
//            bird.update(deltaTime)
//            lastUpdateTime = currentTime
//            frameCounter ++
//
//            delay(16)
//        }
//    }
//
//    Box(modifier = Modifier.fillMaxSize().clickable(indication = null, interactionSource = remember { MutableInteractionSource() }) { bird.jump() }){
//        Canvas(Modifier.fillMaxSize()) {
//            frameCounter
//
//            renderBackgroundFill(spriteSheet = spriteSheet, sprite = Sprites.BG_NIGHT)
//
//            with(bird){
//                render(spriteSheet, debugMode = true)
//            }
//        }
//
//        IconButton(onClick = {
//            // Navigate to settings
//            nav.navigate(Routes.Settings)
//        },
//            modifier = Modifier.align(Alignment.TopEnd).padding(16.dp)) {
//            Icon(Icons.Default.Settings, contentDescription = "Settings")
//        }
//
//        Text(
//            "Tap to start",
//            color = Color.White,
//            fontSize = 28.sp,
//            fontWeight = FontWeight.Bold,
//            modifier = Modifier.align(Alignment.Center)
//        )
//    }

    Box(modifier = Modifier
        .fillMaxSize()
        .clickable{ nav.navigate(Routes.Game)}
    ){
        Canvas(Modifier.fillMaxSize()){
            renderBackgroundHorizontalFill(spriteSheet = spriteSheet, sprite = SpriteFactory.BG_NIGHT)
//            val background = SpriteFactory.BG_NIGHT
//            val backgroundRatio = background.size.width.toFloat() / background.size.height
//            val backgroundHeight = size.height
//            val backgroundWidth = backgroundHeight * backgroundRatio
//            val horizontalOffset = ((size.width - backgroundWidth) / 2f).toInt()
//
//            drawImage(image = spriteSheet, srcOffset = background.offset, srcSize = background.size, dstOffset = IntOffset(horizontalOffset, 0), dstSize = IntSize(backgroundWidth.toInt(), backgroundHeight.toInt()))
        }

        IconButton(onClick = {
            // Navigate to settings
            nav.navigate(Routes.Settings)
        },
            modifier = Modifier.align(Alignment.TopEnd).padding(16.dp)) {
            Icon(Icons.Default.Settings, contentDescription = "Settings")
        }

        Card(modifier = Modifier.align(Alignment.TopStart).padding(16.dp)){
            Coins(amount = 12555, animate = true)
        }

        Box(modifier = Modifier
            .align(Alignment.CenterStart)
            .padding(start = 10.dp)
            .width(80.dp)
            .height(40.dp)){
            //AnimateBird() // Method to animate the bird for like main screen
            Canvas(Modifier.fillMaxSize()){
                val flappyBird = SpriteFactory.FLAPPYBIRD
                drawImage(image = spriteSheet, srcOffset = flappyBird.offset, srcSize = flappyBird.size, dstOffset = IntOffset(0,0), dstSize = IntSize(size.width.toInt(), size.height.toInt()))
            }
        }

        Text(
            "Tap to start",
            color = Color.White,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.Center)
        )

        Row (horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 32.dp)) {
            Box(
                modifier = Modifier.size(64.dp).clickable(indication = null, interactionSource = remember { MutableInteractionSource() }
                ) { nav.navigate(Routes.Leaderboard) }) {
                Text(
                    text = "🏆",
                    fontSize = 48.sp,
                    modifier = Modifier.align(Alignment.Center)
                )
            }

            Box(
                modifier = Modifier.size(64.dp).clickable(indication = null, interactionSource = remember { MutableInteractionSource() }
                ) { nav.navigate(Routes.Library) }) {
                Text(
                    text = "\uD83D\uDCD6",
                    fontSize = 48.sp,
                    modifier = Modifier.align(Alignment.Center)
                )
            }
            Box(
                modifier = Modifier.size(64.dp).clickable(indication = null, interactionSource = remember { MutableInteractionSource() }
                ) { nav.navigate(Routes.Contact) }) {
                Text(
                    text = "☎\uFE0F",
                    fontSize = 48.sp,
                    modifier = Modifier.align(Alignment.Center)
                )
            }

            Box(
                modifier = Modifier.size(64.dp).clickable(
                        indication = null,
                        interactionSource = remember { MutableInteractionSource() }
                ) {
                    nav.navigate(Routes.Gamble)
                }
            ) {
                Text(
                    text = "\uD83C\uDFA1",
                    fontSize = 48.sp,
                    modifier = Modifier.align(Alignment.Center)
                )
            }
        }
    }
}