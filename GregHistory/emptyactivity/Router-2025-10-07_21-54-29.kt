package com.example.emptyactivity

import androidx.compose.runtime.compositionLocalOf

val LocalNavController = compositionLocalOf { error("Nav controller missing ") }

object Routes {
    const val Main = "MainScreen"
    const val Settings = "SettingsScreenRoute"
}