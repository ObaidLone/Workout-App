package com.workout.app.data.model

import kotlin.math.ceil

val DAILY_WORKOUT_EXERCISE_IDS = listOf(
    8, 33, 29,           // warm-up & mobility
    1, 2, 3,             // push-ups
    6, 4, 7,             // back
    9, 5, 16, 14,        // core
    10, 11, 13, 12, 15,  // abs
    18, 17, 19, 21, 31,  // glutes
    22, 20, 24, 23,      // lower body
    25, 26, 27, 30, 32   // pelvic floor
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
