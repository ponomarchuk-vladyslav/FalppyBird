package com.example.emptyactivity.screens

import android.graphics.Paint
import android.widget.Space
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
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import com.example.emptyactivity.LocalNavController
import com.example.emptyactivity.R
import com.example.emptyactivity.Routes
import com.example.emptyactivity.gameplay.viewmodels.GameOverViewModel
import com.example.emptyactivity.helpers.Sprites
import com.example.emptyactivity.helpers.buttons.GameOverButtons
import com.example.emptyactivity.sprites.SpriteFactory.renderBackgroundHorizontalFill
import kotlinx.coroutines.delay

@Composable
fun GameOverScreen(score: Int = 0, viewModel: GameOverViewModel = viewModel()){
    val nav = LocalNavController.current
    val spriteSheet = ImageBitmap.imageResource(R.drawable.flappybird)
    var showContent by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        delay(100)
        showContent = true

        if (score > 0){
            viewModel.setCurrentScore(score)
        }
    }

    val scale by animateFloatAsState(
        targetValue = if (showContent) 1f else 0.8f,
        animationSpec = tween(300),
        label = "scale"
    )

    Box(modifier = Modifier.fillMaxSize()){
        Canvas(Modifier.fillMaxSize()){
            renderBackgroundHorizontalFill(spriteSheet = spriteSheet, sprite = Sprites.BG_NIGHT)
        }

        Column(modifier = Modifier.fillMaxSize().padding(vertical = 32.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.SpaceBetween) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(vertical = 16.dp)){
                Text(text = "Game Over", fontSize = 48.sp, fontWeight = FontWeight.Bold, color = Color.White, textAlign = TextAlign.Center)
            }

            Column(modifier = Modifier.fillMaxSize().padding(vertical = 32.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.SpaceBetween) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(vertical = 16.dp)) {
                    Text(text = "Score: ${viewModel.currentScore}", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.Black.copy(alpha = 0.6f), textAlign = TextAlign.Center)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center, modifier = Modifier.padding(16.dp).fillMaxWidth()) {
                    Text(text = "High Score: ${viewModel.highScore}", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.Black.copy(alpha = 0.6f), textAlign = TextAlign.Center)
                }
            }
            Row (horizontalArrangement = Arrangement.spacedBy(16.dp), modifier = Modifier.fillMaxWidth().padding(horizontal = 5.dp)){
                Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center, modifier = Modifier.padding(16.dp).fillMaxWidth()) {
                    Text(text = "High Score: ${viewModel.highScore}", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.Black.copy(alpha = 0.6f), textAlign = TextAlign.Center)
                }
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