package com.example.emptyactivity.factories;

public class GameViewModelFactory: _root_ide_package_.androidx.lifecycle.ViewModelProvider.Factory {
    override fun <T: ViewModel> create(modelClass: Class<T>): T {
        return AuthViewModel(MyApp.appModule.authRepository) as T
    }
}
