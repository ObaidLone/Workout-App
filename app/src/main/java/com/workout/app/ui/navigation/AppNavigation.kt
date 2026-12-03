package com.workout.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.workout.app.data.model.sectionByKey
import com.workout.app.ui.home.HomeScreen
import com.workout.app.ui.section.SectionScreen
import com.workout.app.ui.workout.ExerciseDetailScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {

        composable("home") {
            HomeScreen(
                onSectionClick = { key -> navController.navigate("section/$key") }
            )
        }

        composable(
            route = "section/{section}",
            arguments = listOf(navArgument("section") { type = NavType.StringType })
        ) { backStack ->
            val sectionKey = backStack.arguments?.getString("section") ?: return@composable
            SectionScreen(
                sectionKey = sectionKey,
                onBack = { navController.popBackStack() },
                onExerciseClick = { id -> navController.navigate("exercise/$sectionKey/$id") }
            )
        }

        composable(
            route = "exercise/{section}/{id}",
            arguments = listOf(
                navArgument("section") { type = NavType.StringType },
                navArgument("id") { type = NavType.IntType }
            )
        ) { backStack ->
            val sectionKey = backStack.arguments?.getString("section") ?: return@composable
            val exerciseId = backStack.arguments?.getInt("id") ?: return@composable
            // "Next" stays inside the section; after its last exercise we return to the section list.
            val ids = sectionByKey(sectionKey)?.exerciseIds.orEmpty()
            val currentIndex = ids.indexOf(exerciseId)
            val nextId = if (currentIndex >= 0) ids.getOrNull(currentIndex + 1) else null

            ExerciseDetailScreen(
                exerciseId = exerciseId,
                onBack = { navController.popBackStack() },
                onNext = nextId?.let { id ->
                    {
                        navController.navigate("exercise/$sectionKey/$id") {
                            popUpTo("exercise/{section}/{id}") { inclusive = true }
                        }
                    }
                }
            )
        }
    }
}
