package com.example.emptyactivity.screens

@Composable
fun GambleScreen() {
    val nav = LocalNavController.current
    val spriteSheet = ImageBitmap.imageResource(R.drawable.flappybird)

    // The list of previous rolls
    val previousRollList = rememberMutableStateListOf<Int>()

    // State for the current rolled number
    val rolledNumber = rememberSaveable { mutableIntStateOf(0) }

    // State for the highest rolled number
    val highestNumber = rememberSaveable { mutableIntStateOf(0) }

    Box (modifier = Modifier.fillMaxSize()) {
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

        // Column to hold the whole screen. Probably turn into a row when rotating
        Column(Modifier.padding(start = 25.dp, end = 25.dp, top = 50.dp)) {
            // Column that holds the chances for each of the possible things to roll
            Column(
                Modifier
                    .background(color = Color.Transparent)
                    .fillMaxWidth()
                    .padding(5.dp)
            ) {
                Text("Rarity (Chance): Values")

                Column {
                    for (rarity in rarities) {
                        Text(rarity.key + ": " + rarity.value)
                    }
                }
            }

            // Card that holds what you got from your roll.
            // Maybe add animation when time permits in the project.
            Card(
                Modifier.fillMaxWidth(),
                colors = cardColors(
                    containerColor = Color.White.copy(alpha = 0.5f)
                )
            ) {
                Text(
                    text = "" + if (rolledNumber.intValue > 0) rolledNumber.intValue else "",
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally),
                    fontSize = 100.sp
                )
            }

            // Button to roll a new item
            Button(
                onClick = {
                    // Get a new value
                    rolledNumber.intValue = rollForNumber()

                    // If it is bigger than the last highest value, set it as the highest value
                    if (rolledNumber.intValue > highestNumber.intValue) {
                        highestNumber.intValue = rolledNumber.intValue
                    }

                    // Set it at the top of the Previous Roll list
                    previousRollList.add(0, rolledNumber.intValue)
                },
                Modifier.align(Alignment.CenterHorizontally)
            ) {
                Text("Roll New Number") // Rolls for numbers right now, but could be rolling for
                // sprites in the context of a game for final project
            }

            Column(
                Modifier
                    .background(color = Color.Transparent)
                    .fillMaxWidth()
                    .padding(5.dp)
            ) {
                Text("Highest Roll: " + if (highestNumber.intValue > 0) highestNumber.intValue else "")

                Text("Previous Rolls:")

                // LazyColumn that shows your previous rolls
                // Probably should change to LazyRow when rotating
                // Technically the "Display a list of information inputted by user" part of the assignment
                DisplayGivenList(previousRollList)
            }
        }
    }
}