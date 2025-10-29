package com.example.emptyactivity.screens

import androidx.compose.runtime.Composable
import com.example.emptyactivity.sprites.SpriteFactory
import com.example.emptyactivity.sprites.SpriteFactory.renderBackgroundHorizontalFill

@Composable
class GameScreen {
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
}