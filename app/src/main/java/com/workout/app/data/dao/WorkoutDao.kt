package com.workout.app.data.dao

import androidx.room.*
import com.workout.app.data.model.WorkoutSession
import com.workout.app.data.model.WorkoutSet

@Dao
interface WorkoutDao {

    @Insert
    suspend fun insertSession(session: WorkoutSession): Long

    @Update
    suspend fun updateSession(session: WorkoutSession)

    @Insert
    suspend fun insertSet(set: WorkoutSet)
}
