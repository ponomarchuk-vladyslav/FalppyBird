package com.example.emptyactivity.screens

import android.R.attr.text
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.emptyactivity.LocalNavController
import com.example.emptyactivity.R
import com.example.emptyactivity.sprites.SpriteFactory
import com.example.emptyactivity.sprites.SpriteFactory.renderBackgroundHorizontalFill

@ExperimentalMaterial3Api
@Composable
fun RegisterScreen() {
    //val nav = LocalNavController.current
    val spriteSheet = ImageBitmap.imageResource(R.drawable.flappybird)

    var text by remember {mutableStateOf("")}

    Box(modifier = Modifier
        .fillMaxSize()
    ){
        Canvas(Modifier.fillMaxSize()){
            renderBackgroundHorizontalFill(spriteSheet = spriteSheet, sprite = SpriteFactory.BG_NIGHT)
        }

        Column(modifier = Modifier.align(Alignment.Center)) {
            Text(
                "Register new Account",
                color = Color.White,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold
            )
            Row {
                Text(
                    "We are 3 programmers, currently studying at JAC.\n" +
                            "This is our AppDev2 project.",
                    color = Color.White,
                    fontSize = 16.sp
                )

                TextField(
                    value = text,
                    onValueChange = { text = it },
                    label = { Text("Write note here") },
                    textStyle = TextStyle(textAlign = TextAlign.Justify),
                    shape = RectangleShape,
                    modifier = Modifier.padding(3.dp).height(60.dp).weight(0.5f)
                )
            }
            Text(
                "Made by Greg, Tristan and Vlad.",
                color = Color.White,
                fontSize = 16.sp
            )
        }
    }
}