package com.example.emptyactivity.interfaces

import kotlinx.coroutines.flow.StateFlow

interface AuthRepository {
    fun currentUser(): StateFlow<User?>
}