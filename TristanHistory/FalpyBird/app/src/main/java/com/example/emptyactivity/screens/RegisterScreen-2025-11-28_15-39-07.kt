package com.example.emptyactivity.screens

import android.R.attr.duration
import android.content.res.Configuration
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.emptyactivity.LocalNavController
import com.example.emptyactivity.R
import com.example.emptyactivity.Routes
import com.example.emptyactivity.factories.AuthViewModelFactory
import com.example.emptyactivity.helpers.InputRowString
import com.example.emptyactivity.sealedClasses.ResultAuth
import com.example.emptyactivity.sprites.SpriteFactory
import com.example.emptyactivity.sprites.SpriteFactory.renderBackgroundHorizontalFill
import com.example.emptyactivity.viewModels.AuthViewModel

@ExperimentalMaterial3Api
@Composable
fun RegisterScreen(
    authViewModel: AuthViewModel = viewModel(factory= AuthViewModelFactory())
) {
    val userState = authViewModel.currentUser().collectAsState()

    val signUpResult by authViewModel.signUpResult.collectAsState(ResultAuth.Inactive)
    val snackbarHostState = remember { SnackbarHostState() }

    val nav = LocalNavController.current

    val spriteSheet = ImageBitmap.imageResource(R.drawable.flappybird)

    val configuration = LocalConfiguration.current

    var email by remember {mutableStateOf("")}
    var password by remember {mutableStateOf("")}
    var repeatPassword by remember {mutableStateOf("")}

    LaunchedEffect(signUpResult) {
        signUpResult?.let {
            if (it is ResultAuth.Inactive) {
                return@LaunchedEffect
            }

            if (it is ResultAuth.InProgress) {
                snackbarHostState.showSnackbar(
                    "Sign-up In Progress",
                    duration = SnackbarDuration.Long
                )
                return@LaunchedEffect
            }

            if (it is ResultAuth.Success && it.data) {
                snackbarHostState.showSnackbar(
                    "Sign-up Successful",
                    duration = SnackbarDuration.Short
                )

                nav.navigate(Routes.Main)
            } else if (it is ResultAuth.Failure || it is ResultAuth.Success) {
                snackbarHostState.showSnackbar(
                    "Sign-up Unsuccessful. " +
                        if (it is ResultAuth.Failure)
                            "${it.exception.message}"
                        else
                            // If the result what successful, but there is no data,
                            // there is no way to know what the error was,
                            // so for now it will be a big string with all the potential errors
                            // that the user had while signing up
                            "Make sure the email address is not badly formatted. " +
                                    "If it is not, the account already exists.",
                    duration = SnackbarDuration.Long
                )
            }
        }
    }

    Box(modifier = Modifier
        .fillMaxSize()
    ){
        Canvas(Modifier.fillMaxSize()){
            renderBackgroundHorizontalFill(spriteSheet = spriteSheet, sprite = SpriteFactory.BG_NIGHT)
        }

        IconButton(onClick = {
            nav.popBackStack()
        }, modifier = Modifier.align(Alignment.TopStart).padding(8.dp)) {
            Icon(
                Icons.Default.ArrowBack,
                contentDescription = "Back"
            )
        }

        Column(modifier = Modifier.padding(15.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                "Register new Account",
                color = Color.White,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold
            )
            when (configuration.orientation) {
                Configuration.ORIENTATION_PORTRAIT -> {
                    Column(Modifier.padding(top = 20.dp, bottom = 20.dp)) {
                        InputRowString(
                            "Email",
                            "i.e. joe@bob.com",
                            email,
                            {
                                email = it
                            })
                        InputRowString(
                            "Password",
                            "Password",
                            password,
                            {
                                password = it
                            },
                            shouldHideText = true
                        )
                        InputRowString(
                            "Confirm",
                            "Repeat Password",
                            repeatPassword,
                            {
                                repeatPassword = it
                            },
                            shouldHideText = true
                        )
                    }
                } else -> {
                    Row (Modifier.padding(top = 20.dp, bottom = 20.dp),
                        horizontalArrangement = Arrangement.Absolute.SpaceBetween) {
                        Column (Modifier.weight(0.5f)) {
                            InputRowString(
                                "Email",
                                "i.e. joe@bob.com",
                                email,
                                {
                                    email = it
                                })
                        }
                        Box(Modifier.width(50.dp))
                        Column (Modifier.weight(0.5f)) {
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
            }
            Button(onClick = {
                // Save login details and send user to the main screen
                authViewModel.signUp(email, password, repeatPassword)
            }) {
                Text("Register")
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