package com.example.emptyactivity

import android.app.Application

class MyApp: Application() {
    companion object {
        lateinit var appModule: `AppModule.kt`
    }

    override fun onCreate() {
        super.onCreate()

        appModule = `AppModule.kt`(this)
    }
}