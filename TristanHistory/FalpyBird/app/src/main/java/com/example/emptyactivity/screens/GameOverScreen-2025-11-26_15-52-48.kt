package com.example.emptyactivity.screens

import androidx.compose.animation.core.animate
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.emptyactivity.LocalCoinsViewModel
import com.example.emptyactivity.LocalGameScoreViewModel
import com.example.emptyactivity.LocalNavController
import com.example.emptyactivity.R
import com.example.emptyactivity.Routes
import com.example.emptyactivity.factories.AuthViewModelFactory
import com.example.emptyactivity.factories.CoinsViewModelFactory
import com.example.emptyactivity.gameplay.viewmodels.GameScoreViewModel
import com.example.emptyactivity.helpers.Sprites
import com.example.emptyactivity.helpers.buttons.GameOverButtons
import com.example.emptyactivity.items.CoinsWithViewModel
import com.example.emptyactivity.sprites.SpriteFactory.renderBackgroundHorizontalFill
import com.example.emptyactivity.viewModels.AuthViewModel
import com.example.emptyactivity.viewModels.CoinsViewModel
import kotlinx.coroutines.delay

@Composable
fun GameOverScreen(score: Int = 0, viewModel: GameScoreViewModel = viewModel()){
    val nav = LocalNavController.current
    val coinsViewModel = LocalCoinsViewModel.current
    val gameScoreViewModel = LocalGameScoreViewModel.current
    val spriteSheet = ImageBitmap.imageResource(R.drawable.flappybird)
    var showContent by remember { mutableStateOf(false) }
    var coinsRewarded by remember { mutableStateOf(false) }

    val coinsReward = remember(viewModel.currentScore){
        calculateCoinReward(viewModel.currentScore)
    }

    LaunchedEffect(Unit) {
        delay(100)
        showContent = true

        if (score > 0){
            viewModel.setCurrentScore(score)
        }

        delay(100)
        if (!coinsRewarded && coinsReward > 0){
            coinsViewModel.addCoins(coinsReward)
            coinsRewarded = true
        }
    }

    // Not sure where else this would go for now.
    // I tried adding the authViewModel to the GameScoreViewModel to do this call in there,
    // but it calls a composable function, so it can not be called there.
    // I also tried having this in the above LaunchedEffect, but that did not work either.
    // The check to see if the user is logged in is already
    // in this method at the repository level.
    gameScoreViewModel.updateHighScore(viewModel.highScore)

    val scale by animateFloatAsState(
        targetValue = if (showContent) 1f else 0.8f,
        animationSpec = tween(300),
        label = "scale"
    )

    Box(modifier = Modifier.fillMaxSize()){
        Canvas(Modifier.fillMaxSize()){
            renderBackgroundHorizontalFill(spriteSheet = spriteSheet, sprite = Sprites.BG_NIGHT)
        }

        // Display coins in the top corner with aniamtion!
        Card(modifier = Modifier.align(Alignment.TopStart).padding(16.dp)){
            CoinsWithViewModel(coinsViewModel = coinsViewModel, animate = true, animationDuration = 800)
        }

        Column(modifier = Modifier.fillMaxSize().padding(vertical = 32.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.SpaceBetween) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(vertical = 16.dp)){
                Text(text = "Game Over", fontSize = 48.sp, fontWeight = FontWeight.Bold, color = Color.White, textAlign = TextAlign.Center)
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {

                Text(text = "Score: ${viewModel.currentScore}", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.Black.copy(alpha = 0.6f), textAlign = TextAlign.Center)
                Text(text = "High Score: ${viewModel.highScore}", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.Black.copy(alpha = 0.6f), textAlign = TextAlign.Center)
            }

            if (coinsReward > 0){
                Text(text = "+$coinsReward 🪙", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFFFFD700), textAlign = TextAlign.Center)
            }

            GameOverButtons(onMenuClick = {
                nav.navigate(Routes.Main){
                    popUpTo(Routes.Main) { inclusive = true }
                }
            },
                onRetryClick = {
                    viewModel.resetScore()
                    nav.navigate(Routes.Game){
                        popUpTo(Routes.Game) { inclusive = true }
                    }
                },
                modifier = Modifier.padding(top = 16.dp)
            )
        }
    }
}

private fun calculateCoinReward(score: Int): Int {
    return when {
        score >= 100 -> score * 3
        score >= 50 -> score * 2
        score >= 10 -> score
        score >= 1 -> score / 2
        else -> 0
    }.coerceAtLeast(0)
}