package com.example.emptyactivity

import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf

val LocalNavController = compositionLocalOf { error("Nav controller missing ") }

object Routes {
    const val Main = "MainScreenRoute"
    const val Settings = "SettingsScreenRoute"
}

@Composable
fun R