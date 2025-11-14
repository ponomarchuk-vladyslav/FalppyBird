package com.example.emptyactivity.repositories

import com.example.emptyactivity.data.User
import com.example.emptyactivity.interfaces.AuthRepository
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.flow.StateFlow

class AuthRepositoryFirebase(private val auth: FirebaseAuth): AuthRepository {
    private val currentUserFlow =
        _root_ide_package_.androidx.compose.runtime.MutableState(auth.currentUser?.toUser())

    override fun currentUser(): StateFlow<User?> {
        TODO("Not yet implemented")
    }

    override suspend fun signUp(
        email: String,
        password: String,
        confirmPassword: String
    ): Boolean {
        TODO("Not yet implemented")
    }

    override suspend fun signIn(email: String, password: String): Boolean {
        TODO("Not yet implemented")
    }

    override fun signOut() {
        TODO("Not yet implemented")
    }

    override suspend fun delete() {
        TODO("Not yet implemented")
    }
}

private fun FirebaseUser?.toUser(): User? {
    return this?.let {
        if (it.email == null)
            null
        else
            User(
                email = it.email!!
            )
    }
}