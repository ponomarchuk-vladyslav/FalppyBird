package com.example.emptyactivity.repositories

import com.example.emptyactivity.data.User
import com.example.emptyactivity.interfaces.AuthRepository
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.tasks.await

class AuthRepositoryFirebase(private val auth: FirebaseAuth): AuthRepository {
    private val currentUserStateFlow = MutableStateFlow(auth.currentUser?.toUser())

    init {
        auth.addAuthStateListener { firebaseAuth ->
            currentUserStateFlow.value = firebaseAuth.currentUser?.User()
        }
    }

    override fun currentUser(): StateFlow<User?> {
        return currentUserStateFlow
    }

    override suspend fun signUp(
        email: String,
        password: String,
        confirmPassword: String
    ): Boolean {
        if (password != confirmPassword) {
            return false
        }

        try {
            auth.createUserWithEmailAndPassword(email, password).await()

            return true
        } catch (e: Exception) {
            return false
        }
    }

    override suspend fun signIn(email: String, password: String): Boolean {
        try {
            auth.signInWithEmailAndPassword(email, password).await()

            return true
        }
        catch (e: Exception) {
            return false
        }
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