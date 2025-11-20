package com.example.emptyactivity.gameplay

import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.res.imageResource
import androidx.lifecycle.ViewModel
import com.example.emptyactivity.R
import com.example.emptyactivity.sprites.SpriteFactory
import com.example.emptyactivity.sprites.SpriteFactory.renderBackgroundHorizontalFill

class GameViewModel: ViewModel() {
    val spriteSheet = ImageBitmap.imageResource(R.drawable.flappybird)

    private val _timer: Timer = Timer()

    fun GetCurrentFrame(): List<DrawScope.() -> Unit> {
        return listOf {
            renderBackgroundHorizontalFill(spriteSheet = spriteSheet, sprite = SpriteFactory.BG_NIGHT)
        }
    }
}