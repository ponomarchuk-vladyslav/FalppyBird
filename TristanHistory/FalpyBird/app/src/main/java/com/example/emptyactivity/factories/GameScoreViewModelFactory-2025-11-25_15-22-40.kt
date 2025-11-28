package com.example.emptyactivity.factories

import androidx.lifecycle.ViewModel
import com.example.emptyactivity.MyApp
import com.example.emptyactivity.viewModels.AuthViewModel
import androidx.lifecycle.ViewModelProvider.Factory

class GameScoreViewModelFactory(private val authVi): Factory {
    override fun <T: ViewModel> create(modelClass: Class<T>): T {
        return AuthViewModel(MyApp.appModule.authRepository) as T
    }
}