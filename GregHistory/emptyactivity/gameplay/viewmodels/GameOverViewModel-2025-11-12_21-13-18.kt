package com.example.emptyactivity.gameplay.viewmodels

import android.icu.number.Scale
import androidx.lifecycle.ViewModel

class GameOverViewModel: ViewModel() {
    var currentScore: Int = 0
        private  set

    var highScore: Int = 68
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