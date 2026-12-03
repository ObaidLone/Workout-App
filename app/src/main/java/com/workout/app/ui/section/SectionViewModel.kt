package com.workout.app.ui.section

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.workout.app.data.database.AppDatabase
import com.workout.app.data.model.Exercise
import com.workout.app.data.model.WorkoutSection
import com.workout.app.data.model.estimateMinutes
import com.workout.app.data.model.sectionByKey
import com.workout.app.data.repository.ExerciseRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class SectionUiState(
    val section: WorkoutSection? = null,
    val exercises: List<Exercise> = emptyList(),
    val estimatedMinutes: Int = 0,
    val isLoading: Boolean = true
)

class SectionViewModel(
    application: Application,
    sectionKey: String
) : AndroidViewModel(application) {

    private val exerciseRepo = ExerciseRepository(AppDatabase.getInstance(application).exerciseDao())

    private val _uiState = MutableStateFlow(SectionUiState(section = sectionByKey(sectionKey)))
    val uiState: StateFlow<SectionUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            val exercises = exerciseRepo.getByIds(_uiState.value.section?.exerciseIds.orEmpty())
            _uiState.update {
                it.copy(exercises = exercises, estimatedMinutes = estimateMinutes(exercises), isLoading = false)
            }
        }
    }

    companion object {
        fun factory(app: Application, sectionKey: String): ViewModelProvider.Factory =
            viewModelFactory { initializer { SectionViewModel(app, sectionKey) } }
    }
}
