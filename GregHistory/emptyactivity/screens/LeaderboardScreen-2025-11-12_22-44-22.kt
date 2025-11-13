package com.example.emptyactivity.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.res.imageResource
import androidx.navigation.NavController
import com.example.emptyactivity.LocalNavController
import com.example.emptyactivity.R

data class LeaderboardEntry(val rank: Int, val playerName: String, val score: Int)

@Composable
fun LeaderboardScreen(){
    val nav = LocalNavController.current
    val spriteSheet = ImageBitmap.imageResource(R.drawable.flappybird)

    val leaderboardDate = remember {
        listOf(
            LeaderboardEntry(1, "Ian", 192),
            LeaderboardEntry(2, "Ian", 192),
            LeaderboardEntry(3, "Ian", 192),
            LeaderboardEntry(4, "Ian", 192),
            LeaderboardEntry(5, "Ian", 192),
            LeaderboardEntry(6, "Ian", 192),
            LeaderboardEntry(7, "Ian", 192),
            LeaderboardEntry(8, "Ian", 192),
            LeaderboardEntry(1, "Ian", 192),
            LeaderboardEntry(1, "Ian", 192),
            
        )
    }
}