package com.example.emptyactivity.screens

import android.R.attr.password
import android.content.res.Configuration
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.emptyactivity.LocalNavController
import com.example.emptyactivity.R
import com.example.emptyactivity.helpers.InputRowString
import com.example.emptyactivity.sprites.SpriteFactory
import com.example.emptyactivity.sprites.SpriteFactory.renderBackgroundHorizontalFill

@ExperimentalMaterial3Api
@Composable
fun ContactScreen() {
    val nav = LocalNavController.current
    val spriteSheet = ImageBitmap.imageResource(R.drawable.flappybird)

    val configuration = LocalConfiguration.current

    var email by rememberSaveable {mutableStateOf("")}
    var phoneNumber by rememberSaveable {mutableStateOf("")}
    var message by rememberSaveable {mutableStateOf("")}

    val bgGradiant = Brush.verticalGradient(listOf(Color(0xFF1E3A8A), Color(0xFF2563EB), Color(0xFF3B82F6), ))

    Box(modifier = Modifier.fillMaxSize().background(bgGradiant)){
        Column(modifier = Modifier.padding(15.dp), horizontalAlignment = Alignment.CenterHorizontally) {

            Row(Modifier.fillMaxWidth().padding(vertical = 16.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = { nav.popBackStack() }) { Icon(Icons.Default.ArrowBack, "Back", tint = Color.White,
                    modifier = Modifier.size(28.dp)) }

                Text(text = "CONTACT US", fontSize = 28.sp, fontWeight = FontWeight.Black, color = Color.White, letterSpacing = 2.sp)
                Spacer(Modifier.size(48.dp))
            }
            
            when (configuration.orientation) {
                Configuration.ORIENTATION_PORTRAIT -> {
                    Column(Modifier.padding(top = 20.dp, bottom = 20.dp).weight(0.5f)) {
                        Card(Modifier.weight(1f), shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(Color(0xFF1E293B).copy(0.9f))) {
                            Box (Modifier.padding(10.dp).fillMaxSize()) {
                                InputRowString(
                                    "Email",
                                    "i.e. joe@bob.com",
                                    email,
                                    {
                                        email = it
                                    })
                                InputRowString(
                                    "Phone Number",
                                    "000-000-0000",
                                    phoneNumber,
                                    {
                                        phoneNumber = it
                                    })
                                InputRowString(
                                    "Message",
                                    "Type your message here...",
                                    message,
                                    {
                                        message = it
                                    })
                            }
                        }
                    }

                    Card(
                        Modifier.weight(0.5f).padding(top = 20.dp, bottom = 20.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(Color(0xFF1E293B).copy(0.9f))) {
                        Column(Modifier.padding(10.dp)) {
                            InputRowString(
                                "Email",
                                "i.e. joe@bob.com",
                                email,
                                {
                                    email = it
                                })
                            InputRowString(
                                "Phone Number",
                                "000-000-0000",
                                phoneNumber,
                                {
                                    phoneNumber = it
                                })
                            InputRowString(
                                "Message",
                                "Type your message here...",
                                message,
                                {
                                    message = it
                                })
                        }
                    }
                } else -> {
                Row (Modifier.padding(top = 20.dp, bottom = 20.dp).weight(0.5f),
                    horizontalArrangement = Arrangement.Absolute.SpaceBetween) {
                    Column (Modifier.weight(0.5f)) {
                        InputRowString(
                            "Email",
                            "i.e. joe@bob.com",
                            email,
                            {
                                email = it
                            })
                        InputRowString(
                            "Phone Number",
                            "000-000-0000",
                            phoneNumber,
                            {
                                phoneNumber = it
                            })
                    }
                    Box(Modifier.width(50.dp))
                    Column (Modifier.weight(0.5f)) {
                        InputRowString(
                            "Message",
                            "Type your message here...",
                            message,
                            {
                                message = it
                            })
                    }
                }
            }
            }
            Button(onClick = {
            }) {
                Text("Send")
            }
        }
    }
}