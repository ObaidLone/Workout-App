package com.workout.app.data.repository

import com.workout.app.data.dao.ExerciseDao

class ExerciseRepository(private val dao: ExerciseDao) {
    suspend fun getById(id: Int) = dao.getById(id)
}
