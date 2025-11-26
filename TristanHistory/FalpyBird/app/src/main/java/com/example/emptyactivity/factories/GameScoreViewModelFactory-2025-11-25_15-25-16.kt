package com.example.emptyactivity.factories

import androidx.lifecycle.ViewModel
import com.example.emptyactivity.MyApp
import com.example.emptyactivity.viewModels.AuthViewModel
import androidx.lifecycle.ViewModelProvider.Factory
import com.example.emptyactivity.data.User
import com.example.emptyactivity.gameplay.viewmodels.GameScoreViewModel

class GameScoreViewModelFactory(private val user: User?): Factory {
    override fun <T: ViewModel> create(modelClass: Class<T>): T {
        return GameScoreViewModel(user) as T
    }
}