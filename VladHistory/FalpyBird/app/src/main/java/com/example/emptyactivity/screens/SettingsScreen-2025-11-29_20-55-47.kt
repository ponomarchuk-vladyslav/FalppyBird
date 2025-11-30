package com.example.emptyactivity.screens

import android.R.attr.fontWeight
import android.content.res.Configuration
import android.media.MediaPlayer
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Canvas
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.emptyactivity.LocalNavController
import com.example.emptyactivity.R
import com.example.emptyactivity.Routes
import com.example.emptyactivity.factories.AuthViewModelFactory
import com.example.emptyactivity.factories.SoundViewModelFactory
import com.example.emptyactivity.helpers.InputRowString
import com.example.emptyactivity.sealedClasses.ResultAuth
import com.example.emptyactivity.sprites.SpriteFactory
import com.example.emptyactivity.viewModels.AuthViewModel
import kotlin.math.roundToInt
import com.example.emptyactivity.viewModels.SoundViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    authViewModel: AuthViewModel = viewModel(factory = AuthViewModelFactory()),
    soundViewModel: SoundViewModel = viewModel(factory = SoundViewModelFactory(LocalContext.current))){
    val nav = LocalNavController.current
    val spriteSheet = ImageBitmap.imageResource(R.drawable.flappybird)

    val userState = authViewModel.currentUser().collectAsState()

    var username by rememberSaveable { mutableStateOf("") }

    val signOutResult by authViewModel.signOutResult.collectAsState(ResultAuth.Inactive)
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(signOutResult) {
        signOutResult?.let {
            if (it is ResultAuth.Inactive) {
                return@LaunchedEffect
            }

            if (it is ResultAuth.InProgress) {
                snackbarHostState.showSnackbar("Sign-out In Progress")

                return@LaunchedEffect
            }

            if (it is ResultAuth.Success && it.data) {
                snackbarHostState.showSnackbar("Sign-out Successful")

                nav.navigate(Routes.Main)
            } else if (it is ResultAuth.Failure || it is ResultAuth.Success) {
                //Not sure if it can ge to this point
                snackbarHostState.showSnackbar("Sign-Out Unsuccessful")
            }
        }
    }

    val bgGradiant = Brush.verticalGradient(listOf(Color(0xFF1E3A8A), Color(0xFF2563EB), Color(0xFF3B82F6)))

    val configuration = LocalConfiguration.current

    var width = 1f

    when (configuration.orientation) {
        Configuration.ORIENTATION_LANDSCAPE -> {
            width = 0.5f
        }
    }

    Box(modifier = Modifier.fillMaxSize().background(bgGradiant)) {
        Column(
            modifier = Modifier.padding(15.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                Modifier.fillMaxWidth().padding(vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { nav.popBackStack() }) {
                    Icon(
                        Icons.Default.ArrowBack, "Back", tint = Color.White,
                        modifier = Modifier.size(28.dp)
                    )
                }

                Text(
                    text = "SETTINGS",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Black,
                    color = Color.White,
                    letterSpacing = 2.sp
                )
                Spacer(Modifier.size(48.dp))
            }

            Card(
                Modifier.padding(vertical = 20.dp).fillMaxWidth(width),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(Color(0xFF1E293B).copy(0.9f))
            ) {
                LazyColumn(Modifier.padding(10.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    item {
                        Text(
                            "Volume",
                            color = Color.White,
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    item {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                "Sound",
                                fontSize = 20.sp,
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(vertical = 8.dp)
                            )
                            Slider(
                                value = soundViewModel.SoundsVolume,
                                onValueChange = {
                                    soundViewModel.setSoundVolume(it)
                                },
                                steps = 9,
                                modifier = Modifier.weight(0.5f).padding(horizontal = 5.dp)
                            )
                            Text(
                                "${(soundViewModel.SoundsVolume * 100).roundToInt()}%",
                                fontSize = 20.sp,
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(vertical = 8.dp)
                            )
                        }
                    }
                    item {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                "Music",
                                fontSize = 20.sp,
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(vertical = 8.dp)
                            )
                            Slider(
                                value = soundViewModel.MusicVolume,
                                onValueChange = {
                                    soundViewModel.setMusicVolume(it)
                                },
                                steps = 9,
                                modifier = Modifier.weight(0.5f).padding(horizontal = 5.dp)
                            )
                            Text(
                                "${(soundViewModel.MusicVolume * 100).roundToInt()}%",
                                fontSize = 20.sp,
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(vertical = 8.dp)
                            )
                        }
                    }
                    item {
                        Text(
                            "Links",
                            color = Color.White,
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    item {
                        Button(onClick = {
                            // About Us Screen
                            nav.navigate(Routes.AboutUs)
                        } /* You can also set your color or paddings etc */,
                            colors = ButtonDefaults.buttonColors(Color(0xFF1E293B).copy(0.9f))) {
                            Text(
                                "About Us",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(vertical = 8.dp)
                            )
                        }
                    }
                    item {
                        Button(onClick = {
                            nav.navigate(Routes.Gamble)
                        } /* You can also set your color or paddings etc */,
                            colors = ButtonDefaults.buttonColors(Color(0xFF1E293B).copy(0.9f))) {
                            Text(
                                "Gamble",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(vertical = 8.dp)
                            )
                        }
                    }
                    item {
                        Text(
                            "User",
                            color = Color.White,
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    if (userState.value != null && userState.value!!.email != "" && userState.value!!.username == "Anonymous") {
                        item {
                            InputRowString(
                                "Username",
                                "i.e. username123",
                                username,
                                {
                                    username = it
                                }
                            )

                            Button(onClick = {
                                authViewModel.setUsername(username)
                            }) {
                                Column {
                                    Text("Set Username")

                                    Spacer(Modifier.height(2.dp))

                                    Text(
                                        "(Make sure it is the one you want, " +
                                                "you will not be able to change it!)",
                                        fontSize = 10.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Column(
                modifier = Modifier.fillMaxSize().padding(16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    "Settings",
                    color = Color.White,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(6.dp))
                Spacer(modifier = Modifier.height(6.dp))

                if (userState.value != null && userState.value!!.email != "" && userState.value!!.username == "Anonymous") {
                    Spacer(modifier = Modifier.height(4.dp))

                    InputRowString(
                        "Username",
                        "i.e. username123",
                        username,
                        {
                            username = it
                        }
                    )

                    Button(onClick = {
                        authViewModel.setUsername(username)
                    }) {
                        Column {
                            Text("Set Username")

                            Spacer(Modifier.height(2.dp))

                            Text(
                                "(Make sure it is the one you want, " +
                                        "you will not be able to change it!)",
                                fontSize = 10.sp
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                Button(onClick = {
                    if (userState.value == null || userState.value!!.email == "") {
                        nav.navigate(Routes.Login)
                    } else {
                        authViewModel.signOut()

                        // Sends to main if it was successful with the signOutResult LaunchedEffect
                    }
                }) {
                    Text(
                        if (userState.value == null || userState.value!!.email == "") "Login" else "Sign Out",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                }
            }
        }

        // Box to have the snackbar
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(80.dp)
                .align(Alignment.BottomCenter)
        ) {
            SnackbarHost(
                hostState = snackbarHostState,
                modifier = Modifier
                    .align(Alignment.Center)
                    .padding(horizontal = 16.dp),
                snackbar = { data ->
                    Snackbar(
                        dismissAction = {
                            IconButton(onClick = { data.dismiss() }) {
                                Icon(
                                    imageVector = Icons.Default.Close,
                                    contentDescription = "Dismiss"
                                )
                            }

                        },
                        actionOnNewLine = false
                    ) {
                        Text(data.visuals.message)
                    }
                }
            )
        }
    }
}