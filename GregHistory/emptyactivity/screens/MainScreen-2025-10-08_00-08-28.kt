package com.example.emptyactivity.screens

import android.view.RoundedCorner
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import com.example.emptyactivity.R
import androidx.compose.foundation.clickable
import androidx.compose.foundation.content.MediaType.Companion.Text
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.input.pointer.PointerIcon.Companion.Text
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.semantics.SemanticsProperties.Text
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType.Companion.Text
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.emptyactivity.LocalNavController
import com.example.emptyactivity.sprites.SpriteFactory

@Composable
fun MainScreen() {
    val nav = LocalNavController.current
    val spriteSheet = ImageBitmap.imageResource(R.drawable.flappybird)

    Box(modifier = Modifier
        .fillMaxSize()
        // .clickable{ nav.navigate()} should navigate to the game
    ){
        Canvas(Modifier.fillMaxSize()){
            val background = SpriteFactory.BG_DAY
            val backgroundRatio = background.size.width.toFloat() / background.size.height
            val backgroundHeight = size.height
            val backgroundWidth = backgroundHeight * backgroundRatio
            val horizontalOffset = ((size.width - backgroundWidth) / 2f).toInt()

            drawImage(image = spriteSheet, srcOffset = background.offset, srcSize = background.size, dstOffset = IntOffset(horizontalOffset, 0), dstSize = IntSize(backgroundWidth.toInt(), backgroundHeight.toInt()))
        }

        IconButton(onClick = {
            // Navigate to settings
        },
            modifier = Modifier.align(Alignment.TopEnd).padding(16.dp)) {
            Icon(Icons.Default.Settings, contentDescription = "Settings")
        }

        Box(modifier = Modifier
            .align(Alignment.CenterStart)
            .padding(start = 16.dp)
            .size(120.dp)
            .background(Color.Red)
            .border(2.dp, Color.Red, RoundedCornerShape(4.dp))){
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