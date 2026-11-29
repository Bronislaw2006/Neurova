package com.neurova.domain.model

data class SleepEntry(
    val id: String,
    val userId: String,
    val dateString: String, // e.g. "2025-02-12"
    val dayOfWeek: String,  // e.g. "Mon"
    val totalHours: Float,  // e.g. 7.33f (7h 20m)
    val bedtime: String = "11:15 PM",
    val wakeUpTime: String = "6:35 AM",
    val quality: String = "Good",
    val timestamp: Long = System.currentTimeMillis()
)
