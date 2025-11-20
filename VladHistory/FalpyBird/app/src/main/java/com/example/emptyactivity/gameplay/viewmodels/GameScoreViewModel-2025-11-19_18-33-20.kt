package com.example.emptyactivity.gameplay.viewmodels

import androidx.compose.runtime.MutableIntState
import androidx.compose.runtime.Recomposer
import androidx.compose.runtime.mutableIntStateOf
import androidx.lifecycle.ViewModel

class GameScoreViewModel: ViewModel() {
    private var currentScore: MutableIntState = mutableIntStateOf(0)
    val CurrentScore: Recomposer.State
        get() = currentScore

    private var highScore: MutableIntState = mutableIntStateOf(0)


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