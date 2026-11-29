package com.neurova.data.repository

import com.neurova.data.local.dao.SleepDao
import com.neurova.data.local.entity.SleepEntity
import com.neurova.domain.model.SleepEntry
import com.neurova.domain.repository.SleepRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

class SleepRepositoryImpl(
    private val sleepDao: SleepDao
) : SleepRepository {

    private val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

    override suspend fun saveSleep(
        userId: String,
        dayOfWeek: String,
        totalHours: Float,
        bedtime: String,
        wakeUpTime: String,
        quality: String
    ): SleepEntry {
        val todayStr = dateFormat.format(Date())
        val entity = SleepEntity(
            id = "s_" + UUID.randomUUID().toString().take(8),
            userId = userId,
            dateString = todayStr,
            dayOfWeek = dayOfWeek,
            totalHours = totalHours,
            bedtime = bedtime,
            wakeUpTime = wakeUpTime,
            quality = quality,
            timestamp = System.currentTimeMillis()
        )
        sleepDao.insertSleep(entity)
        return entity.toDomain()
    }

    override fun getSleepHistory(userId: String): Flow<List<SleepEntry>> {
        return sleepDao.getSleepEntries(userId).map { list ->
            list.map { it.toDomain() }
        }
    }

    override suspend fun getLatestSleep(userId: String): SleepEntry? {
        return sleepDao.getLatestSleep(userId)?.toDomain()
    }
}

fun SleepEntity.toDomain(): SleepEntry {
    return SleepEntry(
        id = id,
        userId = userId,
        dateString = dateString,
        dayOfWeek = dayOfWeek,
        totalHours = totalHours,
        bedtime = bedtime,
        wakeUpTime = wakeUpTime,
        quality = quality,
        timestamp = timestamp
    )
}
