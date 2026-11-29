package com.neurova.data.local.dao

import androidx.room.*
import com.neurova.data.local.entity.*
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    @Query("SELECT * FROM users WHERE id = :id")
    suspend fun getUserById(id: String): UserEntity?

    @Query("SELECT * FROM users WHERE email = :email LIMIT 1")
    suspend fun getUserByEmail(email: String): UserEntity?

    @Query("SELECT * FROM users WHERE role = :role")
    fun getUsersByRole(role: String): Flow<List<UserEntity>>

    @Query("SELECT * FROM users")
    fun getAllUsers(): Flow<List<UserEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: UserEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUsers(users: List<UserEntity>)

    @Query("UPDATE users SET verificationStatus = :status WHERE id = :id")
    suspend fun updateVerificationStatus(id: String, status: String)

    @Query("UPDATE users SET isActive = :isActive WHERE id = :id")
    suspend fun updateUserActiveStatus(id: String, isActive: Boolean)
}

@Dao
interface MoodDao {
    @Query("SELECT * FROM mood_entries WHERE userId = :userId ORDER BY timestamp DESC")
    fun getMoodEntries(userId: String): Flow<List<MoodEntity>>

    @Query("SELECT * FROM mood_entries WHERE userId = :userId AND dateString = :dateString LIMIT 1")
    suspend fun getMoodForDate(userId: String, dateString: String): MoodEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMood(mood: MoodEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMoods(moods: List<MoodEntity>)
}

@Dao
interface SleepDao {
    @Query("SELECT * FROM sleep_entries WHERE userId = :userId ORDER BY timestamp DESC")
    fun getSleepEntries(userId: String): Flow<List<SleepEntity>>

    @Query("SELECT * FROM sleep_entries WHERE userId = :userId ORDER BY timestamp DESC LIMIT 1")
    suspend fun getLatestSleep(userId: String): SleepEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSleep(sleep: SleepEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSleepList(list: List<SleepEntity>)
}

@Dao
interface AssessmentDao {
    @Query("SELECT * FROM assessment_results WHERE userId = :userId ORDER BY completedAt DESC")
    fun getResultsForUser(userId: String): Flow<List<AssessmentResultEntity>>

    @Query("SELECT * FROM assessment_results WHERE userId = :userId AND assessmentCode = :code ORDER BY completedAt DESC LIMIT 1")
    suspend fun getLatestResult(userId: String, code: String): AssessmentResultEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertResult(result: AssessmentResultEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertResults(results: List<AssessmentResultEntity>)
}

@Dao
interface AppointmentDao {
    @Query("SELECT * FROM appointments WHERE userId = :userId ORDER BY dateString ASC")
    fun getAppointmentsForUser(userId: String): Flow<List<AppointmentEntity>>

    @Query("SELECT * FROM appointments WHERE professionalId = :profId ORDER BY dateString ASC")
    fun getAppointmentsForProfessional(profId: String): Flow<List<AppointmentEntity>>

    @Query("SELECT * FROM appointments ORDER BY dateString ASC")
    fun getAllAppointments(): Flow<List<AppointmentEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAppointment(appointment: AppointmentEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAppointments(appointments: List<AppointmentEntity>)

    @Query("UPDATE appointments SET status = :status WHERE id = :id")
    suspend fun updateStatus(id: String, status: String)

    @Query("UPDATE appointments SET dateString = :newDate, timeSlot = :newSlot WHERE id = :id")
    suspend fun reschedule(id: String, newDate: String, newSlot: String)
}

@Dao
interface ChatDao {
    @Query("SELECT * FROM conversations WHERE userId = :userId OR professionalId = :userId")
    fun getConversations(userId: String): Flow<List<ConversationEntity>>

    @Query("SELECT * FROM messages WHERE conversationId = :convId ORDER BY timestamp ASC")
    fun getMessages(convId: String): Flow<List<MessageEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertConversation(conv: ConversationEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertConversations(convs: List<ConversationEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMessage(message: MessageEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMessages(messages: List<MessageEntity>)
}

@Dao
interface ClinicalDao {
    @Query("SELECT * FROM session_notes WHERE patientId = :patientId ORDER BY dateDisplay DESC")
    fun getSessionNotes(patientId: String): Flow<List<SessionNoteEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSessionNote(note: SessionNoteEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSessionNotes(notes: List<SessionNoteEntity>)

    @Query("SELECT * FROM support_plans WHERE patientId = :patientId LIMIT 1")
    fun getSupportPlan(patientId: String): Flow<SupportPlanEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSupportPlan(plan: SupportPlanEntity)

    @Query("SELECT * FROM reports WHERE patientId = :patientId")
    fun getReports(patientId: String): Flow<List<ReportEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReports(reports: List<ReportEntity>)

    @Query("SELECT * FROM notifications WHERE userId = :userId ORDER BY timeFormatted DESC")
    fun getNotifications(userId: String): Flow<List<NotificationEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNotification(notification: NotificationEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNotifications(notifications: List<NotificationEntity>)

    @Query("UPDATE notifications SET isRead = 1 WHERE id = :id")
    suspend fun markNotificationRead(id: String)
}
