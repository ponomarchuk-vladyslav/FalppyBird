package com.example.emptyactivity

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navDeepLink
import com.example.emptyactivity.screens.AboutUsScreen
import com.example.emptyactivity.screens.ContactScreen
import com.example.emptyactivity.screens.GambleScreen
import com.example.emptyactivity.screens.LoginScreen
import com.example.emptyactivity.screens.GameScreen
import com.example.emptyactivity.screens.MainScreen
import com.example.emptyactivity.screens.RegisterScreen
import com.example.emptyactivity.screens.SettingsScreen

val LocalNavController = compositionLocalOf<NavHostController> { error("Nav controller missing ") }

object Routes {
    const val Main = "MainScreenRoute"
    const val Settings = "SettingsScreenRoute"
    const val Gamble = "GambleScreenRoute" // feel free to change to whatever
    const val AboutUs = "AboutUsScreenRoute" // feel free to change to whatever
    const val Game = "GameScreenRoute"
    const val Register = "RegisterScreenRoute"
    const val Login = "LoginScreenRoute"
    const val Contact = "ContactScreenRoute"
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Router(modifier: Modifier = Modifier){
    val nav = rememberNavController()

    CompositionLocalProvider(LocalNavController provides nav) {
        NavHost(navController = nav, startDestination = Routes.Contact, modifier = modifier.fillMaxSize()){
            composable(Routes.Main){MainScreen()}
            composable(Routes.Settings){ SettingsScreen() }
            composable(Routes.Gamble) { GambleScreen() }
            composable(Routes.AboutUs) { AboutUsScreen() }
            composable(Routes.Register) { RegisterScreen() }
            composable(Routes.Login) { LoginScreen() }
            composable(Routes.Game) { GameScreen() }
            composable(Routes.Contact) { ContactScreen() }
            composable("deeplink", deepLinks = listOf(navDeepLink { uriPattern = "example://compose.falpybird/?email={email}" })) { backStackEntry ->
                LoginScreen(_email = backStackEntry.arguments?.getString("email") ?: "")
            }
        }
    }
}