package com.example.emptyactivity.gameplay

import androidx.lifecycle.ViewModel
import com.example.emptyactivity.sprites.SpriteFactory
import com.example.emptyactivity.sprites.SpriteFactory.renderBackgroundHorizontalFill

class GameViewModel: ViewModel() {
    private val _timer: Timer = Timer()

    fun GetCurrentFrame() {
        return {
            renderBackgroundHorizontalFill(spriteSheet = spriteSheet, sprite = SpriteFactory.BG_NIGHT)
        }
        renderBackgroundHorizontalFill(spriteSheet = spriteSheet, sprite = SpriteFactory.BG_NIGHT)
    }
}