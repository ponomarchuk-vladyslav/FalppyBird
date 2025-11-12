package com.example.emptyactivity.viewModels

import androidx.lifecycle.ViewModel
import com.example.emptyactivity.data.User
import com.example.emptyactivity.interfaces.AuthRepository
import kotlinx.coroutines.flow.StateFlow

class AuthViewModel(private val authRepository: AuthRepository): ViewModel() {
    fun currentUser(): StateFlow<User?> {
        return authRepository.currentUser()
    }

    fun signUp(email: String, password: String, confirmPassword: String) {
        
    }
}