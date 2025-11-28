package com.example.emptyactivity.gameplay.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class GameScoreViewModel: ViewModel() {
    var currentScore: Int = 0
        private  set

    var highScore: Int = 0
        private set

    fun setCurrentScore(score: Int){
        currentScore = score

        if (score > highScore){
            highScore = score
        }
    }

    var lastMilestoneReached by mutableStateOf(0)
        private set

    fun updateMilestone(milestone: Int){
        lastMilestoneReached = milestone
    }

    fun resetMilestone(){
        lastMilestoneReached = 0
    }

    fun resetScore() {
        currentScore = 0
    }
}