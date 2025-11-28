package com.example.emptyactivity.factories

import androidx.lifecycle.ViewModel
import com.example.emptyactivity.MyApp
import com.example.emptyactivity.gameplay.GameViewModel
import com.example.emptyactivity.viewModels.AuthViewModel

class GameViewModelFactory: _root_ide_package_.androidx.lifecycle.ViewModelProvider.Factory {
    override fun <T: ViewModel> create(modelClass: Class<T>): T {
        return GameViewModel(MyApp.appModule.authRepository) as T
    }
}