package com.example.emptyactivity.viewModels

import androidx.lifecycle.ViewModel
import com.example.emptyactivity.interfaces.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow

class CoinsViewModel(private  val authRepository: AuthRepository) : ViewModel() {
    // Actual coin balance from database/user state
    private coins: StateFlow<Int>
}