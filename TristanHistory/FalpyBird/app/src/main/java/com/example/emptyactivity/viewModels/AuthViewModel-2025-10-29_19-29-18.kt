package com.example.emptyactivity.viewModels

import androidx.lifecycle.ViewModel
import com.example.emptyactivity.interfaces.AuthRepository

class AuthViewModel(private val authRepository: AuthRepository): ViewModel() {
    fun currentUser(): Stat
}