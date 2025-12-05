package com.example.emptyactivity.items

import android.widget.ViewAnimator
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.emptyactivity.factories.CoinsViewModelFactory
import com.example.emptyactivity.viewModels.CoinsViewModel

@Composable
fun Coins(amount: Int, animate: Boolean = false, animationDuration: Int = 800){
    val displayAmount by if (animate){
        animateIntAsState(targetValue = amount, animationSpec = tween(durationMillis = animationDuration), label = "coinAnimation")
    } else {
        remember(amount) { mutableIntStateOf(amount) }
    }

    CoinDisplay(displayAmount)
}

@Composable
fun CoinsWithViewModel(coinsViewModel: CoinsViewModel = viewModel(factory = CoinsViewModelFactory()), animate: Boolean = true, animationDuration: Int = 800){
    val targetCoins by coinsViewModel.targetCoins.collectAsState()
    val displayAmount by animateIntAsState(targetValue = targetCoins, animationSpec = tween(durationMillis = animationDuration), label = "coinAnimation", finishedListener = {
        coinsViewModel.onAnimationComplete()
    })

    if (animate){
        CoinDisplay(displayAmount)
    } else {
        CoinDisplay(targetCoins)
    }
}

/**
 * Reusable composable that shows the coin amount with a small pill-style background.
 *
 * @param amount The number of coins to display.
 */
@Composable
fun CoinDisplay(amount: Int){
    Text(text =  "$amount 🪙", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.White, modifier = Modifier
        .background(Color.Black.copy(alpha = 0.4f), RoundedCornerShape(12.dp)).padding(horizontal = 10.dp, vertical = 4.dp))
}

@Composable
fun CoinsLargeWithViewModel(coinsViewModel: CoinsViewModel = viewModel(factory = CoinsViewModelFactory()), animate: Boolean = true, animationDuration: Int = 800){
    val targetCoins by coinsViewModel.targetCoins.collectAsState()

    val displayAmount by animateIntAsState(targetValue = targetCoins, animationSpec = tween(durationMillis = animationDuration), label = "coinAnimation", finishedListener = {
        coinsViewModel.onAnimationComplete()
    })

    Text(
        text = "${if(animate) displayAmount else targetCoins} 🪙",
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold,
        color = Color.White,
        modifier = Modifier.background(Color.Black.copy(alpha = 0.5f), RoundedCornerShape(16.dp)).padding(horizontal = 16.dp, vertical = 8.dp)
    )
}