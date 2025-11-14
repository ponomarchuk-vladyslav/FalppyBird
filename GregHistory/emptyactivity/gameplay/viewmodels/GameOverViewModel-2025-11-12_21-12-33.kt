package com.example.emptyactivity.gameplay.viewmodels

import androidx.lifecycle.ViewModel

class GameOverViewModel: ViewModel() {
    var currentScore: Int = 0
        private  set
    
    var highScore: Int = 68
}