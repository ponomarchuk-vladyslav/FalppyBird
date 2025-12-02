package com.example.emptyactivity.screens

import android.R.attr.duration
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
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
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
import androidx.compose.ui.graphics.Brush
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

    var width = 1f
    when (configuration.orientation) {
        Configuration.ORIENTATION_LANDSCAPE -> {
            width = 0.5f
        }
    }

    val bgGradiant = Brush.verticalGradient(listOf(Color(0xFF1E3A8A), Color(0xFF2563EB), Color(0xFF3B82F6)))

    Box(modifier = Modifier.fillMaxSize().background(bgGradiant)){
        Column(modifier = Modifier.padding(15.dp), horizontalAlignment = Alignment.CenterHorizontally) {

            Row(Modifier.fillMaxWidth().padding(vertical = 16.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = { nav.popBackStack() }) { Icon(Icons.Default.ArrowBack, "Back", tint = Color.White,
                    modifier = Modifier.size(28.dp)) }

                Text(text = "REGISTER", fontSize = 28.sp, fontWeight = FontWeight.Black, color = Color.White, letterSpacing = 2.sp)
                Spacer(Modifier.size(48.dp))
            }

            Card(
                Modifier.weight(0.5f).padding(vertical = 20.dp).fillMaxWidth(width),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(Color(0xFF1E293B).copy(0.9f))) {
                LazyColumn(Modifier.padding(10.dp)) {
                    item {
                        InputRowString(
                            "Email",
                            "i.e. joe@bob.com",
                            email,
                            {
                                email = it
                            })
                    }
                    item {
                        InputRowString(
                            "Password",
                            "Password",
                            password,
                            {
                                password = it
                            },
                            isPassword = true)
                    }
                    item {
                        InputRowString(
                            "Confirm",
                            "Confirm Password",
                            repeatPassword,
                            {
                                repeatPassword = it
                            },
                            isPassword = true)
                    }
                }
            }

            Row (horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(onClick = {
                    // Check login and send user to main screen
                    authViewModel.signIn(email, password)

                    // Gets sent to the main screen from the alunched effect of signInResult
                },
                    colors = ButtonDefaults.buttonColors(Color(0xFF1E293B).copy(0.9f))) {
                    Text("Login")
                }
                Button(onClick = {
                    // Send user to register screen
                    nav.navigate(Routes.Register)
                },
                    colors = ButtonDefaults.buttonColors(Color(0xFF1E293B).copy(0.9f))) {
                    Text("Register")
                }
            }
            Button(onClick = {
                // If the user continues without an account, set the user flow to a new
                // user, but do not save any data to the database
                authViewModel.setUserAnonymous()

                nav.navigate(Routes.Main)
            },
                colors = ButtonDefaults.buttonColors(Color(0xFF1E293B).copy(0.9f))) {
                Text("Continue without account")
            }

            if (width == 1f) {
                Spacer(
                    modifier = Modifier.fillMaxWidth().weight(0.9f)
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