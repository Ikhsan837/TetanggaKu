package com.example.project.ui.nav

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavType
import androidx.navigation.navArgument

// IMPORT SEMUA SCREEN
import com.example.project.ui.screens.WelcomeScreen
import com.example.project.ui.screens.LoginScreen
import com.example.project.ui.screens.SignUpScreen
import com.example.project.ui.screens.HomeScreen
import com.example.project.ui.screens.RequestListScreen
import com.example.project.ui.screens.ProfileScreen
import com.example.project.ui.screens.ChatScreen
import com.example.project.ui.screens.RequestDetailScreen


@Composable
fun NavGraph() {

    val nav = rememberNavController()

    NavHost(navController = nav, startDestination = "welcome") {

        composable("welcome") {
            WelcomeScreen(
                onLogin = { nav.navigate("login") },
                onSignUp = { nav.navigate("signup") }
            )
        }

        composable("login") {
            LoginScreen(
                onLoggedIn = { nav.navigate("home") },
                onSignUp = { nav.navigate("signup") }
            )
        }

        composable("signup") {
            SignUpScreen(
                onSignUpSuccess = { nav.navigate("home") },
                onLogin = { nav.navigate("login") }
            )
        }

        composable("home") {
            HomeScreen(
                onOpenRequests = { nav.navigate("requests") },
                onOpenProfile = { nav.navigate("profile") }
            )
        }

        composable("requests") {
            RequestListScreen(onOpenDetail = { id ->
                nav.navigate("request_detail/$id")
            })
        }

        composable("profile") { ProfileScreen() }
        composable("chat") { ChatScreen() }

        composable(
            route = "request_detail/{id}",
            arguments = listOf(navArgument("id") { type = NavType.StringType })
        ) { back ->

            val id = back.arguments?.getString("id") ?: ""

            RequestDetailScreen(requestId = id)
        }
    }
}
