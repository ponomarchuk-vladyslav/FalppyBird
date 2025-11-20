package com.example.emptyactivity.gameplay.viewmodels

import androidx.compose.runtime.MutableIntState
import androidx.lifecycle.ViewModel

class GameScoreViewModel: ViewModel() {
    var currentScore: MutableIntState = mutableInt
        private  set

    var highScore: Int = 0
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