package com.example.emptyactivity.gameplay.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.emptyactivity.data.User
import com.example.emptyactivity.interfaces.AuthRepository
import com.example.emptyactivity.viewModels.AuthViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class GameScoreViewModel(private  val authRepository: AuthRepository): ViewModel() {
    var currentScore: Int = 0
        private  set

    var highScore: Int = 0
        private set

    // Track if user is logged in
    private val _isLoggedIn = MutableStateFlow(false)
    val isLoggedIn: StateFlow<Boolean> = _isLoggedIn

    init{
        // Observe current user and update coins
        viewModelScope.launch {
            authRepository.currentUser().collectLatest { user ->
                if (user != null && user.email.isNotEmpty()){
                    // User is logged in and update their stuff according to database
                    _isLoggedIn.value = true
                    _coins.value = user.coins
                    _targetCoins.value = user.coins
                } else{
                    // user is not logged in, progress not saved
                    _isLoggedIn.value = false
                    _coins.value = 0
                    _targetCoins.value = 0
                }
            }
        }
    }

    fun setCurrentScore(score: Int){
        currentScore = score

        if (score > highScore){
            highScore = score
        }
    }

    fun resetScore() {
        currentScore = 0
    }

    fun updateHighScore(newHighScore: Int) {
        highScore = newHighScore
    }
}