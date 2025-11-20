package com.example.emptyactivity.screens

@Composable
fun AboutUsScreen() {
    val nav = LocalNavController.current
    val spriteSheet = ImageBitmap.imageResource(R.drawable.flappybird)

    Box(modifier = Modifier
        .fillMaxSize()
    ){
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

        Column(modifier = Modifier.align(Alignment.Center)) {
            Text(
                "About us",
                color = Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                "We are 3 programmers, currently studying at JAC.\n" +
                        "This is our AppDev2 project.",
                color = Color.White,
                fontSize = 16.sp
            )
            Text(
                "Made by Greg, Tristan and Vlad.",
                color = Color.White,
                fontSize = 16.sp
            )
        }
    }
}