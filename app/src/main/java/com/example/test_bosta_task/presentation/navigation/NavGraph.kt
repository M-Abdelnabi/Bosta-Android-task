package com.example.test_bosta_task.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.test_bosta_task.presentation.feature.details.DetailsScreen
import com.example.test_bosta_task.presentation.feature.home.HomeScreen

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Home
    ) {
        composable<Home> {
            HomeScreen(
                onGameClick = { gameId ->
                    navController.navigate(Details(gameId))
                }
            )
        }

        composable<Details> {
            DetailsScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
