package com.workout.app.data.dao

import androidx.room.*
import com.workout.app.data.model.Exercise

@Dao
interface ExerciseDao {

    @Query("SELECT * FROM exercises WHERE id = :id")
    suspend fun getById(id: Int): Exercise?

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAll(exercises: List<Exercise>)
}
