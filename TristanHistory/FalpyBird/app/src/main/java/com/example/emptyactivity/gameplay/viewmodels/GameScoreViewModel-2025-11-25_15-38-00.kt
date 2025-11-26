package com.example.emptyactivity.gameplay.viewmodels

import androidx.lifecycle.ViewModel
import com.example.emptyactivity.data.User
import com.example.emptyactivity.viewModels.AuthViewModel

class GameScoreViewModel(user: User?): ViewModel() {
    var currentScore: Int = 0
        private  set

    var highScore: Int = if (user == null) 0 else user.highScore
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
}