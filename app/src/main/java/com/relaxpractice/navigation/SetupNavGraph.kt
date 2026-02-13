package com.relaxpractice.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.relaxpractice.screens.HomeScreen
import com.relaxpractice.screens.Breathing426Screen
import com.relaxpractice.screens.AlternateNostrilScreen
import com.relaxpractice.screens.GroundingScreen

@Composable
fun SetupNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(navController = navController)
        }
        composable(Screen.Breathing426.route) {
            Breathing426Screen(navController = navController)
        }
        composable(Screen.AlternateNostril.route) {
            AlternateNostrilScreen(navController = navController)
        }
        composable(Screen.Grounding.route) {
            GroundingScreen(navController = navController)
        }
    }
}

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Breathing426 : Screen("breathing_426")
    object AlternateNostril : Screen("alternate_nostril")
    object Grounding : Screen("grounding")
}
