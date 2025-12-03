//package com.example.emptyactivity.helpers.buttons
//
//import android.R
//import android.graphics.drawable.Icon
//import androidx.compose.foundation.clickable
//import androidx.compose.foundation.layout.Arrangement
//import androidx.compose.foundation.layout.Box
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.Row
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.height
//import androidx.compose.foundation.layout.size
//import androidx.compose.foundation.shape.RoundedCornerShape
//import androidx.compose.material3.Card
//import androidx.compose.material3.CardDefaults
//import androidx.compose.material3.Text
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.LaunchedEffect
//import androidx.compose.runtime.getValue
//import androidx.compose.runtime.mutableStateOf
//import androidx.compose.runtime.remember
//import androidx.compose.runtime.setValue
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.draw.scale
//import androidx.compose.ui.draw.shadow
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import kotlinx.coroutines.delay
//import java.security.CryptoPrimitive
//
//@Composable
//fun GameOverButtons(onMenuClick: () -> Unit, onRetryClick: () -> Unit, modifier: Modifier = Modifier){
//    Row(modifier = modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
//        GameButton(
//            icon = "🏠",
//            label = "Go to menu",
//            onClick = onMenuClick
//        )
//
//        GameButton(
//            icon = "🔄",
//            label = "New Game",
//            isPrimary = true,
//            onClick = onRetryClick
//        )
//    }
//}
//
//
//@Composable
//private fun GameButton(icon: String, label: String, isPrimary: Boolean = false, onClick: () -> Unit){
//    var isPressed by remember { mutableStateOf(false) }
//
//    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.clickable{
//        isPressed = true
//        onClick()
//    }){
//        Card(modifier = Modifier.size(80.dp).scale(if (isPressed) 0.95f else 1f).shadow(elevation = if (isPrimary) 8.dp else 4.dp, shape = RoundedCornerShape(20.dp)),
//            shape =  RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = if (isPrimary) Color(0xFF4CAF50) else Color.White)){
//            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center){
//                Text(text = icon, fontSize = 36.sp)
//            }
//
//            Spacer(modifier = Modifier.height(8.dp))
//
//            Text(text = label, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = Color.White)
//        }
//
//        LaunchedEffect(isPressed) {
//            if (isPressed){
//                delay(100)
//                isPressed = false
//            }
//        }
//    }
//}