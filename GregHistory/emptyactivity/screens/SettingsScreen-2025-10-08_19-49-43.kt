package com.example.emptyactivity.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Canvas
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.res.imageResource
import com.example.emptyactivity.LocalNavController
import com.example.emptyactivity.R

@Composable
fun SettingsScreen(){
    val nav = LocalNavController
    val spriteSheet = ImageBitmap.imageResource(R.drawable.flappybird)

    Box(modifier = Modifier.fillMaxSize()){
        Canvas(Modifier.fillMaxSize()){
            val
        }
    }
}