package com.example.emptyactivity.factories

import androidx.lifecycle.ViewModel
import com.example.emptyactivity.MyApp
import com.example.emptyactivity.viewModels.AuthViewModel

class AuthViewModelFactory: _root_ide_package_.androidx.lifecycle.ViewModelProvider.Factory {
    /**
     * Creates an instance of the requested ViewModel.
     *
     * @param modelClass The ViewModel class that is being requested.
     * @return A new instance of CoinsViewModel with the injected authRepository dependency.
     */
    override fun <T: ViewModel> create(modelClass: Class<T>): T {
        return AuthViewModel(MyApp.appModule.authRepository) as T
    }
}