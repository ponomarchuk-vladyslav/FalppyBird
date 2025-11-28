package com.example.emptyactivity.gameplay.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.emptyactivity.factories.AuthViewModelFactory
import com.example.emptyactivity.viewModels.AuthViewModel

class GameScoreViewModel(authViewModel: AuthViewModel = AuthViewModelFactory().create(AuthViewModel() as Class<AuthViewModel>)): ViewModel() {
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

    fun resetScore() {
        currentScore = 0
    }
}