package com.example.emptyactivity.items

import android.R.attr.value
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Coins(amount: Int, label: String? = null, showPlusSign: Boolean = false, animate: Boolean = false, fontSize: TextUnit = 24.sp, modifier: Modifier = Modifier){
    val displayAmount by if (animate){
        animateIntAsState(targetValue = amount, animationSpec = tween(durationMillis = 800), label = "coins_aniamtion")
    } else {
        remember { mutableStateOf(amount) }
    }

    Row(modifier = modifier, verticalAlignment = Alignment.CenterVertically){
        Text(text = "🪙", fontSize = fontSize * 1.3f, modifier = Modifier.padding(end = 8.dp))
    }

    Text(text =  "$displayAmount 🪙", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.White, modifier = Modifier
        .background(Color.Black.copy(alpha = 0.2f), RoundedCornerShape(12.dp)).padding(horizontal = 10.dp, vertical = 4.dp))
}

@Composable
fun CompactCoinsDisplay(amount: Int, modifier: Modifier = Modifier){
    Row(modifier = modifier.background(Color(0xFFFFD700).copy(alpha = 0.1f), RoundedCornerShape(12.dp))
        .border(width = 1.dp, color = Color(0xFFFFD700).copy(alpha = 0.3f), RoundedCornerShape(12.dp)).padding(horizontal = 12.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically){
        Text(text = "🪙", fontSize = 16.sp)
        Spacer(modifier = Modifier.width(4.dp))
        Text(text = amount.toString(), fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color(0xFFFB0000))
    }
}