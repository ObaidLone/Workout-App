package com.workout.app.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "workout_sets")
data class WorkoutSet(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val sessionId: Long,
    val exerciseId: Int,
    val exerciseName: String,
    val setNumber: Int,
    val completedReps: Int,
    val durationSeconds: Int = 0,
    val timestamp: Long = System.currentTimeMillis()
)
