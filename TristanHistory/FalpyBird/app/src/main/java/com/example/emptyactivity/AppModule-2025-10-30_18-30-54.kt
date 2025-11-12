package com.example.emptyactivity

import android.content.Context
import com.example.emptyactivity.interfaces.AuthRepository

class AppModule(
    private var appContext: Context
) {
    val authRepository: AuthRepository by lazy {
        AuthRepo
    }
}