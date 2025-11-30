package com.example.emptyactivity.helpers

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Canvas
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.unit.dp

@Composable
private fun GameOverSprite(spriteSheet: ImageBitmap, isLandscape: Boolean){
    val width = if (isLandscape) 144.dp else 192.dp
    val height = if (isLandscape) 32.dp else 42.dp

    Canvas(modifier = Modifier.si)
}