package com.example.emptyactivity.screens

import android.R.attr.x
import android.graphics.Canvas
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.emptyactivity.LocalGameScoreViewModel
import com.example.emptyactivity.LocalNavController
import com.example.emptyactivity.R
import com.example.emptyactivity.Routes
import com.example.emptyactivity.factories.AuthViewModelFactory
import com.example.emptyactivity.factories.SoundViewModelFactory
import com.example.emptyactivity.gameplay.GameViewModel
import com.example.emptyactivity.gameplay.viewmodels.GameScoreViewModel
import com.example.emptyactivity.sprites.SpriteFactory
import com.example.emptyactivity.sprites.SpriteFactory.renderBackgroundHorizontalFill
import com.example.emptyactivity.sprites.SpriteFactory.renderSpriteWithoutState
import com.example.emptyactivity.viewModels.AuthViewModel
import com.example.emptyactivity.viewModels.SoundViewModel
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
    var PauseTimerText by remember { mutableStateOf("") }

    var hasShownHighScorePopup by rememberSaveable { mutableStateOf(false) }
    var showHighScorePopup by rememberSaveable { mutableStateOf(false) }

    val gameScoreViewModel = LocalGameScoreViewModel.current

    val displayMetrics = LocalContext.current.resources.displayMetrics

    val width = displayMetrics.widthPixels
    val height = displayMetrics.heightPixels

    LaunchedEffect(Unit) {
        gameViewModel.resetGame()
        gameViewModel.onGameOver = { score ->
            nav.navigate(Routes.GameOver)
        }
    }

    LaunchedEffect(Unit) {
        var lastTime = 0L

        while (true) {
            withFrameNanos { time ->
                if (lastTime != 0L) {
                    val deltaTime = (time - lastTime) / 1_000_000_000f // seconds
                    gameViewModel.update(deltaTime, width, height)
                    gameScoreViewModel.setCurrentScore(gameViewModel.Score)
                    scoreText = "${gameScoreViewModel.currentScore}"
                    PauseTimerText = 

                    // TODO: Add pop up highscore and display the score as the simple top number with no boxes (like original game)
//                    if (!hasShownHighScorePopup && gameScoreViewModel.currentScore > )

                    thingsToDraw = gameViewModel.GetCurrentFrame(spriteSheet)
                }
                lastTime = time
            }
        }
    }

    Canvas(Modifier.fillMaxSize().pointerInput(Unit) {
        detectTapGestures {
            // Put the code for the tap here
            gameViewModel.HandleScreenTap()
            soundViewModel.playJumpSound()
        }
    }) {
        // Render the game here
        thingsToDraw.forEach { thing ->
            thing(this)
        }
    }

    Row (
        modifier = Modifier.fillMaxSize().padding(top = (height / 20).dp),
        horizontalArrangement = Arrangement.Center
    ) {
        Card(
            Modifier.height(100.dp).width(200.dp),
            ) {
            Column (
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                if (gameScoreViewModel.currentScore == gameScoreViewModel.highScore) {
                    Text(
                        text = "Highscore!",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black.copy(alpha = 0.6f),
                        textAlign = TextAlign.Center
                    )
                }
                Text(
                    text = scoreText,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black.copy(alpha = 0.6f),
                    textAlign = TextAlign.Center)
            }
        }
    }

    Box(Modifier.fillMaxSize()) {
        IconButton(
            onClick = {
                // Navigate to settings
                gameViewModel.pause()
                nav.navigate(Routes.Settings)
            },
            modifier = Modifier.align(Alignment.TopEnd).padding(16.dp)
        ) {
            Icon(Icons.Default.Settings, contentDescription = "Settings")
        }

        if (gameViewModel.PauseTimer > 0f) {
            Text(
                text = gameViewModel.PauseTimer.roundToInt().toString(),
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                textAlign = TextAlign.Center
            )
        }
    }
}