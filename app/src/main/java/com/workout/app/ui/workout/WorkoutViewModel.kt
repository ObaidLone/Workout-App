package com.workout.app.ui.workout

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.workout.app.data.database.AppDatabase
import com.workout.app.data.model.Exercise
import com.workout.app.data.model.WorkoutSession
import com.workout.app.data.model.WorkoutSet
import com.workout.app.data.repository.ExerciseRepository
import com.workout.app.data.repository.WorkoutRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

enum class WorkoutPhase {
    PREPARE, SQUEEZE, RELAX, REST, COMPLETE
}

data class WorkoutUiState(
    val exercise: Exercise? = null,
    val currentSet: Int = 1,
    val totalSets: Int = 3,
    val currentRep: Int = 1,
    val totalReps: Int = 10,
    val phase: WorkoutPhase = WorkoutPhase.PREPARE,
    val phaseSecondsRemaining: Int = 3,
    val phaseProgress: Float = 1f,
    val sessionDurationSeconds: Int = 0,
    val totalSetsCompleted: Int = 0,
    val isPaused: Boolean = false,
    val hasStarted: Boolean = false,
    val isFinished: Boolean = false
)

class WorkoutViewModel(
    application: Application,
    private val exerciseId: Int
) : AndroidViewModel(application) {

    private val db     = AppDatabase.getInstance(application)
    private val exRepo = ExerciseRepository(db.exerciseDao())
    private val wkRepo = WorkoutRepository(db.workoutDao())
    private val sound  = SoundManager()

    private val _state = MutableStateFlow(WorkoutUiState())
    val uiState: StateFlow<WorkoutUiState> = _state.asStateFlow()

    private var sessionId: Long = -1L
    private var sessionStart: Long = 0L
    private var sessionSeconds = 0
    private var setsCompleted = 0
    private var repsCompleted = 0

    private var phaseJob: Job? = null
    private var clockJob: Job? = null

    init {
        viewModelScope.launch {
            val ex = exRepo.getById(exerciseId) ?: return@launch
            _state.update { it.copy(exercise = ex, totalSets = ex.defaultSets, totalReps = ex.defaultReps) }
        }
    }

    fun onStart() {
        if (_state.value.hasStarted) return
        val ex = _state.value.exercise ?: return
        viewModelScope.launch {
            sessionStart = System.currentTimeMillis()
            sessionId = wkRepo.createSession(
                WorkoutSession(startTime = sessionStart, category = ex.category)
            )
            _state.update { it.copy(hasStarted = true) }
            tickClock()
            beginExercise()
        }
    }

    fun onStop() { sound.playStop(); finish() }

    private fun beginExercise() {
        val ex = _state.value.exercise ?: return
        _state.update {
            it.copy(
                currentSet = 1, totalSets = ex.defaultSets,
                currentRep = 1, totalReps = ex.defaultReps,
                phase = WorkoutPhase.PREPARE, phaseSecondsRemaining = 3, phaseProgress = 1f
            )
        }
        runTimer(3)
    }

    private fun runTimer(totalSecs: Int) {
        phaseJob?.cancel()
        phaseJob = viewModelScope.launch {
            var remaining = totalSecs
            while (true) {
                if (_state.value.isPaused) { delay(200L); continue }
                _state.update {
                    it.copy(
                        phaseSecondsRemaining = remaining,
                        phaseProgress = if (totalSecs > 0) remaining.toFloat() / totalSecs else 0f
                    )
                }
                if (_state.value.phase == WorkoutPhase.PREPARE && remaining in 1..3) {
                    sound.playCountdownTick()
                }
                if (remaining <= 0) break
                delay(1000L)
                remaining--
            }
            onPhaseEnd()
        }
    }

    private fun onPhaseEnd() {
        val s  = _state.value
        val ex = s.exercise ?: return
        when (s.phase) {
            WorkoutPhase.PREPARE  -> enterPhase(WorkoutPhase.SQUEEZE, squeezeSeconds(ex))
            WorkoutPhase.SQUEEZE  -> when (ex.exerciseType) {
                "CONTRACTION" -> enterPhase(WorkoutPhase.RELAX, ex.releaseSeconds)
                "TIMED"       -> afterRepDone(ex, s)
                else          -> { }
            }
            WorkoutPhase.RELAX    -> afterRepDone(ex, s)
            WorkoutPhase.REST     -> enterPhase(WorkoutPhase.PREPARE, 3)
            WorkoutPhase.COMPLETE -> { }
        }
    }

    private fun squeezeSeconds(ex: Exercise) = when (ex.exerciseType) {
        "CONTRACTION" -> ex.contractSeconds
        "TIMED"       -> ex.defaultDurationSeconds
        else          -> 0
    }

    private fun afterRepDone(ex: Exercise, s: WorkoutUiState) {
        repsCompleted++
        saveSet(ex, s, 1)
        val nextRep = s.currentRep + 1
        // A TIMED set is a single hold, not totalReps repetitions of it.
        if (ex.exerciseType != "TIMED" && nextRep <= s.totalReps) {
            _state.update { it.copy(currentRep = nextRep) }
            enterPhase(WorkoutPhase.SQUEEZE, squeezeSeconds(ex))
        } else {
            afterSetDone(ex, s)
        }
    }

    private fun afterSetDone(ex: Exercise, s: WorkoutUiState) {
        setsCompleted++
        _state.update { it.copy(totalSetsCompleted = setsCompleted) }
        val nextSet = s.currentSet + 1
        if (nextSet <= s.totalSets) {
            _state.update { it.copy(currentSet = nextSet, currentRep = 1) }
            enterPhase(WorkoutPhase.REST, ex.restBetweenSetsSeconds)
        } else {
            sound.playFinish()
            finish()
        }
    }

    fun onCompleteSet() {
        val s  = _state.value
        val ex = s.exercise ?: return
        if (ex.exerciseType != "REPS") return
        phaseJob?.cancel()
        saveSet(ex, s, ex.defaultReps)
        afterSetDone(ex, s)
    }

    fun onPauseToggle() {
        if (_state.value.phase == WorkoutPhase.COMPLETE) return
        _state.update { it.copy(isPaused = !it.isPaused) }
    }

    fun onSkip() {
        val s  = _state.value
        val ex = s.exercise ?: return
        if (s.phase == WorkoutPhase.COMPLETE) return
        if (s.phase == WorkoutPhase.SQUEEZE && ex.exerciseType == "REPS") {
            onCompleteSet()
        } else {
            phaseJob?.cancel()
            onPhaseEnd()
        }
    }

    private fun enterPhase(phase: WorkoutPhase, secs: Int) {
        when (phase) {
            WorkoutPhase.SQUEEZE -> sound.playGo()
            WorkoutPhase.RELAX   -> sound.playRelax()
            WorkoutPhase.REST    -> sound.playRest()
            else                 -> Unit
        }
        _state.update { it.copy(phase = phase, phaseSecondsRemaining = secs, phaseProgress = 1f) }
        runTimer(secs)
    }

    private fun saveSet(ex: Exercise, s: WorkoutUiState, repsThisSet: Int) {
        viewModelScope.launch {
            wkRepo.addSet(WorkoutSet(
                sessionId       = sessionId,
                exerciseId      = ex.id,
                exerciseName    = ex.name,
                setNumber       = s.currentSet,
                completedReps   = repsThisSet,
                durationSeconds = squeezeSeconds(ex)
            ))
        }
    }

    private fun tickClock() {
        clockJob = viewModelScope.launch {
            while (true) {
                delay(1000L)
                if (_state.value.isPaused) continue
                sessionSeconds++
                _state.update { it.copy(sessionDurationSeconds = sessionSeconds) }
            }
        }
    }

    private fun finish() {
        phaseJob?.cancel()
        clockJob?.cancel()
        viewModelScope.launch {
            if (sessionId != -1L) {
                wkRepo.updateSession(WorkoutSession(
                    id              = sessionId,
                    startTime       = sessionStart,
                    endTime         = System.currentTimeMillis(),
                    category        = _state.value.exercise?.category ?: "",
                    totalSets       = setsCompleted,
                    totalReps       = repsCompleted,
                    durationSeconds = sessionSeconds
                ))
            }
            _state.update { it.copy(isFinished = true) }
        }
    }

    override fun onCleared() {
        super.onCleared()
        phaseJob?.cancel()
        clockJob?.cancel()
        sound.release()
    }

    companion object {
        fun factory(app: Application, exerciseId: Int): ViewModelProvider.Factory =
            viewModelFactory { initializer { WorkoutViewModel(app, exerciseId) } }
    }
}
