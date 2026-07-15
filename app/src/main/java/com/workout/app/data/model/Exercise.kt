package com.workout.app.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

// exerciseType values: "REPS" | "TIMED" | "CONTRACTION"
@Entity(tableName = "exercises")
data class Exercise(
    @PrimaryKey val id: Int,
    val name: String,
    val category: String,
    val description: String,
    val targetMuscles: String,
    val exerciseType: String,
    val defaultSets: Int = 3,
    val defaultReps: Int = 10,
    val defaultDurationSeconds: Int = 0,   // for TIMED exercises
    val contractSeconds: Int = 5,          // CONTRACTION: squeeze/hold duration
    val releaseSeconds: Int = 5,           // CONTRACTION: relax/release duration
    val restBetweenSetsSeconds: Int = 60,
    val tips: String = ""
)
