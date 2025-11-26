package com.example.emptyactivity.factories

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class CoinsViewModelFactory : ViewModelProvider.Factory {
    override fun<T : ViewModel> create(modelClass: Class<T>): T{
        return CoinsViewModel() as T
    }
}