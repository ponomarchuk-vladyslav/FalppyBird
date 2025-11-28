package com.example.emptyactivity.screens

import android.R.attr.fontWeight
import android.media.MediaPlayer
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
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
import androidx.compose.ui.graphics.Canvas
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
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
fun SettingsScreen(authViewModel: AuthViewModel = viewModel(factory = AuthViewModelFactory()), soundViewModel: SoundViewModel = viewModel(factory = SoundViewModelFactory())){
    val nav = LocalNavController.current
    val spriteSheet = ImageBitmap.imageResource(R.drawable.flappybird)

    val userState = authViewModel.currentUser().collectAsState()

    var username by rememberSaveable { mutableStateOf("") }

    val signOutResult by authViewModel.signOutResult.collectAsState(ResultAuth.Inactive)
    val snackbarHostState = remember { SnackbarHostState() }

    val context = LocalContext.current
    val test = remember { MediaPlayer.create(context, R.raw.background_music) }

    DisposableEffect(test) {
        test.isLooping = true
        test.start()

        onDispose {
            test.stop()
            test.release()
        }
    }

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

    Box(modifier = Modifier.fillMaxSize()){
        Canvas(Modifier.fillMaxSize()){
            val background = SpriteFactory.BG_NIGHT
            val backgroundRatio = background.size.width.toFloat() / background.size.height
            val backgroundHeight = size.height
            val backgroundWidth = backgroundHeight * backgroundRatio
            val horizontalOffset = ((size.width - backgroundWidth) / 2f).toInt()

            drawImage(image = spriteSheet, srcOffset = background.offset, srcSize = background.size, dstOffset = IntOffset(horizontalOffset, 0), dstSize = IntSize(backgroundWidth.toInt(), backgroundHeight.toInt()))
        }

        IconButton(onClick = {
            nav.popBackStack()
        }, modifier = Modifier.align(Alignment.TopStart).padding(8.dp)) {
            Icon(
                Icons.Default.ArrowBack,
                contentDescription = "Back"
            )
        }

        Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally){
            Text(
                "Settings",
                color = Color.White,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(6.dp))
            Row {
                Text("Sound:")
                Slider(
                    value = soundViewModel.SoundsVolume,
                    onValueChange = {
                        soundViewModel.MusicVolumesoundViewModel.MusicVolume
                        //test.setVolume(soundVolume, soundVolume)
                    },
                    steps = 9,
                    modifier = Modifier.weight(0.5f)
                )
                Text("${(soundViewModel.SoundsVolume * 100).roundToInt()}%")
            }
            Row {
                Text("Music")
                Slider(
                    value = soundViewModel.MusicVolume,
                    onValueChange = {
                        musicVolume = it
                        test.setVolume(soundViewModel.MusicVolume, soundViewModel.MusicVolume)
                    },
                    steps = 9,
                    modifier = Modifier.weight(0.5f)
                )
                Text("${(soundViewModel.MusicVolume * 100).roundToInt()}%")
            }
            Spacer(modifier = Modifier.height(6.dp))
            Button(onClick = {
                // About Us Screen
                nav.navigate(Routes.AboutUs)
            } /* You can also set your color or paddings etc */) {
                Text(
                    "About Us",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            Button(onClick = {
                nav.navigate(Routes.Gamble)
            } /* You can also set your color or paddings etc */) {
                Text(
                    "Gamble",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }

            if (userState.value != null && userState.value!!.username == "") {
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
                if (userState.value == null) {
                    nav.navigate(Routes.Login)
                }
                else {
                    authViewModel.signOut()

                    // Sends to main if it was successful with the signOutResult LaunchedEffect
                }
            }) {
                Text(
                    if (userState.value == null) "Login" else "Sign Out",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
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