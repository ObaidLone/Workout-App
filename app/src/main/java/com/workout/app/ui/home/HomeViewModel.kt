package com.workout.app.ui.home

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.workout.app.data.database.AppDatabase
import com.workout.app.data.model.WORKOUT_SECTIONS
import com.workout.app.data.model.WorkoutSection
import com.workout.app.data.model.estimateMinutes
import com.workout.app.data.repository.ExerciseRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class SectionSummary(
    val section: WorkoutSection,
    val exerciseCount: Int,
    val estimatedMinutes: Int
)

data class HomeUiState(
    val sections: List<SectionSummary> = emptyList(),
    val isLoading: Boolean = true
)

class HomeViewModel(application: Application) : AndroidViewModel(application) {

    private val exerciseRepo = ExerciseRepository(AppDatabase.getInstance(application).exerciseDao())

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init { load() }

    private fun load() {
        viewModelScope.launch {
            val byId = exerciseRepo.getByIds(WORKOUT_SECTIONS.flatMap { it.exerciseIds }).associateBy { it.id }
            val sections = WORKOUT_SECTIONS.map { section ->
                val exercises = section.exerciseIds.mapNotNull { byId[it] }
                SectionSummary(section, exercises.size, estimateMinutes(exercises))
            }
            _uiState.value = HomeUiState(sections = sections, isLoading = false)
        }
    }
}
