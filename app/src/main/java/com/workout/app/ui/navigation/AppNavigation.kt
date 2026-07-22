package com.workout.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.workout.app.data.model.DAILY_WORKOUT_EXERCISE_IDS
import com.workout.app.ui.home.HomeScreen
import com.workout.app.ui.workout.ExerciseDetailScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {

        composable("home") {
            HomeScreen(
                onExerciseClick = { id -> navController.navigate("exercise/$id") }
            )
        }

        composable(
            route = "exercise/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStack ->
            val exerciseId = backStack.arguments?.getInt("id") ?: return@composable
            val currentIndex = DAILY_WORKOUT_EXERCISE_IDS.indexOf(exerciseId)
            val nextId = DAILY_WORKOUT_EXERCISE_IDS.getOrNull(currentIndex + 1)

            ExerciseDetailScreen(
                exerciseId = exerciseId,
                onBack = { navController.popBackStack() },
                onNext = nextId?.let { id ->
                    {
                        navController.navigate("exercise/$id") {
                            popUpTo("exercise/$exerciseId") { inclusive = true }
                        }
                    }
                }
            )
        }
    }
}
