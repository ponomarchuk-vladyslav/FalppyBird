package com.example.emptyactivity.screens

import android.graphics.Paint
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import com.example.emptyactivity.R
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.emptyactivity.LocalNavController
import com.example.emptyactivity.sprites.SpriteFactory
import com.example.emptyactivity.Routes

data class TeamMember(val name: String, val role: String, val emoji: String)
data class Achievement(val title: String, val description: String, val icon: String)

@Composable
fun AboutUsScreen() {
    val nav = LocalNavController.current
//    val spriteSheet = ImageBitmap.imageResource(R.drawable.flappybird)
    val bgGradiant = Brush.verticalGradient(listOf(Color(0xFF1E3A8A), Color(0xFF2563EB), Color(0xFF3B82F6), ))
    val teamMembers = listOf(TeamMember("Greg",  "Programmer/????",  "👨‍💻"), TeamMember("Tristan", "Programmer/tristoon", "👩‍🎨"),
        TeamMember("Vlad", "Programmer/Russian", "🎮"))
    val achievements = listOf(Achievement("Game of the Year", "2025 Bird Is The Word Award", "🏆"),
        Achievement("5 Trillion+ Downloads", "Worldwide Players", "⭐"),
        Achievement("Best Mobile Game", "Trust me Bro", "💎"),
        Achievement("15000+ Countries", "Global Reach", "🌍"))

    Box(Modifier.fillMaxSize().background(bgGradiant)){
        LazyColumn(Modifier.fillMaxSize().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            item {
                Row(Modifier.fillMaxWidth().padding(vertical = 16.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = { nav.popBackStack() }) { Icon(Icons.Default.ArrowBack, "Back", tint = Color.White,
                        modifier = Modifier.size(28.dp)) }

                    Text(text = "ABOUT US", fontSize = 28.sp, fontWeight = FontWeight.Black, color = Color.White, letterSpacing = 2.sp)
                    Spacer(Modifier.size(48.dp))
                }
            }

            item {
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(vertical = 32.dp)) { 
                    Text("🎮", fontSize = 60.sp)
                    Spacer(Modifier.height(16.dp))
                    Text("BirdIsTheWord Studios Inc.", fontSize = 24.sp, fontWeight = FontWeight.Black, color = Color.White, letterSpacing = 2.sp)
                    Text("Creating and Flapping Since 2025", fontSize = 14.sp, color = Color.White.copy(0.8f), fontStyle = FontStyle.Italic, modifier = Modifier.padding(top = 8.dp))
                }
            }

            item {
                InfoCard(title = "OUR STORY", text = "We are a team of young passionate software developers, however not as much as we are passionate of video games! So... e set out to create our very own video game!")
            }

            item {
                SectionTitle("MEET THE TEAM")
                teamMembers.chunked(2).forEach { row ->
                    Row(Modifier.fillMaxWidth().padding(bottom = 12.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)){
                        row.forEach { member ->
                            Card(Modifier.weight(1f), shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(Color(0xFF1E293B).copy(0.9f))){
                                Column(Modifier.fillMaxWidth().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally){
                                    Box(Modifier.size(60.dp).clip(CircleShape).background(Color(0xFF475569)), contentAlignment = Alignment.Center){
                                        Text(member.emoji, fontSize = 28.sp)
                                    }
                                    Spacer(Modifier.height(8.dp))
                                    Text(member.name, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.White, maxLines = 1)
                                    Text(member.role, fontSize = 11.sp, color = Color(0xFF60A5FA), maxLines = 1)
                                }
                            }
                        }
                    }
                }
            }
            
            item {
                
            }
        }
    }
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

@Composable
fun SectionTitle(text: String){
    Text(text, fontSize = 20.sp, fontWeight = FontWeight.Bold,  letterSpacing = 1.5.sp, modifier = Modifier.padding(bottom = 16.dp, top = 8.dp))
}

@Composable
fun InfoCard(title: String, text: String){
    Card(Modifier.fillMaxWidth().padding(bottom = 24.dp), shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(Color(0xFF1E293B).copy(0.95f))){
        Column(Modifier.padding(24.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(bottom = 12.dp)){
                Icon(Icons.Default.Star, "Story", tint = Color(0xFFFBBF24), modifier = Modifier.size(24.dp))
                Spacer(Modifier.width(8.dp))
                Text(title, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White, letterSpacing = 1.5.sp)
            }
            Text(text, fontSize = 14.sp, color = Color.White.copy(0.9f), lineHeight = 22.sp, textAlign = TextAlign.Justify)
        }
    }
}