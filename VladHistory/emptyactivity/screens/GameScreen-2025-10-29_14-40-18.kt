package com.example.emptyactivity.screens

import androidx.compose.runtime.Composable
import com.example.emptyactivity.sprites.SpriteFactory
import com.example.emptyactivity.sprites.SpriteFactory.renderBackgroundHorizontalFill

@Composable
class GameScreen {
    Canvas(Modifier.fillMaxSize()){
        renderBackgroundHorizontalFill(spriteSheet = spriteSheet, sprite = SpriteFactory.BG_NIGHT)
    }
}