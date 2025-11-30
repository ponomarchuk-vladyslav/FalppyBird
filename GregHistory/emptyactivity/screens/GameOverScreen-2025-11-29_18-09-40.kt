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
import com.example.emptyactivity.helpers.Sprites
import com.example.emptyactivity.helpers.buttons.GameOverButtons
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
        gameScoreViewModel.currentScore >= 100 -> ""
        gameScoreViewModel.currentScore >= 40 -> "🥇"
        gameScoreViewModel.currentScore >= 20 -> "🥈"
        gameScoreViewModel.currentScore >= 10 -> "🥉"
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

        Column(modifier = Modifier.fillMaxSize().padding(vertical = 32.dp).scale(scale), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.SpaceBetween) {
            Text(text = "Game Over", fontSize = 42.sp, fontWeight = FontWeight.Bold, color = Color.White, textAlign = TextAlign.Center, modifier = Modifier.padding(top = 48.dp))

            Box(modifier = Modifier.shadow(12.dp, RoundedCornerShape(16.dp)).clip(RoundedCornerShape(16.dp)).background(
                Brush.verticalGradient(colors = listOf(Color(0xFFDEB887), Color(0xFFD2691E)))).padding(4.dp)
            ){
                Column(modifier = Modifier.clip(RoundedCornerShape(12.dp)).background(Color(0xFFFFF8DC)).padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    // Medal if they get one
                    if (medalText != null){
                        Text(text = medalText, fontSize = 48.sp)
                        Spacer(modifier = Modifier.height(8.dp))
                    }

                    // Score
                    Text(text = "SCORE", fontSize = 14.sp, fontWeight = FontWeight.Medium, color = Color(0xFF8B4513), letterSpacing = 1.sp)
                    Text(text = "${gameScoreViewModel.currentScore}", fontSize = 48.sp, fontWeight = FontWeight.Bold, color = Color(0xFF8B4513))

                    Spacer(modifier = Modifier.height(12.dp))

                    // Divider
                    Box(modifier = Modifier.width(120.dp).height(2.dp).background(Color(0xFFD2B48C)))

                    Spacer(modifier = Modifier.height(12.dp))
                    Text(text = "BEST", fontSize = 14.sp, fontWeight = FontWeight.Medium, color = Color(0xFF8B4513), letterSpacing = 1.sp)
                    Text(text = "${gameScoreViewModel.highScore}", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = Color(0xFFDAA520))

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(text = "+$coinsReward 🪙", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color(0xFFFFD700), textAlign = TextAlign.Center)
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(24.dp), verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(bottom = 32.dp)){
                IconButton(onClick = {
                    nav.navigate(Routes.Main){
                        popUpTo(Routes.Main) { inclusive = true }
                    }
                }, modifier = Modifier.size(64.dp).clip(RoundedCornerShape(12.dp)).background(Color.White.copy(alpha = 0.3f))) {
                    Icon(imageVector = Icons.Default.Home, contentDescription = "Home", tint = Color.White, modifier = Modifier.size(32.dp))
                }

                IconButton(onClick = {
                    gameScoreViewModel.resetScore()
                    nav.navigate(Routes.Game){
                        popUpTo(Routes.Game) { inclusive = true }
                    }
                }, modifier = Modifier.size(64.dp).clip(RoundedCornerShape(12.dp)).background(Color.White.copy(alpha = 0.3f))) {
                    Icon(imageVector = Icons.Default.Refresh, contentDescription = "Retry", tint = Color.White, modifier = Modifier.size(32.dp))
                }
            }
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