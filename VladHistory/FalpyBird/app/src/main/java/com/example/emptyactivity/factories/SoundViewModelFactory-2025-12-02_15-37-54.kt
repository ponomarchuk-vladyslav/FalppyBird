package com.example.emptyactivity.factories

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.emptyactivity.MyApp
import com.example.emptyactivity.viewModels.CoinsViewModel
import com.example.emptyactivity.viewModels.SoundViewModel

// Creates a new sound viewmodel with a provided context for the sound players
class SoundViewModelFactory(context: Context) : ViewModelProvider.Factory {
    val context = context
    override fun<T : ViewModel> create(modelClass: Class<T>): T{
        return SoundViewModel(MyApp.appModule.authRepository, context = context) as T
    }
}