package com.example.emptyactivity.graphics

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.imageResource
import com.example.emptyactivity.R
import com.example.emptyactivity.sprites.Sprite

@Composable
fun ImageSheet(): ImageBitmap = ImageBitmap.imageResource(R.drawable.flappybird)

class SpritePainter(private val sheet: ImageBitmap, private val sprite: Sprite): Painter(){
    override val 
}