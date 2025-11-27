package com.example.emptyactivity.helpers

import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import com.example.emptyactivity.sprites.Sprite

object Sprites {

    //    val BG_DAY = Sprite(IntOffset(0, 0), IntSize(165, 250))
//    val BG_NIGHT = Sprite(IntOffset(145,0), IntSize(165,250))
    private const val BG_W = 144
    private const val BG_H = 256
    private const val DAY_X = 0
    private const val NIGHT_X = 146

    val BG_DAY = Sprite(IntOffset(DAY_X + 1, 1), IntSize(BG_W - 2, BG_H - 2))
    val BG_NIGHT = Sprite(IntOffset(NIGHT_X + 1, 1), IntSize(BG_W - 2, BG_H - 2))

    val FLAPPYBIRD = Sprite(IntOffset(114, 376), IntSize(23, 24))
    val FLAPPYBIRD2 = Sprite(IntOffset(114, 402), IntSize(23, 24))
    val FLAPPYBIRD3 = Sprite(IntOffset(114, 428), IntSize(23, 23))

    val BLUEBIRD3 = Sprite(IntOffset(114, 354), IntSize(23, 24))
    val BLUEBIRDIRD2 = Sprite(IntOffset(114, 328), IntSize(23, 23))
    val BLUEBIRDBIRD = Sprite(IntOffset(86, 486), IntSize(23, 23))
    
    val YELLOWBIRD = Sprite(IntOffset(0, 486), IntSize(23, 23))
    val YELLOWBIRD2 = Sprite(IntOffset(28, 486), IntSize(23, 23))
    val YELLOWBIRD3 = Sprite(IntOffset(56, 486), IntSize(23, 23))
}

// 463 close to yellow 64