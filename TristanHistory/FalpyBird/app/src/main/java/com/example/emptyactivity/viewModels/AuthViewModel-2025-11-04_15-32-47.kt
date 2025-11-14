package com.example.emptyactivity.viewModels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.emptyactivity.data.User
import com.example.emptyactivity.interfaces.AuthRepository
import com.google.android.gms.tasks.Tasks.await
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AuthViewModel(private val authRepository: AuthRepository): ViewModel() {
    fun currentUser(): StateFlow<User?> {
        return authRepository.currentUser()
    }

    fun signUp(email: String, password: String, confirmPassword: String) {
        viewModelScope.launch {
            authRepository.signUp(email, password, confirmPassword)
        }
    }

    fun signIn(email: String, password: String): Boolean {
        var result: Boolean

        viewModelScope.launch {
            result = await authRepository.signIn(email, password)
        }

        return result
    }

    fun signOut() {
        authRepository.signOut()
    }

    fun delete() {
        viewModelScope.launch {
            authRepository.delete()
        }
    }

    fun setUsername(username: String) {
        authRepository.setUsername(username)
    }
}