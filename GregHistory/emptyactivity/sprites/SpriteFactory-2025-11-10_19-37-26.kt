package com.example.emptyactivity.sprites

import android.icu.number.Scale
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import kotlin.math.roundToInt
import kotlin.time.Duration

data class Sprite(val offset: IntOffset, val size: IntSize)

data class RenderInfo(val sourceOffset: IntOffset, val sourceSize: IntSize, val drawOffset: IntOffset, val drawSize: IntSize)

object SpriteFactory{

    fun getBackgroundFillRender(sprite: Sprite, canvasWidth: Float, canvasHeight: Float): RenderInfo{
        val spriteWidthToHeight = sprite.size.width.toFloat() / sprite.size.height
        val screenWidthToHeight = canvasWidth / canvasHeight
        
        val scale: Float
        val drawWidth: Int
        val drawHeight: Int
        val drawX: Int
        val drawY: Int

        if (screenWidthToHeight > spriteWidthToHeight){
            // Canvas wider than the sprite
            scale =  canvasWidth / sprite.size.width
            drawWidth = canvasWidth.roundToInt()
            drawHeight = (sprite.size.height * scale).roundToInt()
            drawX = 0
            drawY = ((canvasHeight - drawHeight) / 2).roundToInt()
        } else {
            // Canvas taller
            scale =  canvasHeight / sprite.size.height
            drawWidth = (sprite.size.width * scale).roundToInt()
            drawHeight = canvasHeight.roundToInt()
            drawX = ((canvasWidth - drawWidth) / 2).roundToInt()
            drawY = 0
        }
        return RenderInfo(sourceOffset = sprite.offset, sourceSize = sprite.size, drawOffset = IntOffset(drawX, drawY), drawSize = IntSize(drawWidth, drawHeight))
    }

    fun DrawScope.renderBackgroundFill(spriteSheet: ImageBitmap, sprite: Sprite){
        val renderInfo = getBackgroundFillRender(sprite = sprite, canvasWidth = size.width, canvasHeight = size.height)

        drawImage(image = spriteSheet, srcOffset = renderInfo.sourceOffset, srcSize = renderInfo.sourceSize, dstOffset = renderInfo.drawOffset,  dstSize = renderInfo.drawSize)
    }

    fun DrawScope.renderBackgroundHorizontalFill(spriteSheet: ImageBitmap, sprite: Sprite){
        val spriteRatio = sprite.size.width.toFloat() / sprite.size.height
        val tileHeight = size.height.roundToInt()
        val tileWidth = (size.height * spriteRatio).roundToInt()

        var x = 0
        while (x < size.width){
            drawImage(image = spriteSheet, srcOffset = sprite.offset, srcSize = sprite.size, dstOffset = IntOffset(x,0),  dstSize = IntSize(tileWidth, tileHeight))
            x+= tileWidth
        }
    }

    fun DrawScope.renderSprite(spriteSheet: ImageBitmap, sprite: Sprite, x: Float, y: Float, width: Float? = null, height: Float? = null){
        val drawWidth = width?.roundToInt() ?: sprite.size.width
        val drawHeight = height?.roundToInt() ?: sprite.size.height

        drawImage(image = spriteSheet, srcOffset = sprite.offset, srcSize = sprite.size, dstOffset = IntOffset(x.roundToInt(), y.roundToInt()), dstSize = IntSize(drawWidth, drawHeight))
    }

    fun DrawScope.renderAnimatedSprite(spriteSheet: ImageBitmap, frames: List<Sprite>, frameIndex: Int, x: Float, y: Float, scale: Float = 1.0f){
        val currentFrame = frames[frameIndex %  frames.size]
        val scaleWidth = (currentFrame.size.width * scale)
        val scaleHeight = (currentFrame.size.height * scale)

        renderSprite(spriteSheet = spriteSheet, sprite = currentFrame, x = x, y = y, width = scaleWidth, height = scaleHeight)
    }

    data class AnimationState(val frames: List<Sprite>, var currentFrame: Int = 0, val frameDuration: Long = 100, var lastFrameTime: Long = 0){
        fun updateFrame(currentTime: Long){
            if (currentTime - lastFrameTime >= frameDuration){
                currentFrame = (currentFrame + 1) % frames.size
                lastFrameTime = currentTime
            }
        }
    }

    fun DrawScope.renderSpriteWithState(spriteSheet: ImageBitmap, animationState: AnimationState, x: Float, y: Float, scale: Float = 1.0f){
        renderAnimatedSprite(spriteSheet = spriteSheet, frames = animationState.frames, frameIndex = animationState.currentFrame, x = x, y = y, scale = scale)
    }
}