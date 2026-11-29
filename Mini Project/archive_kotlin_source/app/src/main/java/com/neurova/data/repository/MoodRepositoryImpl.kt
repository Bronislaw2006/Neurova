package com.neurova.data.repository

import com.neurova.data.local.dao.MoodDao
import com.neurova.data.local.entity.MoodEntity
import com.neurova.domain.model.MoodEntry
import com.neurova.domain.model.MoodType
import com.neurova.domain.repository.MoodRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

class MoodRepositoryImpl(
    private val moodDao: MoodDao
) : MoodRepository {

    private val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

    override suspend fun saveMood(userId: String, mood: MoodType, note: String): MoodEntry {
        val todayStr = dateFormat.format(Date())
        val entity = MoodEntity(
            id = "m_" + UUID.randomUUID().toString().take(8),
            userId = userId,
            dateString = todayStr,
            moodType = mood.name,
            note = note,
            timestamp = System.currentTimeMillis()
        )
        moodDao.insertMood(entity)
        return entity.toDomain()
    }

    override fun getMoodHistory(userId: String): Flow<List<MoodEntry>> {
        return moodDao.getMoodEntries(userId).map { list ->
            list.map { it.toDomain() }
        }
    }

    override suspend fun getTodayMood(userId: String): MoodEntry? {
        val todayStr = dateFormat.format(Date())
        return moodDao.getMoodForDate(userId, todayStr)?.toDomain()
    }

    override suspend fun getMonthlyMoodMap(userId: String, year: Int, month: Int): Map<Int, MoodType> {
        val history = moodDao.getMoodEntries(userId).firstOrNull() ?: emptyList()
        val result = mutableMapOf<Int, MoodType>()
        history.forEach { entry ->
            try {
                val parts = entry.dateString.split("-")
                if (parts.size == 3) {
                    val y = parts[0].toInt()
                    val m = parts[1].toInt()
                    val d = parts[2].toInt()
                    if (y == year && m == month) {
                        result[d] = MoodType.valueOf(entry.moodType)
                    }
                }
            } catch (_: Exception) {}
        }
        return result
    }
}

fun MoodEntity.toDomain(): MoodEntry {
    return MoodEntry(
        id = id,
        userId = userId,
        dateString = dateString,
        moodType = try { MoodType.valueOf(moodType) } catch (_: Exception) { MoodType.OKAY },
        note = note,
        timestamp = timestamp
    )
}
