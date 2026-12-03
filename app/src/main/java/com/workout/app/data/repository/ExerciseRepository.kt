package com.workout.app.data.repository

import com.workout.app.data.dao.ExerciseDao
import com.workout.app.data.model.Exercise

class ExerciseRepository(private val dao: ExerciseDao) {
    suspend fun getById(id: Int) = dao.getById(id)

    /** Returns the exercises in the same order as [ids]; unknown ids are skipped. */
    suspend fun getByIds(ids: List<Int>): List<Exercise> {
        val byId = dao.getByIds(ids).associateBy { it.id }
        return ids.mapNotNull { byId[it] }
    }
}
