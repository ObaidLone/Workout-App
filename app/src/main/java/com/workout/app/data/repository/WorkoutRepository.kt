package com.workout.app.data.repository

import com.workout.app.data.dao.WorkoutDao
import com.workout.app.data.model.WorkoutSession
import com.workout.app.data.model.WorkoutSet

class WorkoutRepository(private val dao: WorkoutDao) {
    suspend fun createSession(session: WorkoutSession): Long = dao.insertSession(session)
    suspend fun updateSession(session: WorkoutSession) = dao.updateSession(session)
    suspend fun addSet(set: WorkoutSet) = dao.insertSet(set)
}
