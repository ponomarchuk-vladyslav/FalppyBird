package com.example.emptyactivity.screens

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
                                "${it.exception}"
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
}