package com.relaxpractice.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.relaxpractice.screens.HomeScreen
import com.relaxpractice.screens.Breathing426Screen
import com.relaxpractice.screens.AlternateNostrilScreen
import com.relaxpractice.screens.GroundingScreen
import com.relaxpractice.screens.EpisodeRecordingScreen
import com.relaxpractice.screens.StatisticsScreen
import com.relaxpractice.screens.RelaxationScreen

@Composable
fun SetupNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = BottomNavItem.Home.route
    ) {
        composable(BottomNavItem.Home.route) {
            HomeScreen(navController = navController)
        }
        composable(BottomNavItem.Relaxation.route) {
            RelaxationScreen(navController = navController)
        }
        composable(BottomNavItem.Recording.route) {
            EpisodeRecordingScreen(navController = navController)
        }
        composable(BottomNavItem.Statistics.route) {
            StatisticsScreen(navController = navController)
        }
        
        // Detail screens for relaxation techniques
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
    object Breathing426 : Screen("breathing_426")
    object AlternateNostril : Screen("alternate_nostril")
    object Grounding : Screen("grounding")
}
