package com.example.emptyactivity.sealedClasses

import com.example.emptyactivity.sprites.Sprite

sealed class BirdColor(val sprite1: Sprite) {
    object Red : BirdColor(Sprites.)
    object Yellow
    object Blue
}