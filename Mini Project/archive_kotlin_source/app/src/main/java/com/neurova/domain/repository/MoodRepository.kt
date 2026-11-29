package com.neurova.domain.repository

import com.neurova.domain.model.MoodEntry
import com.neurova.domain.model.MoodType
import kotlinx.coroutines.flow.Flow

interface MoodRepository {
    suspend fun saveMood(userId: String, mood: MoodType, note: String): MoodEntry
    fun getMoodHistory(userId: String): Flow<List<MoodEntry>>
    suspend fun getTodayMood(userId: String): MoodEntry?
    suspend fun getMonthlyMoodMap(userId: String, year: Int, month: Int): Map<Int, MoodType>
}
