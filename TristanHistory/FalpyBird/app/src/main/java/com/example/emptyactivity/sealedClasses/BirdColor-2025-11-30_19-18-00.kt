package com.example.emptyactivity.sealedClasses

import com.example.emptyactivity.helpers.Sprites
import com.example.emptyactivity.sprites.Sprite

sealed class BirdColor {

    private constructor(sprite1: Sprite, sprite2: Sprite, val sprite3: Sprite)
    object Red : BirdColor(Sprites.FLAPPYBIRD, Sprites.FLAPPYBIRD2, Sprites.FLAPPYBIRD3)
    object Yellow : BirdColor(Sprites.YELLOWBIRD, Sprites.YELLOWBIRD2, Sprites.YELLOWBIRD3)
    object Blue : BirdColor(Sprites.BLUEBIRDBIRD, Sprites.BLUEBIRDIRD2, Sprites.BLUEBIRD3)
}