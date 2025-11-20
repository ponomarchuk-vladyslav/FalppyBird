package com.example.emptyactivity.gameplay

import android.content.Context
import android.graphics.BitmapFactory
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.res.imageResource
import androidx.lifecycle.ViewModel
import com.example.emptyactivity.R
import com.example.emptyactivity.sprites.SpriteFactory
import com.example.emptyactivity.sprites.SpriteFactory.renderBackgroundHorizontalFill

class GameViewModel: ViewModel() {

    //private val _timer: Timer = Timer()

    fun GetCurrentFrame(context: Context): List<DrawScope.() -> Unit> {
        val bitmap = BitmapFactory.decodeResource(context.resources, R.drawable.flappybird)
        val spriteSheet = bitmap.asImageBitmap()
        
        return listOf {
            renderBackgroundHorizontalFill(spriteSheet = spriteSheet, sprite = SpriteFactory.BG_NIGHT)
        }
    }
}