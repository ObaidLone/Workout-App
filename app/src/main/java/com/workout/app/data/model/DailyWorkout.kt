package com.workout.app.data.model

import kotlin.math.ceil

val DAILY_WORKOUT_EXERCISE_IDS = listOf(
    1, 2, 3,        // push-ups
    4, 6, 7, 8,     // back & posture
    5, 9, 14, 16,   // core
    10, 11, 12, 13, 15,  // abs
    17, 18, 19, 20, 21, 22, 23, 24, 29, 31, 33,  // glutes & lower body
    25, 26, 27, 30, 32  // kegel
)

private const val SECONDS_PER_REP_ESTIMATE = 3

private fun estimateSeconds(exercise: Exercise): Int {
    val perSetSeconds = when (exercise.exerciseType) {
        "CONTRACTION" -> exercise.defaultReps * (exercise.contractSeconds + exercise.releaseSeconds)
        "TIMED" -> exercise.defaultDurationSeconds
        else -> exercise.defaultReps * SECONDS_PER_REP_ESTIMATE
    }
    val restSeconds = if (exercise.defaultSets > 1) (exercise.defaultSets - 1) * exercise.restBetweenSetsSeconds else 0
    return exercise.defaultSets * perSetSeconds + restSeconds
}

fun estimateMinutes(exercises: List<Exercise>): Int {
    val totalSeconds = exercises.sumOf { estimateSeconds(it) }
    return ceil(totalSeconds / 60.0).toInt().coerceAtLeast(1)
}
