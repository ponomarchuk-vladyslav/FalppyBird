package com.example.emptyactivity.sprites

import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize

data class Sprite(val offset: IntOffset, val size: IntSize)

object SpriteFactory{
    val BG_DAY = Sprite(IntOffset(0,0), IntSize(175,250))

    val FLAPPYBIRD = Sprite(IntOffset(62,982), IntSize(34,34))
}