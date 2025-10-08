package com.example.emptyactivity.sprites

import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize

data class Sprite(val offset: IntOffset, val size: IntSize)

object SpriteFactory{
    val BG_DAY = Sprite(IntOffset(0,0), IntSize(165,250))

    val FLAPPYBIRD = Sprite(IntOffset(162,982), IntSize(34, 24))
}