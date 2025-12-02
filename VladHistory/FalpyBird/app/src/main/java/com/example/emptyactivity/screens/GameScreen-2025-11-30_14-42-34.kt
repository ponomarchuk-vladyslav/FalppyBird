package com.example.emptyactivity.screens

import android.R.attr.x
import android.graphics.Canvas
import android.telecom.VideoProfile.isPaused
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavOptions
import com.example.emptyactivity.LocalGameScoreViewModel
import com.example.emptyactivity.LocalNavController
import com.example.emptyactivity.R
import com.example.emptyactivity.Routes
import com.example.emptyactivity.factories.AuthViewModelFactory
import com.example.emptyactivity.factories.SoundViewModelFactory
import com.example.emptyactivity.gameplay.GameViewModel
import com.example.emptyactivity.gameplay.viewmodels.GameScoreViewModel
import com.example.emptyactivity.helpers.Sprites
import com.example.emptyactivity.sprites.Sprite
import com.example.emptyactivity.sprites.SpriteFactory
import com.example.emptyactivity.sprites.SpriteFactory.renderBackgroundHorizontalFill
import com.example.emptyactivity.sprites.SpriteFactory.renderSpriteWithoutState
import com.example.emptyactivity.viewModels.AuthViewModel
import com.example.emptyactivity.viewModels.SoundViewModel
import kotlinx.coroutines.delay
import kotlin.math.roundToInt

@Composable
fun GameScreen(
    gameViewModel: GameViewModel = viewModel(),
    gameScoreViewModel: GameScoreViewModel = viewModel(),
    soundViewModel: SoundViewModel = viewModel(factory = SoundViewModelFactory(LocalContext.current)),
    authViewModel: AuthViewModel = viewModel(factory = AuthViewModelFactory())
) {
    val nav = LocalNavController.current
    val spriteSheet = ImageBitmap.imageResource(R.drawable.flappybird)
    var thingsToDraw by remember { mutableStateOf(gameViewModel.GetCurrentFrame(spriteSheet)) }
    var scoreText by remember { mutableStateOf("") }

    // Capture high scdore at game start
    var hasShownHighScorePopup by rememberSaveable { mutableStateOf(false) }
    var showHighScorePopup by rememberSaveable { mutableStateOf(false) }

    var isReady by rememberSaveable { mutableStateOf(false) }
    var isPaused by rememberSaveable { mutableStateOf(false) }
    var pauseTimer by rememberSaveable { mutableFloatStateOf(0f) }
    val gameScoreViewModel = LocalGameScoreViewModel.current

    val initialHighScore = remember { gameScoreViewModel.highScore }

    val displayMetrics = LocalContext.current.resources.displayMetrics

    val width = displayMetrics.widthPixels
    val height = displayMetrics.heightPixels

    LaunchedEffect(Unit) {
        gameViewModel.resetGame()
        gameViewModel.initializeBird(width, height)
        gameViewModel.onGameOver = { score ->
            nav.navigate(Routes.GameOver)
        }
    }

    LaunchedEffect(isReady) {
        if (!isReady) return@LaunchedEffect

        var lastTime = 0L

        while (true) {
            withFrameNanos { time ->
                if (lastTime != 0L) {
                    val deltaTime = (time - lastTime) / 1_000_000_000f // seconds
                    gameViewModel.update(deltaTime, width, height)
                    gameScoreViewModel.setCurrentScore(gameViewModel.Score)
                    scoreText = "${gameScoreViewModel.currentScore}"

                    if (!hasShownHighScorePopup && gameScoreViewModel.currentScore > initialHighScore && initialHighScore >= 0){
                        hasShownHighScorePopup = true
                        showHighScorePopup = true
                    }

                    thingsToDraw = gameViewModel.GetCurrentFrame(spriteSheet)
                }
                lastTime = time
            }
        }
    }

    LaunchedEffect(isPaused) {
        if (isPaused) return@LaunchedEffect

        var lastTime = 0L

        while (true) {
            withFrameNanos { time ->
                if (lastTime != 0L) {
                    val deltaTime = (time - lastTime) / 1_000_000_000f // seconds
                    gameViewModel.update(deltaTime, width, height)
                    gameScoreViewModel.setCurrentScore(gameViewModel.Score)
                    scoreText = "${gameScoreViewModel.currentScore}"

                    if (!hasShownHighScorePopup && gameScoreViewModel.currentScore > initialHighScore && initialHighScore >= 0){
                        hasShownHighScorePopup = true
                        showHighScorePopup = true
                    }

                    thingsToDraw = gameViewModel.GetCurrentFrame(spriteSheet)
                }
                lastTime = time
            }
        }
    }

    LaunchedEffect(showHighScorePopup) {
        if (showHighScorePopup){
            delay(2000)
            showHighScorePopup = false
        }
    }

    LaunchedEffect(Unit) {
        pauseTimer = 3f
        delay(2000)
        isReady = true
        delay(1000)
        isPaused = false
    }

    LaunchedEffect(isReady) {
        if (!isReady) {
            while (!isReady || gameViewModel.IsPaused){
                thingsToDraw = gameViewModel.GetCurrentFrame(spriteSheet)
                delay(16)
                pauseTimer -= 0.016f
            }
        }
    }

    LaunchedEffect(isPaused) {
        if (!isReady) {
            while (!isReady || gameViewModel.IsPaused){
                thingsToDraw = gameViewModel.GetCurrentFrame(spriteSheet)
                delay(16)
                pauseTimer -= 0.016f
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize()){
        Canvas(Modifier.fillMaxSize().pointerInput(Unit){
            detectTapGestures {
                if (isReady) {
                    gameViewModel.HandleScreenTap()
                    soundViewModel.playJumpSound()
                }
            }
        }) {
            thingsToDraw.forEach { thing ->
                thing(this)
            }
        }

        Box(modifier = Modifier.align(Alignment.TopCenter).padding(top = 48.dp)) {
            // a black type-ish outline/shadow layer
            Text(text = scoreText, fontSize = 72.sp, fontWeight = FontWeight.Bold, color = Color.Black, modifier = Modifier.offset(x = 3.dp, y = 3.dp))
            Text(text = scoreText, fontSize = 72.sp, fontWeight = FontWeight.Bold, color = Color.Black, modifier = Modifier.offset(x = (-3).dp, y = 3.dp))
            Text(text = scoreText, fontSize = 72.sp, fontWeight = FontWeight.Bold, color = Color.Black, modifier = Modifier.offset(x = 3.dp, y = (-3).dp))
            Text(text = scoreText, fontSize = 72.sp, fontWeight = FontWeight.Bold, color = Color.Black, modifier = Modifier.offset(x = (-3).dp, y = (-3).dp))
            Text(text = scoreText, fontSize = 72.sp, fontWeight = FontWeight.Bold, color = Color.White)
        }

        if (!isReady){
            Column(modifier = Modifier.align(Alignment.Center), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(24.dp)) {
                Canvas(modifier = Modifier.size(width = 184.dp, height = 42.dp)){
                    val sprite = Sprites.GET_READY
                    drawImage(image = spriteSheet, srcOffset = sprite.offset, srcSize = sprite.size, dstOffset = IntOffset(0,0), dstSize = IntSize(size.width.toInt(), size.height.toInt()))
                }
                Canvas(modifier = Modifier.size(width = 114.dp, height = 98.dp)) {
                    val sprite = Sprites.TAPTOPLAY
                    drawImage(image = spriteSheet, srcOffset = sprite.offset, srcSize = sprite.size, dstOffset = IntOffset(0,0), dstSize = IntSize(size.width.toInt(), size.height.toInt()))
                }
            }
        }

        // Highscore pop up (only should pop up once)
        AnimatedVisibility(visible = showHighScorePopup, enter = fadeIn(), exit = fadeOut(), modifier = Modifier.align(Alignment.TopCenter).padding(bottom = 100.dp)) {
           Card(shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(
               containerColor = Color(0xFFFFD700)
           ), elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)){
                Row(modifier = Modifier.padding(horizontal = 24.dp, vertical = 16.dp), verticalAlignment = Alignment.CenterVertically){
                    Text(text = "", fontSize = 28.sp)
                    Text(text = " New High Score!", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color(0xFF8B4513))
                }
           }
        }
    }

    Box(Modifier.fillMaxSize()) {
        IconButton (
            onClick = {
                // Navigate to settings
                nav.navigate(Routes.Settings)
            },
            modifier = Modifier.align(Alignment.TopEnd).padding(16.dp)
        ) {
            Canvas(modifier = Modifier.size(20.dp)) {
                drawImage(image = spriteSheet, srcOffset = Sprites.PAUSE.offset, srcSize = Sprites.PAUSE.size, dstOffset = IntOffset(0,0), dstSize =
                    IntSize(size.width.toInt(), size.height.toInt()))
            }
        }

        if (gameViewModel.IsPaused) {
            Text(
                text = "${pauseTimer.roundToInt()}",
                fontSize = 40.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                textAlign = TextAlign.Center,
                modifier = Modifier.align(Alignment.Center)
            )
        }
    }
}