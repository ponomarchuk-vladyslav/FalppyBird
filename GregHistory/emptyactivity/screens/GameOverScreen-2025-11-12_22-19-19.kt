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
fun GameOverScreen(score: Int = 0) {
    val nav = LocalNavController.current
    val spriteSheet = ImageBitmap.imageResource(R.drawable.flappybird)

    // Remove viewModel completely
    var currentScore by remember { mutableStateOf(59) }
    var highScore by remember { mutableStateOf(68) }

    Box(modifier = Modifier.fillMaxSize()){
        Canvas(Modifier.fillMaxSize()){
            renderBackgroundHorizontalFill(spriteSheet = spriteSheet, sprite = Sprites.BG_NIGHT)
        }

        Column(/* ... same layout ... */) {
            Text("Score: $currentScore")
            Text("High Score: $highScore")

            GameOverButtons(
                onMenuClick = { nav.navigate(Routes.Main) },
                onRetryClick = { nav.navigate(Routes.Game) }
            )
        }
    }
}