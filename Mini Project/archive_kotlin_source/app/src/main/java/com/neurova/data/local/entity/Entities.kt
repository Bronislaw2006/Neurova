package com.neurova.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val id: String,
    val fullName: String,
    val email: String,
    val phone: String = "",
    val role: String,
    val age: Int = 24,
    val gender: String = "Female",
    val occupation: String = "Student",
    val location: String = "Mumbai, India",
    val avatarUrl: String = "",
    val isActive: Boolean = true,
    val qualification: String = "",
    val specialization: String = "",
    val experienceYears: Int = 0,
    val registrationNumber: String = "",
    val bio: String = "",
    val rating: Float = 4.9f,
    val reviewCount: Int = 120,
    val consultationFee: String = "₹1,500 / session",
    val verificationStatus: String = "VERIFIED",
    val isOnline: Boolean = true
)

@Entity(tableName = "mood_entries")
data class MoodEntity(
    @PrimaryKey val id: String,
    val userId: String,
    val dateString: String,
    val moodType: String,
    val note: String,
    val timestamp: Long
)

@Entity(tableName = "sleep_entries")
data class SleepEntity(
    @PrimaryKey val id: String,
    val userId: String,
    val dateString: String,
    val dayOfWeek: String,
    val totalHours: Float,
    val bedtime: String,
    val wakeUpTime: String,
    val quality: String,
    val timestamp: Long
)

@Entity(tableName = "assessment_results")
data class AssessmentResultEntity(
    @PrimaryKey val id: String,
    val userId: String,
    val assessmentCode: String,
    val score: Int,
    val severityLevel: String,
    val interpretation: String,
    val previousScoreDifference: Int?,
    val completedAt: Long,
    val dateDisplay: String
)

@Entity(tableName = "appointments")
data class AppointmentEntity(
    @PrimaryKey val id: String,
    val userId: String,
    val userName: String,
    val professionalId: String,
    val professionalName: String,
    val professionalTitle: String,
    val dateString: String,
    val timeSlot: String,
    val type: String,
    val status: String,
    val notes: String,
    val meetLink: String
)

@Entity(tableName = "conversations")
data class ConversationEntity(
    @PrimaryKey val id: String,
    val userId: String,
    val userName: String,
    val professionalId: String,
    val professionalName: String,
    val professionalTitle: String,
    val lastMessage: String,
    val timestampFormatted: String,
    val unreadCount: Int = 0
)

@Entity(tableName = "messages")
data class MessageEntity(
    @PrimaryKey val id: String,
    val conversationId: String,
    val senderId: String,
    val senderName: String,
    val text: String,
    val timestamp: Long,
    val timeFormatted: String,
    val isFromMe: Boolean,
    val attachmentName: String? = null,
    val attachmentSize: String? = null
)

@Entity(tableName = "session_notes")
data class SessionNoteEntity(
    @PrimaryKey val id: String,
    val patientId: String,
    val patientName: String,
    val patientAge: Int,
    val professionalId: String,
    val dateDisplay: String,
    val timeDisplay: String,
    val type: String,
    val subjective: String,
    val objective: String,
    val assessment: String,
    val plan: String,
    val keyThemesJson: String,
    val isDraft: Boolean = false
)

@Entity(tableName = "support_plans")
data class SupportPlanEntity(
    @PrimaryKey val id: String,
    val patientId: String,
    val patientName: String,
    val goalsJson: String,
    val interventionsJson: String,
    val nextReviewDate: String,
    val additionalNotes: String
)

@Entity(tableName = "notifications")
data class NotificationEntity(
    @PrimaryKey val id: String,
    val userId: String,
    val title: String,
    val message: String,
    val timeFormatted: String,
    val isRead: Boolean = false
)

@Entity(tableName = "reports")
data class ReportEntity(
    @PrimaryKey val id: String,
    val patientId: String,
    val patientName: String,
    val title: String,
    val dateDisplay: String,
    val summary: String,
    val tagsJson: String
)
