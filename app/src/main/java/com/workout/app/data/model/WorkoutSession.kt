package com.workout.app.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "workout_sessions")
data class WorkoutSession(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val startTime: Long = System.currentTimeMillis(),
    val endTime: Long = 0L,
    val category: String,
    val difficulty: String = "",
    val totalSets: Int = 0,
    val totalReps: Int = 0,
    val durationSeconds: Int = 0
)
