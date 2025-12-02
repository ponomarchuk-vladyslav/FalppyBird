package com.example.emptyactivity.screens

import android.R.attr.duration
import android.R.attr.password
import android.R.attr.phoneNumber
import android.R.id.message
import android.annotation.SuppressLint
import android.app.Activity
import android.content.Intent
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.app.ComponentActivity
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.emptyactivity.LocalNavController
import com.example.emptyactivity.R
import com.example.emptyactivity.Routes
import com.example.emptyactivity.data.User
import com.example.emptyactivity.factories.AuthViewModelFactory
import com.example.emptyactivity.helpers.InputRowString
import com.example.emptyactivity.sealedClasses.ResultAuth
import com.example.emptyactivity.sprites.SpriteFactory
import com.example.emptyactivity.sprites.SpriteFactory.renderBackgroundHorizontalFill
import com.example.emptyactivity.viewModels.AuthViewModel

@SuppressLint("RestrictedApi")
@ExperimentalMaterial3Api
@Composable
fun LoginScreen(authViewModel: AuthViewModel = viewModel(factory = AuthViewModelFactory()), prefilledUsername: String? = null, prefilledPassword: String? = null) {
    //val nav = LocalNavController.current
    val spriteSheet = ImageBitmap.imageResource(R.drawable.flappybird)
    val nav = LocalNavController.current
    val localContext = LocalContext.current
    val activity = localContext as? ComponentActivity

    var email by rememberSaveable {mutableStateOf(prefilledUsername ?: "")}
    var password by rememberSaveable {mutableStateOf(prefilledPassword ?: "")}
    
    val configuration = LocalConfiguration.current

    val userState = authViewModel.currentUser().collectAsState()

    val signInResult by authViewModel.signInResult.collectAsState(ResultAuth.Inactive)
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(prefilledUsername, prefilledPassword) {
        if(prefilledUsername?.isNotBlank() == true && prefilledPassword?.isNotBlank() == true){
            authViewModel.signIn(prefilledUsername, prefilledPassword)
        }
    }
    LaunchedEffect(signInResult) {
        signInResult?.let {
            if (it is ResultAuth.Inactive) {
                return@LaunchedEffect
            }

            if (it is ResultAuth.InProgress) {
                snackbarHostState.showSnackbar("Sign-in In Progress")

                return@LaunchedEffect
            }

            if (it is ResultAuth.Success && it.data) {
                snackbarHostState.showSnackbar(
                    "Sign-in Successful",
                    duration = SnackbarDuration.Short
                )

                if(prefilledUsername?.isNotBlank() == true && activity != null){
                    val resultIntent = Intent().apply {
                        putExtra("loginResult", "Login Successful for $prefilledUsername!")
                    }
                    activity.setResult(Activity.RESULT_OK, resultIntent)
                    // activity.finish()
                } else {
                    nav.navigate(Routes.Main)
                }
            } else if (it is ResultAuth.Failure || it is ResultAuth.Success) {
                val errorMessage = "Sign-in Unsuccessful. " +
                        "Incorrect password or account does not exist."
                snackbarHostState.showSnackbar(
                    // If the result what successful, but there is no data,
                    // there is no way to know what the error was,
                    // so for now it will be a string with all the potential errors
                    // that the user had while signing up
                    errorMessage
                )

                if (prefilledUsername?.isNotBlank() == true && activity != null) {
                    val resultIntent = Intent().apply {
                        putExtra("loginResult", "Login Failed: $errorMessage")
                    }

                    activity.setResult(Activity.RESULT_OK, resultIntent)
                    activity.finish()
                }
            }
        }
    }

    var fieldsMod = Modifier.fillMaxWidth()
    var width = 1f
    when (configuration.orientation) {
        Configuration.ORIENTATION_LANDSCAPE -> {
            fieldsMod = Modifier.fillMaxWidth(0.5f)
            width = 0.5f
        }
    }
    Box(modifier = Modifier
        .fillMaxSize()
    ){
        Canvas(Modifier.fillMaxSize()){
            renderBackgroundHorizontalFill(spriteSheet = spriteSheet, sprite = SpriteFactory.BG_NIGHT)
        }

        Column(modifier = Modifier.fillMaxWidth().padding(15.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                "Login",
                color = Color.White,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold
            )
            Column(fieldsMod.padding(top = 20.dp, bottom = 20.dp)) {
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
            }
            Row (horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(onClick = {
                    // Check login and send user to main screen
                    authViewModel.signIn(email, password)

                    // Gets sent to the main screen from the alunched effect of signInResult
                }) {
                    Text("Login")
                }
                Button(onClick = {
                    // Send user to register screen
                    nav.navigate(Routes.Register)
                }) {
                    Text("Register")
                }
            }
            Button(onClick = {
                // If the user continues without an account, set the user flow to a new
                // user, but do not save any data to the database
                authViewModel.setUserAnonymous()

                nav.navigate(Routes.Main)
            }) {
                Text("Continue without account")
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

    val bgGradiant = Brush.verticalGradient(listOf(Color(0xFF1E3A8A), Color(0xFF2563EB), Color(0xFF3B82F6)))

    Box(modifier = Modifier.fillMaxSize().background(bgGradiant)){
        Column(modifier = Modifier.padding(15.dp), horizontalAlignment = Alignment.CenterHorizontally) {

            Row(Modifier.fillMaxWidth().padding(vertical = 16.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = { nav.popBackStack() }) { Icon(Icons.Default.ArrowBack, "Back", tint = Color.White,
                    modifier = Modifier.size(28.dp)) }

                Text(text = "LOGIN", fontSize = 28.sp, fontWeight = FontWeight.Black, color = Color.White, letterSpacing = 2.sp)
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
}