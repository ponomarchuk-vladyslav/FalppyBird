package com.example.emptyactivity

import android.content.Context
import com.example.emptyactivity.interfaces.AuthRepository
import com.example.emptyactivity.repositories.AuthRepositoryFirebase
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth // INCORRECT IMPORT FOR SOME REASON
import com.google.firebase.auth.ktx.auth

class AppModule(
    private var appContext: Context
) {
    val authRepository: AuthRepository by lazy {
        AuthRepositoryFirebase(Firebase.auth)
    }
}