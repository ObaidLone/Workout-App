package com.workout.app.data.model

import kotlin.math.ceil

data class WorkoutSection(
    val key: String,
    val title: String,
    val exerciseIds: List<Int>   // in the order they are trained
)

val WORKOUT_SECTIONS = listOf(
    WorkoutSection("warm_up",      "Warm-up & Mobility", listOf(8, 33, 29)),
    WorkoutSection("push_ups",     "Push-ups",           listOf(1, 2, 3)),
    WorkoutSection("back",         "Back",               listOf(6, 4, 7)),
    WorkoutSection("back_stretch", "Back Stretches",     listOf(34, 35, 36, 40, 43, 44, 37, 38, 39, 42, 41)),
    WorkoutSection("core",         "Core",               listOf(9, 5, 16, 14)),
    WorkoutSection("abs",          "Abs",                listOf(10, 11, 13, 12, 15)),
    WorkoutSection("glutes",       "Glutes",             listOf(18, 17, 19, 21, 31)),
    WorkoutSection("lower_body",   "Lower Body",         listOf(22, 20, 24, 23)),
    WorkoutSection("pelvic_floor", "Pelvic Floor",       listOf(25, 26, 27, 30, 32))
)

fun sectionByKey(key: String): WorkoutSection? = WORKOUT_SECTIONS.firstOrNull { it.key == key }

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
