package com.example.emptyactivity.gameplay.viewmodels

import androidx.lifecycle.ViewModel
import com.example.emptyactivity.data.User
import com.example.emptyactivity.interfaces.AuthRepository
import com.example.emptyactivity.viewModels.AuthViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class GameScoreViewModel(private  val authRepository: AuthRepository): ViewModel() {
    var currentScore: Int = 0
        private  set

    var highScore: Int = 0
        private set

    // Track if user is logged in
    private val _isLoggedIn = MutableStateFlow(false)
    val isLoggedIn: StateFlow<Boolean> = _isLoggedIn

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