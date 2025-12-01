package com.example.emptyactivity.sealedClasses

import com.example.emptyactivity.helpers.Sprites
import com.example.emptyactivity.sprites.Sprite

sealed class BirdColor(val sprite1: Sprite, val sprite2: Sprite, val sprite3) {
    object Red : BirdColor(Sprites.FLAPPYBIRD)
    object Yellow
    object Blue
}