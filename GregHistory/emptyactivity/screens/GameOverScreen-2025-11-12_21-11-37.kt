package com.example.emptyactivity.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.res.imageResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.emptyactivity.LocalNavController
import com.example.emptyactivity.R
import com.example.emptyactivity.gameplay.viewmodels.GameOverViewModel
import kotlinx.coroutines.delay

@Composable
fun GameOverScreen(score: Int = 0, viewModel: GameOverViewModel = viewModel {  }){
    val nav = LocalNavController.current
    val spriteSheet = ImageBitmap.imageResource(R.drawable.flappybird)

    val highScore = 0
    val isNewHighScore = score > highScore

    var showContent by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (showContent) 1f else 0.8f,
        animationSpec = tween(300),
        label = "scale"
    )

    LaunchedEffect(Unit) {
        delay(100)
        showContent = true

        if (score > 0){
            viewModel.setCurrentScore(score)
        }
    }

    Box(modifier = Modifier.fillMaxSize()){

    }

}