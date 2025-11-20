package com.example.emptyactivity.entities


import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.rotate
import com.example.emptyactivity.helpers.Hitbox
import com.example.emptyactivity.helpers.Location
import com.example.emptyactivity.helpers.Sprites
import com.example.emptyactivity.sprites.SpriteFactory
import com.example.emptyactivity.sprites.SpriteFactory.renderSpriteWithState
import com.example.emptyactivity.sprites.SpriteFactory.renderSpriteWithoutState
import java.util.Collections.rotate

data class Bird(val location: Location, var velocity: Float = 0f, val scale: Float = 8.0f, val gravity: Float = 0.0015f, val jumpVelocity: Float = -0.85f,
    val animationState: SpriteFactory.AnimationState = SpriteFactory.AnimationState(frames = listOf(
        Sprites.FLAPPYBIRD,
        Sprites.FLAPPYBIRD2,
        Sprites.FLAPPYBIRD3), frameDuration = 100))
    {

    val hitbox: Hitbox = Hitbox(location = location, width = Sprites.FLAPPYBIRD.size.width * scale - 40, height = Sprites.FLAPPYBIRD.size.height * scale - 55)
        val rotation: Float get() {
            val maxRotation = 25f
            val velocityRange = 1.5f
            return (velocity / velocityRange * maxRotation).coerceIn(-maxRotation, maxRotation)
        }

        fun update(deltaTime: Long) {
            velocity += gravity * deltaTime
            velocity = velocity.coerceIn(-1.2f, 1.5f)
            location.update(addX = 0f, addY = (velocity * deltaTime))

            animationState.updateFrame(currentTime = System.currentTimeMillis())
        }

        fun jump(){
            velocity = jumpVelocity
        }

        fun render(spriteSheet: ImageBitmap, debugMode: Boolean = false): List<DrawScope.() -> Unit> {
            val spriteWidth = Sprites.FLAPPYBIRD.size.width * scale
            val spriteHeight = Sprites.FLAPPYBIRD.size.height * scale

            val output: MutableList<DrawScope.() -> Unit> = mutableListOf()

            output.add {
                rotate(
                    degrees = rotation,
                    pivot = Offset(
                        x = location.x + spriteWidth / 2,
                        y = location.y + spriteHeight / 2
                    )
                ) {
                    renderSpriteWithState(
                        spriteSheet = spriteSheet,
                        animationState = animationState,
                        x = location.x,
                        y = location.y,
                        scale = scale
                    )
                }
            }

            if (debugMode){
                output.add {
                    with(hitbox) {
                        renderDebug()
                    }
                }
            }
        }

        fun render(spriteSheet: ImageBitmap): List<DrawScope.() -> Unit> {
            val topY = (_location.y - (_gap / 2)) - (SpriteFactory.PIPE_GREEN_TOP.size.height * SCALE)
            val bottomY = _location.y + (_gap / 2)

            val x = _location.x - (SpriteFactory.PIPE_GREEN_TOP.size.width / 2)

            return listOf() {
                renderSpriteWithoutState(spriteSheet, SpriteFactory.PIPE_GREEN_TOP, x.toInt(), topY.toInt(), SCALE)
                renderSpriteWithoutState(spriteSheet, SpriteFactory.PIPE_GREEN_BOTTOM, x.toInt(), bottomY.toInt(), SCALE)
            }
        }
    }