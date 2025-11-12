package com.example.emptyactivity.repositories

import com.example.emptyactivity.data.User
import com.example.emptyactivity.interfaces.AuthRepository
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.database
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.tasks.await

class AuthRepositoryFirebase(private val auth: FirebaseAuth): AuthRepository {
    private val currentUserStateFlow = MutableStateFlow(auth.currentUser?.toUser())

    init {
        auth.addAuthStateListener { firebaseAuth ->
            currentUserStateFlow.value = firebaseAuth.currentUser?.toUser()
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

            // Get the current user from the authenticator
            val user: FirebaseUser? = FirebaseAuth.getInstance().currentUser

            // If the user is actually logged in
            if (user != null) {
                // Get the user ID
                val userId = user.uid

                // Get a reference to the database
                val databaseRef = FirebaseDatabase
                    .getInstance()
                    .getReference("users")
                    .child(userId)

                // check if the user is already in the database
            }

            return true
        }
        catch (e: Exception) {
            return false
        }
    }

    override fun signOut() {
        return auth.signOut()
    }

    override suspend fun delete() {
        if (auth.currentUser != null) {
            auth.currentUser!!.delete()
        }
    }

    override fun setUsername(username: String) {
        if (auth.currentUser != null) {
            auth.currentUser.toUser()!!.username = username
        }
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