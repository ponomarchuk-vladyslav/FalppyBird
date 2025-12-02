package com.example.emptyactivity.gameplay

import android.content.Context
import android.graphics.BitmapFactory
import android.system.Os.pipe
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.imageResource
import androidx.lifecycle.ViewModel
import com.example.emptyactivity.R
import com.example.emptyactivity.entities.Bird
import com.example.emptyactivity.helpers.Location
import com.example.emptyactivity.sprites.SpriteFactory
import com.example.emptyactivity.sprites.SpriteFactory.renderBackgroundHorizontalFill
import kotlin.collections.plusAssign

class GameViewModel: ViewModel() {
    private var _pipes: MutableList<Pipe> = mutableListOf()
    private var _bird: Bird = Bird(Location(0f, 0f))

    var CurrentPipeSpawnDelay: Float = 2f
    var CurrentPipeSpeed: Int = 300
    private var _pipeSpawnDelay: Float = 0f

    private var _isGameOver: Boolean = false
    private var _pauseTimer: Float = 0f
    val PauseTimer: Float
        get() = _pauseTimer
    private var _score: Int = 0

    val Score: Int
        get() = _score
    var onGameOver: ((score: Int) -> Unit)? = null

    fun update(dt: Float, screenX: Int, screenY: Int) {
        if (_pauseTimer <= 0f) {
            if (_bird.location.x == 0f && _bird.location.y == 0f) {
                _bird = Bird(
                    Location(200f, (screenY / 2).toFloat()),
                    gravity = 150f,
                    jumpVelocity = -250f
                )
                _isGameOver = false
            } else {
                _bird.update(dt)
            }

            _pipes.forEach { pipe ->
                pipe.SCALE = (screenY / 300).toInt()
                pipe.update(dt, screenWidth = screenX, screenHeight = screenY)

                if (pipe.RightSideBorderX < _bird.location.x && !pipe.Passed) {
                    _score += 1
                    pipe.Passed = true
                }
            }

            _pipes = _pipes.filter { pipe ->
                !pipe.Remove
            }.toMutableList()

            if (_pipeSpawnDelay <= 0f) {
                _pipes.add(
                    Pipe(speed = CurrentPipeSpeed, screenWidth = screenX, screenHeight = screenY)
                )
                _pipeSpawnDelay = CurrentPipeSpawnDelay
            }

            _pipeSpawnDelay -= dt;

            CheckBirdCollision()
            CheckIfBirdOutOfBounds(screenY)
        } else {
            _pauseTimer -= dt
        }
    }

    fun GetCurrentFrame(spriteSheet: ImageBitmap): List<DrawScope.() -> Unit> {
        var output = mutableListOf<DrawScope.() -> Unit>()

        output.add { renderBackgroundHorizontalFill(spriteSheet = spriteSheet, sprite = SpriteFactory.BG_NIGHT) }
        _pipes.forEach { pipe ->
            output += pipe.render(spriteSheet)
        }

        _bird.render(spriteSheet).forEach { thing ->
            output += thing
        }

        return output
    }

    fun HandleScreenTap() {
        if (_pauseTimer <= 0f) {
            _bird.jump()
        }
    }

    fun CheckBirdCollision() {
        if (_isGameOver) return
        _pipes.forEach { pipe ->
            if (pipe.CheckIfCollides(_bird.hitbox)) {
                _isGameOver = true
                onGameOver?.invoke(_score)
            }
        }
    }

    fun CheckIfBirdOutOfBounds(screenHeight: Int) {
        if (_isGameOver) return
        if (_bird.hitbox.y < 0 || _bird.hitbox.y + _bird.hitbox.height > screenHeight) {
            _isGameOver = true
            onGameOver?.invoke(_score)
        }
    }

    fun resetGame(){
        if (_isGameOver) {
            _bird = Bird(Location(0f, 0f))
            _pipes.clear()
            _isGameOver = false
            _pipes
            _score = 0
        }
    }

    fun pause() {
        _pauseTimer = 3f
    }
}