package com.example.emptyactivity.screens

import androidx.compose.runtime.Composable
import androidx.navigation.NavController

data class LeaderboardEntry(val rank: Int, val playerName: String, val score: Int)

@Composable
fun LeaderboardScreen(){
    val nav = NavController.c
}