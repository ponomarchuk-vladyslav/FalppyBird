package com.example.emptyactivity.screens

import android.content.res.Configuration
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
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
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.emptyactivity.R
import com.example.emptyactivity.helpers.InputRowString
import com.example.emptyactivity.sprites.SpriteFactory
import com.example.emptyactivity.sprites.SpriteFactory.renderBackgroundHorizontalFill

@ExperimentalMaterial3Api
@Composable
fun RegisterScreen() {
    //val nav = LocalNavController.current
    val spriteSheet = ImageBitmap.imageResource(R.drawable.flappybird)

    val configuration = LocalConfiguration.current

    var email by remember {mutableStateOf("")}
    var username by remember {mutableStateOf("")}
    var password by remember {mutableStateOf("")}
    var repeatPassword by remember {mutableStateOf("")}

    Box(modifier = Modifier
        .fillMaxSize()
    ){
        Canvas(Modifier.fillMaxSize()){
            renderBackgroundHorizontalFill(spriteSheet = spriteSheet, sprite = SpriteFactory.BG_NIGHT)
        }

        Column(modifier = Modifier.padding(15.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                "Register new Account",
                color = Color.White,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold
            )
            when (configuration.orientation) {
                Configuration.ORIENTATION_LANDSCAPE -> {
                    Column(Modifier.padding(top = 20.dp, bottom = 20.dp)) {
                        InputRowString(
                            "Email",
                            "i.e. joe@bob.com",
                            email,
                            {
                                email = it
                            })
                        InputRowString(
                            "Username",
                            "Username",
                            username,
                            {
                                username = it
                            })
                        InputRowString(
                            "Password",
                            "Password",
                            password,
                            {
                                password = it
                            })
                        InputRowString(
                            "Confirm",
                            "Repeat Password",
                            repeatPassword,
                            {
                                repeatPassword = it
                            })
                    }
                } else -> {
                    Row (Modifier.padding(top = 20.dp, bottom = 20.dp),
                        horizontalArrangement = Arrangement.Absolute.SpaceBetween) {
                        Column {
                            InputRowString(
                                "Email",
                                "i.e. joe@bob.com",
                                email,
                                {
                                    email = it
                                })
                            InputRowString(
                                "Username",
                                "Username",
                                username,
                                {
                                    username = it
                                })
                            InputRowString(
                                "Password",
                                "Password",
                                password,
                                {
                                    password = it
                                })
                            InputRowString(
                                "Confirm",
                                "Repeat Password",
                                repeatPassword,
                                {
                                    repeatPassword = it
                                })
                        }
                        Column {
                            InputRowString(
                                "Email",
                                "i.e. joe@bob.com",
                                email,
                                {
                                    email = it
                                })
                            InputRowString(
                                "Username",
                                "Username",
                                username,
                                {
                                    username = it
                                })
                            InputRowString(
                                "Password",
                                "Password",
                                password,
                                {
                                    password = it
                                })
                            InputRowString(
                                "Confirm",
                                "Repeat Password",
                                repeatPassword,
                                {
                                    repeatPassword = it
                                })
                        }
                    }
                Column {
                    InputRowString(
                        "Email",
                        "i.e. joe@bob.com",
                        email,
                        {
                            email = it
                        })
                    InputRowString(
                        "Username",
                        "Username",
                        username,
                        {
                            username = it
                        })
                    InputRowString(
                        "Password",
                        "Password",
                        password,
                        {
                            password = it
                        })
                    InputRowString(
                        "Confirm",
                        "Repeat Password",
                        repeatPassword,
                        {
                            repeatPassword = it
                        })
                }
                }
            }
            Button(onClick = {
                // Save login details and send user to the main screen
            }) {
                Text("Register")
            }
        }
    }
}