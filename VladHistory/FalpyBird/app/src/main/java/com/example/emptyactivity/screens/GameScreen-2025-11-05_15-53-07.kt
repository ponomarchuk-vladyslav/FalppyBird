 package com.example.emptyactivity.screens

import android.graphics.Canvas
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.imageResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.emptyactivity.R
import com.example.emptyactivity.gameplay.GameViewModel
import com.example.emptyactivity.sprites.SpriteFactory
import com.example.emptyactivity.sprites.SpriteFactory.renderBackgroundHorizontalFill
import com.example.emptyactivity.sprites.SpriteFactory.renderSpriteWithoutState

 @Composable
fun GameScreen(gameViewModel: GameViewModel = viewModel()) {
    val spriteSheet = ImageBitmap.imageResource(R.drawable.flappybird)
    val thingsToDraw = gameViewModel.GetCurrentFrame(spriteSheet)
    
    Canvas(Modifier.fillMaxSize().pointerInput(Unit) {
        detectTapGestures { 
            // Put the code for the tap here
        }
    }) {
        // Render the game here
        thingsToDraw.forEach { thing ->
            thing(this)
        }
        renderSpriteWithoutState(spriteSheet, SpriteFactory.PIPE_GREEN_TOP, 10, 10, 9)
        renderSpriteWithoutState(spriteSheet, SpriteFactory.PIPE_GREEN_BOTTOM, 150, 10, 9)

    }
}