package com.workout.app.ui.home

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.workout.app.data.database.AppDatabase
import com.workout.app.data.model.DAILY_WORKOUT_EXERCISE_IDS
import com.workout.app.data.model.Exercise
import com.workout.app.data.repository.ExerciseRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class HomeUiState(
    val exercises: List<Exercise> = emptyList(),
    val isLoading: Boolean = true
)

class HomeViewModel(application: Application) : AndroidViewModel(application) {

    private val exerciseRepo = ExerciseRepository(AppDatabase.getInstance(application).exerciseDao())

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init { load() }

    private fun load() {
        viewModelScope.launch {
            val exercises = DAILY_WORKOUT_EXERCISE_IDS.mapNotNull { exerciseRepo.getById(it) }
            _uiState.value = HomeUiState(exercises = exercises, isLoading = false)
        }
    }
}
