package com.example.emptyactivity.gameplay

import androidx.lifecycle.ViewModel
import com.example.emptyactivity.sprites.SpriteFactory
import com.example.emptyactivity.sprites.SpriteFactory.renderBackgroundHorizontalFill

class GameViewModel: ViewModel() {

    val spriteSheet = ImageBitmap.imageResource(R.drawable.flappybird)
    
    private val _timer: Timer = Timer()

    fun GetCurrentFrame(): () -> Unit {
        return {
            renderBackgroundHorizontalFill(spriteSheet = spriteSheet, sprite = SpriteFactory.BG_NIGHT)
        }
    }
}