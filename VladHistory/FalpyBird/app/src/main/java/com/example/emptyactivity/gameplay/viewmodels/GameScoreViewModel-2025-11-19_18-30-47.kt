package com.example.emptyactivity.gameplay.viewmodels

import androidx.compose.runtime.MutableIntState
import androidx.compose.runtime.mutableIntStateOf
import androidx.lifecycle.ViewModel

class GameScoreViewModel: ViewModel() {
    var currentScore: MutableIntState = mutableIntStateOf(0)
        private  set

    var highScore: MutableIntState = mutableIntStateOf(0)
        private set

    fun setCurrentScore(score: Int){
        currentScore.intValue = score

        if (score > highScore.intValue){
            highScore.intValue = score
        }
    }

    fun resetScore() {
        currentScore.intValue = 0
    }
}