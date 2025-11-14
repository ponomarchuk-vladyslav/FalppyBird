package com.example.emptyactivity.screens

import androidx.compose.foundation.Canvas
import com.example.emptyactivity.R
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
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
import com.example.emptyactivity.sprites.SpriteFactory.renderBackgroundFill
import com.example.emptyactivity.sprites.SpriteFactory.renderBackgroundHorizontalFill
import com.example.emptyactivity.viewModels.AuthViewModel

@Composable
fun MainScreen(
    authViewModel: AuthViewModel = viewModel(factory= AuthViewModelFactory())
) {
    val nav = LocalNavController.current
    val spriteSheet = ImageBitmap.imageResource(R.drawable.flappybird)

    val user = authViewModel.currentUser().collectAsState()

    Box(modifier = Modifier
        .fillMaxSize()
        // .clickable{ nav.navigate()} should navigate to the game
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

        Text(
            text = ("Signed In As: " + user.value?.email) ?: "",
            modifier = Modifier.align(Alignment.TopStart).padding(16.dp)
        )

        Box(modifier = Modifier
            .align(Alignment.CenterStart)
            .padding(start = 10.dp)
            .size(80.dp)){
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
    }
}