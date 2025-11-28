package com.example.emptyactivity.data

data class User(
    var email: String = "",
    var username: String = "Anonymous",
    var highScore: Int = 0,
    var coins: Int = 0,
    var currentSkin: Int = 0,
    var unlockedSkins: List<Int> = listOf(0),
    var soundVolume: Float = 1f,
    var musicVolume: Float = 1f
)