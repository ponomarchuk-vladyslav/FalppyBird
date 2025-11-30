package com.example.emptyactivity.screens

import android.content.res.Configuration
import androidx.compose.animation.core.animate
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.platform.LocalConfiguration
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
import com.example.emptyactivity.helpers.GameOverButtons
import com.example.emptyactivity.helpers.GameOverSprite
import com.example.emptyactivity.helpers.ScoreCard
import com.example.emptyactivity.helpers.Sprites
import com.example.emptyactivity.items.CoinsWithViewModel
import com.example.emptyactivity.sprites.SpriteFactory.renderBackgroundHorizontalFill
import com.example.emptyactivity.viewModels.AuthViewModel
import com.example.emptyactivity.viewModels.CoinsViewModel
import com.google.firebase.firestore.core.ComponentProvider
import kotlinx.coroutines.delay

@Composable
fun GameOverScreen(score: Int = 0){
    val nav = LocalNavController.current
    val coinsViewModel = LocalCoinsViewModel.current
    val gameScoreViewModel = LocalGameScoreViewModel.current
    val spriteSheet = ImageBitmap.imageResource(R.drawable.flappybird)
    var showContent by remember { mutableStateOf(false) }
    var coinsRewarded by remember { mutableStateOf(false) }

    val coinsReward = remember(gameScoreViewModel.currentScore){
        calculateCoinReward(gameScoreViewModel.currentScore)
    }

    val medalText = when {
        gameScoreViewModel.currentScore >= 100 -> Sprites.PLATINUM_COIN
        gameScoreViewModel.currentScore >= 40 -> Sprites.GOLD_COIN
        gameScoreViewModel.currentScore >= 20 -> Sprites.SILVER_COIN
        gameScoreViewModel.currentScore >= 10 -> Sprites.BRONZE_COIN
        else -> null
    }

    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

    LaunchedEffect(Unit) {
        delay(100)
        showContent = true

        if (score > 0){
            gameScoreViewModel.setCurrentScore(score)
        }

        delay(100)
        if (!coinsRewarded && coinsReward > 0){
            coinsViewModel.addCoins(coinsReward)
            coinsRewarded = true
        }
    }

    val scale by animateFloatAsState(
        targetValue = if (showContent) 1f else 0.8f,
        animationSpec = tween(300),
        label = "scale"
    )

    Box(modifier = Modifier.fillMaxSize()){
        // Background
        Canvas(Modifier.fillMaxSize()){
            renderBackgroundHorizontalFill(spriteSheet = spriteSheet, sprite = Sprites.BG_NIGHT)
        }

        // Semi transparent overlay
        Box(modifier = Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.25f)))

        // Display coins in the top corner with aniamtion!
        Card(modifier = Modifier.align(Alignment.TopStart).padding(16.dp)){
            CoinsWithViewModel(coinsViewModel = coinsViewModel, animate = true, animationDuration = 800)
        }

        if (isLandscape){
            Row(modifier = Modifier.fillMaxSize().padding(horizontal = 32.dp, vertical = 8.dp).scale(scale), horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically){
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.weight(1f)){
                    GameOverSprite(spriteSheet, isLandscape)
                    Spacer(modifier = Modifier.height(16.dp))
                    GameOverButtons(nav, gameScoreViewModel, isLandscape)
                }
                ScoreCard(gameScoreViewModel.currentScore, gameScoreViewModel.highScore, medalText, coinsReward, isLandscape)
            }
        } else {
            Column(modifier = Modifier.fillMaxSize().padding(vertical = 32.dp).scale(scale), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.SpaceBetween) {
                GameOverSprite(spriteSheet, isLandscape)
                ScoreCard(gameScoreViewModel.currentScore, gameScoreViewModel.highScore, medalText, coinsReward, isLandscape)
                GameOverButtons(nav, gameScoreViewModel, isLandscape)
          }
        }
    }
}

private fun calculateCoinReward(score: Int): Int {
    return when {
        score >= 100 -> score * 3
        score >= 40 -> score * 2
        score >= 20 -> score
        score >= 10 -> score / 2
        else -> 0
    }.coerceAtLeast(0)
}