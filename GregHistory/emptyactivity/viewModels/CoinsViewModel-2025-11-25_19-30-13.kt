package com.example.emptyactivity.viewModels

import androidx.lifecycle.ViewModel
import com.example.emptyactivity.interfaces.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow

class CoinsViewModel(private  val authRepository: AuthRepository) : ViewModel() {
    // 
    private val _coins = MutableStateFlow(0)
    val coins
}