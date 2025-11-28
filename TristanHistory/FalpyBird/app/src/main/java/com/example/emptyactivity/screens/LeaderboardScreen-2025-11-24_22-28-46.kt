package com.example.emptyactivity.screens

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Intent
import android.view.RoundedCorner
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.toMutableStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.app.ComponentActivity
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.emptyactivity.LocalNavController
import com.example.emptyactivity.R
import com.example.emptyactivity.factories.AuthViewModelFactory
import com.example.emptyactivity.helpers.Sprites
import com.example.emptyactivity.sprites.SpriteFactory.renderBackgroundHorizontalFill
import com.example.emptyactivity.viewModels.AuthViewModel
import com.example.emptyactivity.data.User
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import kotlin.apply
import kotlin.jvm.java

data class LeaderboardEntry(val rank: Int, val playerName: String, val score: Int)

@SuppressLint("RestrictedApi")
@Composable
fun LeaderboardScreen(placement: String? = null, authViewModel: AuthViewModel = viewModel(factory = AuthViewModelFactory())){
    val nav = LocalNavController.current
    val spriteSheet = ImageBitmap.imageResource(R.drawable.flappybird)

    val localContext = LocalContext.current

    val activity = localContext as ComponentActivity

    var leaderboardData = remember {
        mutableStateListOf(
            LeaderboardEntry(1, "Ian", 10),
            LeaderboardEntry(2, "Vik", 9),
            LeaderboardEntry(3, "Talib", 8),
            LeaderboardEntry(4, "Taylor", 7),
            LeaderboardEntry(5, "SemiPro", 6),
            LeaderboardEntry(6, "SoCool", 5),
            LeaderboardEntry(7, "Aref", 4),
            LeaderboardEntry(8, "Mia", 3),
            LeaderboardEntry(9, "Jhin", 2),
            LeaderboardEntry(10, "NoobGamer", 1),
        )
    }

    val usersRef = FirebaseDatabase
        .getInstance()
        .getReference("users")

    usersRef.addListenerForSingleValueEvent(object: ValueEventListener {
        override fun onDataChange(snapshot: DataSnapshot) {
            // For each user
            snapshot.children.forEach { databaseUser ->
                // Get the user data into a User object
                val user = databaseUser.getValue(User::class.java)

                // Variable used to shift the placements if needed
                var previous: LeaderboardEntry? = null

                // Go through the leaderboard entries
                for (i in 0..9) {
                    var leaderboardUser = leaderboardData[i]

                    if (previous != null) {
                        // Helper variable to store user data before swapping entries
                        val helper = leaderboardUser.copy()

                        // Swap the current position with the previous position on the leaderboard
                        leaderboardUser = LeaderboardEntry(helper.rank, previous.playerName, previous.score)

                        previous = LeaderboardEntry(previous.rank, helper.playerName, helper.score)

                        // Continue through the loop
                        continue
                    }

                    // If the database user's score is higher than the leaderboard user's score
                    if (user!!.highScore > leaderboardUser.score) {
                        // Set the leaderboard user as the previous user
                        previous = leaderboardUser.copy()

                        LeaderboardEntry(leaderboardUser.rank, user.username, user.highScore)
                        leaderboardUser.playerName = user.username
                        leaderboardUser.score = user.highScore
                    }
                }
                leaderboardData.forEach { leaderboardUser ->

                    // If the database user's score is higher than the leaderboard user's score
                    if (user!!.highScore > leaderboardUser.score) {
                        // Set the leaderboard user as the previous user
                        previous = leaderboardUser.copy()

                        leaderboardUser.playerName = user.username
                        leaderboardUser.score = user.highScore
                    }
                }
            }

            // At the end, put a copy of the last entry into the last entry so that it
            // triggers recomposition for all the list elements
            val savedData: List<LeaderboardEntry> = leaderboardData.toList()

            leaderboardData.clear()
            leaderboardData.addAll(savedData)
        }

        override fun onCancelled(error: DatabaseError) {
            TODO("Not yet implemented")
        }

    })



    Box(modifier = Modifier.fillMaxSize()){
        Canvas(Modifier.fillMaxSize()){
            renderBackgroundHorizontalFill(spriteSheet = spriteSheet, sprite = Sprites.BG_NIGHT)
        }


    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        IconButton(onClick = {
            if (placement == null) {
                val resultIntent = activity.intent

                resultIntent.putExtra("leaderboardResult", "---")

                localContext.setResult(Activity.RESULT_OK, resultIntent)

                localContext.finish()
            }
            else {
                nav.popBackStack()
            }
        }) {
            Icon(imageVector = Icons.Filled.ArrowBack,
                contentDescription = "Back",
                tint = Color.White,
                modifier = Modifier.size(32.dp))
        }

        Text(text = "Leaderboard", fontSize = 46.sp, fontWeight = FontWeight.Bold, color = Color.White, textAlign = TextAlign.Center)
        Spacer(modifier = Modifier.height(16.dp))

        if (placement != null) {
            Button(
                onClick = {
                    val resultIntent = Intent().apply {
                        putExtra("leaderboardResult", leaderboardData[placement.toInt() - 1].score.toString())
                    }

                    activity.setResult(Activity.RESULT_OK, resultIntent)

                    activity.finish()
                }
            ) {
                Text("Get Placement #${placement} highscore")
            }
        }
        
        Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp), shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = Color(0xFFFFD700)),
                elevation = CardDefaults.cardElevation(defaultElevation = 12.dp)
            ) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "🏆${leaderboardData.firstOrNull()?.rank ?: "-"}: ${leaderboardData.firstOrNull()?.playerName ?: "---"} | ${leaderboardData.firstOrNull()?.score ?: "---"}",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
            }
        }
            Spacer(modifier = Modifier.padding(8.dp))

            Card(
                modifier = Modifier.fillMaxWidth().weight(1f),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.95f)),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                LazyColumn(
                    modifier = Modifier.fillMaxSize().padding(8.dp),
                    verticalArrangement = Arrangement.spacedBy(space = 8.dp)
                ) {
                    items(leaderboardData) { entry ->
                        LeaderboardItem(entry = entry)
                    }
                }
            }
        }
    }
}

@Composable
fun LeaderboardItem(entry: LeaderboardEntry){
    val backgroundColor = when (entry.rank) {
        1 -> Color(0xFFFFD700)
        2 -> Color(0xFFC0C0C0)
        3 -> Color(0xFFCD7F32)
        else -> Color(0xFFF5F5F5)
    }
  Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp), colors = CardDefaults.cardColors(containerColor = backgroundColor), elevation = CardDefaults.cardElevation(defaultElevation = if (entry.rank <= 3) 4.dp else 2.dp)){
            Text(text = "${entry.rank} | ${entry.playerName} | ${entry.score}", fontSize = 20.sp, fontWeight = FontWeight.Medium, color = Color.Black, modifier = Modifier.fillMaxWidth().padding(16.dp),
                textAlign = TextAlign.Center)
    }
}

// Helper function to switch 2 entries' name and score
// Returns the first entry with the second entry's data
private fun switchEntries(entry1: LeaderboardEntry, entry2: LeaderboardEntry): LeaderboardEntry {
    val helper = entry2.copy()

    entry2.playerName = entry1.playerName
    entry2.score = entry1.score

    entry1.playerName = helper.playerName
    entry1.score = helper.score

    return entry1
}