package com.example.emptyactivity.screens

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.example.emptyactivity.LocalNavController

data class LeaderboardEntry(val rank: Int, val playerName: String, val score: Int)

@Composable
fun LeaderboardScreen(){
    val nav = LocalNavController.current
    val
}