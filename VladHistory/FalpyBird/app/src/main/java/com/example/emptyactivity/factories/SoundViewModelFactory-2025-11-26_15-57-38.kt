package com.example.emptyactivity.factories

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.emptyactivity.MyApp
import com.example.emptyactivity.viewModels.CoinsViewModel
import com.example.emptyactivity.viewModels.SoundViewModel

class SoundViewModelFactory(context: Context) : ViewModelProvider.Factory {
    val conte
    override fun<T : ViewModel> create(modelClass: Class<T>): T{
        return SoundViewModel(MyApp.appModule.authRepository, context = context) as T
    }
}