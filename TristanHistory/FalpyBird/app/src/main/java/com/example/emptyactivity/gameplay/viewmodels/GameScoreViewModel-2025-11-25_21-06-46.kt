package com.example.emptyactivity.gameplay.viewmodels

import androidx.lifecycle.ViewModel
import com.example.emptyactivity.data.User
import com.example.emptyactivity.viewModels.AuthViewModel

class GameScoreViewModel(user: User?): ViewModel() {
    var currentScore: Int = 0
        private  set

    // This gets set before the user is actually set
    var highScore: Int = user?.highScore ?: 0
        private set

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