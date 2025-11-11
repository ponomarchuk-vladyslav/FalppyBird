package com.example.emptyactivity.entities

import android.view.Gravity
import androidx.compose.ui.unit.Velocity
import com.example.emptyactivity.helpers.Location
import com.example.emptyactivity.sprites.Sprite
import com.example.emptyactivity.sprites.SpriteFactory

data class Bird(val location: Location, var velocity: Float = 0f, val scale: Float = 8.0f, val gravity: Float = 0.015f, val jumpVelocity: Float = -0.85f
    val animationState: SpriteFactory.AnimationState = SpriteFactory.AnimationState(frames = listOf(
        Sprites.FLAPPYBIRD,
        SpriteFactory.FLAPPYBIRD2,
        SpriteFactory.FLAPPYBIRD3))) {


}