package com.example.emptyactivity.repositories

import com.example.emptyactivity.data.User
import com.example.emptyactivity.interfaces.AuthRepository
import com.google.firebase.Firebase
import com.google.firebase.FirebaseException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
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

            // Get the user's ID from the realtime database
            val userId = FirebaseAuth.getInstance().currentUser?.uid

            // Get a reference to the user using the ID
            val userRef = FirebaseDatabase
                .getInstance()
                .getReference("users")
                .child(userId!!)

            // If the user has data in the database, load it, else, create a new entry in the database
            userRef.addListenerForSingleValueEvent(object: ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    // If user has data
                    if (snapshot.exists()) {
                        // Get the users data
                        val userData = snapshot.getValue(User::class.java)

                        // Make the current user flow have the users data
                        currentUserStateFlow.value = userData

                    // If the user does not exist
                    } else {
                        // Create the new user
                        val newUser = User(email = auth.currentUser?.email ?: "")

                        // Add the new user to the database
                        userRef.setValue(newUser).addOnCompleteListener { task ->
                            // If it worked
                            if (task.isSuccessful) {
                                // Set the current user flow to the new user
                                currentUserStateFlow.value = newUser
                            }
                        }
                    }
                }

                override fun onCancelled(error: DatabaseError) {
                    print(error.message)
                }
            })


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

    private fun loadOrCreateDatabaseUser() {
        // Get the user's ID from the realtime database
        val userId = FirebaseAuth.getInstance().currentUser?.uid

        // Get a reference to the user using the ID
        val userRef = FirebaseDatabase
            .getInstance()
            .getReference("users")
            .child(userId!!)

        // If the user has data in the database, load it, else, create a new entry in the database
        userRef.addListenerForSingleValueEvent(object: ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                // If user has data
                if (snapshot.exists()) {
                    // Get the users data
                    val userData = snapshot.getValue(User::class.java)

                    // Make the current user flow have the users data
                    currentUserStateFlow.value = userData

                    // If the user does not exist
                } else {
                    // Create the new user
                    val newUser = User(email = auth.currentUser?.email ?: "")

                    // Add the new user to the database
                    userRef.setValue(newUser).addOnCompleteListener { task ->
                        // If it worked
                        if (task.isSuccessful) {
                            // Set the current user flow to the new user
                            currentUserStateFlow.value = newUser
                        }
                    }
                }
            }

            override fun onCancelled(error: DatabaseError) {
                print(error.message)
            }
        })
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