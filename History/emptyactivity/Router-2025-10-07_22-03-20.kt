package com.example.emptyactivity

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocal
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

val LocalNavController = compositionLocalOf { error("Nav controller missing ") }

object Routes {
    const val Main = "MainScreenRoute"
    const val Settings = "SettingsScreenRoute"
}

@Composable
fun Router(modifier: Modifier = Modifier){
    val nav = rememberNavController()

    CompositionLocalProvider(LocalNavController provides nav) {
        NavHost(navController = nav, startDestination = Routes.Main, modifier = modifier.fillMaxSize()){
            composable(Routes.Main){MainScreen()}
        }
    }
}