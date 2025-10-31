package com.example.emptyactivity.screens

import android.graphics.Canvas
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.emptyactivity.sprites.SpriteFactory
import com.example.emptyactivity.sprites.SpriteFactory.renderBackgroundHorizontalFill

@Composable
fun GameScreen {
    Canvas(Modifier.fillMaxSize()) {
        renderBackgroundHorizontalFill(spriteSheet = spriteShee, sprite = SpriteFactory.BG_NIGHT)
    }
}