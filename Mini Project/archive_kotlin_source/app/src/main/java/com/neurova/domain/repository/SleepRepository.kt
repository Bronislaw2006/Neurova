package com.neurova.domain.repository

import com.neurova.domain.model.SleepEntry
import kotlinx.coroutines.flow.Flow

interface SleepRepository {
    suspend fun saveSleep(
        userId: String,
        dayOfWeek: String,
        totalHours: Float,
        bedtime: String,
        wakeUpTime: String,
        quality: String
    ): SleepEntry
    fun getSleepHistory(userId: String): Flow<List<SleepEntry>>
    suspend fun getLatestSleep(userId: String): SleepEntry?
}
