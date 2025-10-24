package com.example.emptyactivity

import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.saveable.rememberSaveable
import java.lang.reflect.Modifier

val LocalNavController = compositionLocalOf { error("Nav controller missing ") }

object Routes {
    const val Main = "MainScreenRoute"
    const val Settings = "SettingsScreenRoute"
}

@Composable
fun Router(modifier: Modifier = Modifier){
    val nav = rememberNa
}