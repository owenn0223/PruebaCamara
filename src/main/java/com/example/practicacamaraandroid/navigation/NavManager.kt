package com.example.practicacamaraandroid.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.example.practicacamaraandroid.screens.HomeScreen
import com.example.practicacamaraandroid.screens.CameraScreen

@Composable
fun NavManager() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {

        composable("home") {
            HomeScreen(navController)
        }

        composable("camera") {
            CameraScreen()
        }
    }
}