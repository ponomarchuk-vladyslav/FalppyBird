package com.example.emptyactivity.factories

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.emptyactivity.MyApp
import com.example.emptyactivity.viewModels.CoinsViewModel

class GameScoreViewModelFactory : ViewModelProvider.Factory {
    override fun<T : ViewModel> create(modelClass: Class<T>): T{
        return CoinsViewModel(MyApp.appModule.authRepository) as T
    }
}