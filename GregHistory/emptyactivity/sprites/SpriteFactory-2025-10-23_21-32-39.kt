package com.example.emptyactivity.sprites

import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import kotlin.math.roundToInt

data class Sprite(val offset: IntOffset, val size: IntSize)

data class RenderInfo(val sourceOffset: IntOffset, val sourceSize: IntSize, val drawOffset: IntOffset, val drawSize: IntSize)

object SpriteFactory{
    val BG_DAY = Sprite(IntOffset(0,0), IntSize(165,250))
    val BG_NIGHT = Sprite(IntOffset(145,0), IntSize(165,250))

    val FLAPPYBIRD = Sprite(IntOffset(110,380), IntSize(25, 24))
    val FLAPPYBIRD2 = Sprite(IntOffset(110,405), IntSize(25, 24))
    val FLAPPYBIRD3 = Sprite(IntOffset(110,425), IntSize(25, 24))

    fun getBackgroundFilLRender(sprite: Sprite, screenWith: Float, screenHeight: Float): RenderInfo{
        val spriteWidthToHeight = sprite.size.width.toFloat() / sprite.size.height
        val canvasHeight = screenWith / screenHeight
        
        val scale: Float
        val drawWidth: Int
        val drawHeight: Int
        val drawX: Int
        val drawY: Int

        if (canvasHeight > spriteWidthToHeight){
            // Canvas wider than the sprite
            scale =  canvasHeight / sprite.size.width
            drawWidth = canvasHeight.roundToInt()
            drawHeight = (sprite.size.height * scale).roundToInt()
            drawX = 0
            drawY = ((canvasHeight - drawHeight) / 2).roundToInt()
        } else {
            // Canvas wider than the sprite
            scale =  canvasHeight / sprite.size.width
            drawWidth = (sprite.size.width * scale).roundToInt()
            drawHeight = canvasHeight
            drawX = 0
            drawY = ((canvasHeight - drawHeight) / 2).roundToInt()
        }

    }
}