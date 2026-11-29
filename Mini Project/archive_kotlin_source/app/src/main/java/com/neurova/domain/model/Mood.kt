package com.neurova.domain.model

enum class MoodType(val label: String, val emoji: String, val scoreValue: Int) {
    VERY_LOW("Very Low", "😔", 1),
    LOW("Low", "🙁", 2),
    OKAY("Okay", "😐", 3),
    GOOD("Good", "🙂", 4),
    GREAT("Great", "😊", 5)
}

data class MoodEntry(
    val id: String,
    val userId: String,
    val dateString: String, // e.g. "2025-02-12"
    val moodType: MoodType,
    val note: String = "",
    val timestamp: Long = System.currentTimeMillis()
)
