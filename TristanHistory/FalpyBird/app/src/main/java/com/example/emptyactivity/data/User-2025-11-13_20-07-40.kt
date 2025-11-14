package com.example.emptyactivity.data

data class User(
    var email: String, 
    var username: String? = null, 
    var highScore: Int? = null, 
    var coins: Int? = null
)