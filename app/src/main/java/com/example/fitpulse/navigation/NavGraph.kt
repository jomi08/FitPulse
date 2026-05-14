package com.example.fitpulse.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.fitpulse.screens.*
import com.example.fitpulse.viewmodel.FitViewModel

sealed class Screen(val route: String) {
    object Home       : Screen("home")
    object Explore    : Screen("explore")
    object MyPlan     : Screen("myplan")
    object Stats      : Screen("stats")
    object Profile    : Screen("profile")
    object Nutrition  : Screen("nutrition")
    object WorkoutDetail : Screen("workout_detail")
}

@Composable
fun FitNavGraph(
    navController: NavHostController,
    viewModel: FitViewModel
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(navController, viewModel)
        }
        composable(Screen.Explore.route) {
            ExploreScreen(navController, viewModel)
        }
        composable(Screen.MyPlan.route) {
            MyPlanScreen(navController, viewModel)
        }
        composable(Screen.Stats.route) {
            StatsScreen(navController, viewModel)
        }
        composable(Screen.Profile.route) {
            ProfileScreen(navController, viewModel)
        }
        composable(Screen.Nutrition.route) {
            NutritionScreen(navController, viewModel)
        }
        composable(Screen.WorkoutDetail.route) {
            WorkoutDetailScreen(navController, viewModel)
        }
    }
}