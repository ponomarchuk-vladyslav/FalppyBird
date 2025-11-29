package com.example.emptyactivity.helpers

import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import com.example.emptyactivity.sprites.Sprite

object Sprites {
    private const val BG_W = 144
    private const val BG_H = 256
    private const val DAY_X = 0
    private const val NIGHT_X = 146

    val BG_DAY = Sprite(IntOffset(DAY_X + 1, 1), IntSize(BG_W - 2, BG_H - 2))
    val BG_NIGHT = Sprite(IntOffset(NIGHT_X + 1, 1), IntSize(BG_W - 2, BG_H - 2))

    val FLAPPYBIRD = Sprite(IntOffset(112,380), IntSize(25, 13))
    val FLAPPYBIRD2 = Sprite(IntOffset(112,407), IntSize(25, 13))
    val FLAPPYBIRD3 = Sprite(IntOffset(112,432), IntSize(25, 13))

    val BLUEBIRDBIRD = Sprite(IntOffset(84, 490), IntSize(25, 13))
    val BLUEBIRDIRD2 = Sprite(IntOffset(112, 328), IntSize(25, 13))
    val BLUEBIRD3 = Sprite(IntOffset(112, 354), IntSize(25, 13))

    val YELLOWBIRD = Sprite(IntOffset(0, 490), IntSize(25, 13))
    val YELLOWBIRD2 = Sprite(IntOffset(28, 490), IntSize(25, 13))
    val YELLOWBIRD3 = Sprite(IntOffset(56, 490), IntSize(25, 13))

    val SCOREBOX = Sprite(IntOffset(3, 259), IntSize(113, 57))

    val LEADERBOARD = Sprite(IntOffset(414, 118), IntSize(52, 29))

    val FLOOR = Sprite(IntOffset(292, 0), IntSize(168,56))
    val PLAY = Sprite(IntOffset(354, 118), IntSize(52, 29))
    val TAPTOPLAY = Sprite(IntOffset(292, 91), IntSize(57, 49))
    val OK = Sprite(IntOffset(462, 42), IntSize(40, 14))
    val BROWN_PIPE1 = Sprite(IntOffset(0, 323), IntSize(25, 160))
    val BROWN_PIPE2 = Sprite(IntOffset(), IntSize(25, 160))
    val GET_READY = Sprite(IntOffset(295, 59), IntSize(92, 21))
    val GAME_OVER = Sprite(IntOffset(395, 59), IntSize(96, 21))
    val PAUSE = Sprite(IntOffset(121, 306), IntSize(13, 14))
    val NEW = Sprite(IntOffset(112, 501), IntSize(16, 7))
    val BRONZE_COIN = Sprite(IntOffset(), IntSize())
    val SILVER_COIN = Sprite(IntOffset(), IntSize())
    val GOLD_COIN = Sprite(IntOffset(), IntSize())
    val PLATINUM_COIN = Sprite(IntOffset(), IntSize())
}