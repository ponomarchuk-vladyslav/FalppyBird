package com.example.emptyactivity.data

data class User(
    var email: String? = "Anonymous",
    var username: String? = null,
    var highScore: Int = 0,
    var coins: Int = 0,
    var currentSkin: Int = 0,
    var unlockedSkins: List<Int> = listOf<Int>(0)
)