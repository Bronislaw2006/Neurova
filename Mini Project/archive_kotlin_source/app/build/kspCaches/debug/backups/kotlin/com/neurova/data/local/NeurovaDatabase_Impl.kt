package com.neurova.`data`.local

import androidx.room.DatabaseConfiguration
import androidx.room.InvalidationTracker
import androidx.room.RoomDatabase
import androidx.room.RoomOpenHelper
import androidx.room.migration.AutoMigrationSpec
import androidx.room.migration.Migration
import androidx.room.util.TableInfo
import androidx.room.util.TableInfo.Companion.read
import androidx.room.util.dropFtsSyncTriggers
import androidx.sqlite.db.SupportSQLiteDatabase
import androidx.sqlite.db.SupportSQLiteOpenHelper
import com.neurova.`data`.local.dao.AppointmentDao
import com.neurova.`data`.local.dao.AppointmentDao_Impl
import com.neurova.`data`.local.dao.AssessmentDao
import com.neurova.`data`.local.dao.AssessmentDao_Impl
import com.neurova.`data`.local.dao.ChatDao
import com.neurova.`data`.local.dao.ChatDao_Impl
import com.neurova.`data`.local.dao.ClinicalDao
import com.neurova.`data`.local.dao.ClinicalDao_Impl
import com.neurova.`data`.local.dao.MoodDao
import com.neurova.`data`.local.dao.MoodDao_Impl
import com.neurova.`data`.local.dao.SleepDao
import com.neurova.`data`.local.dao.SleepDao_Impl
import com.neurova.`data`.local.dao.UserDao
import com.neurova.`data`.local.dao.UserDao_Impl
import java.lang.Class
import java.util.ArrayList
import java.util.HashMap
import java.util.HashSet
import javax.`annotation`.processing.Generated
import kotlin.Any
import kotlin.Lazy
import kotlin.String
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.Map
import kotlin.collections.MutableList
import kotlin.collections.Set

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION"])
public class NeurovaDatabase_Impl : NeurovaDatabase() {
  private val _userDao: Lazy<UserDao> = lazy {
    UserDao_Impl(this)
  }


  private val _moodDao: Lazy<MoodDao> = lazy {
    MoodDao_Impl(this)
  }


  private val _sleepDao: Lazy<SleepDao> = lazy {
    SleepDao_Impl(this)
  }


  private val _assessmentDao: Lazy<AssessmentDao> = lazy {
    AssessmentDao_Impl(this)
  }


  private val _appointmentDao: Lazy<AppointmentDao> = lazy {
    AppointmentDao_Impl(this)
  }


  private val _chatDao: Lazy<ChatDao> = lazy {
    ChatDao_Impl(this)
  }


  private val _clinicalDao: Lazy<ClinicalDao> = lazy {
    ClinicalDao_Impl(this)
  }


  protected override fun createOpenHelper(config: DatabaseConfiguration): SupportSQLiteOpenHelper {
    val _openCallback: SupportSQLiteOpenHelper.Callback = RoomOpenHelper(config, object :
        RoomOpenHelper.Delegate(1) {
      public override fun createAllTables(db: SupportSQLiteDatabase) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `users` (`id` TEXT NOT NULL, `fullName` TEXT NOT NULL, `email` TEXT NOT NULL, `phone` TEXT NOT NULL, `role` TEXT NOT NULL, `age` INTEGER NOT NULL, `gender` TEXT NOT NULL, `occupation` TEXT NOT NULL, `location` TEXT NOT NULL, `avatarUrl` TEXT NOT NULL, `isActive` INTEGER NOT NULL, `qualification` TEXT NOT NULL, `specialization` TEXT NOT NULL, `experienceYears` INTEGER NOT NULL, `registrationNumber` TEXT NOT NULL, `bio` TEXT NOT NULL, `rating` REAL NOT NULL, `reviewCount` INTEGER NOT NULL, `consultationFee` TEXT NOT NULL, `verificationStatus` TEXT NOT NULL, `isOnline` INTEGER NOT NULL, PRIMARY KEY(`id`))")
        db.execSQL("CREATE TABLE IF NOT EXISTS `mood_entries` (`id` TEXT NOT NULL, `userId` TEXT NOT NULL, `dateString` TEXT NOT NULL, `moodType` TEXT NOT NULL, `note` TEXT NOT NULL, `timestamp` INTEGER NOT NULL, PRIMARY KEY(`id`))")
        db.execSQL("CREATE TABLE IF NOT EXISTS `sleep_entries` (`id` TEXT NOT NULL, `userId` TEXT NOT NULL, `dateString` TEXT NOT NULL, `dayOfWeek` TEXT NOT NULL, `totalHours` REAL NOT NULL, `bedtime` TEXT NOT NULL, `wakeUpTime` TEXT NOT NULL, `quality` TEXT NOT NULL, `timestamp` INTEGER NOT NULL, PRIMARY KEY(`id`))")
        db.execSQL("CREATE TABLE IF NOT EXISTS `assessment_results` (`id` TEXT NOT NULL, `userId` TEXT NOT NULL, `assessmentCode` TEXT NOT NULL, `score` INTEGER NOT NULL, `severityLevel` TEXT NOT NULL, `interpretation` TEXT NOT NULL, `previousScoreDifference` INTEGER, `completedAt` INTEGER NOT NULL, `dateDisplay` TEXT NOT NULL, PRIMARY KEY(`id`))")
        db.execSQL("CREATE TABLE IF NOT EXISTS `appointments` (`id` TEXT NOT NULL, `userId` TEXT NOT NULL, `userName` TEXT NOT NULL, `professionalId` TEXT NOT NULL, `professionalName` TEXT NOT NULL, `professionalTitle` TEXT NOT NULL, `dateString` TEXT NOT NULL, `timeSlot` TEXT NOT NULL, `type` TEXT NOT NULL, `status` TEXT NOT NULL, `notes` TEXT NOT NULL, `meetLink` TEXT NOT NULL, PRIMARY KEY(`id`))")
        db.execSQL("CREATE TABLE IF NOT EXISTS `conversations` (`id` TEXT NOT NULL, `userId` TEXT NOT NULL, `userName` TEXT NOT NULL, `professionalId` TEXT NOT NULL, `professionalName` TEXT NOT NULL, `professionalTitle` TEXT NOT NULL, `lastMessage` TEXT NOT NULL, `timestampFormatted` TEXT NOT NULL, `unreadCount` INTEGER NOT NULL, PRIMARY KEY(`id`))")
        db.execSQL("CREATE TABLE IF NOT EXISTS `messages` (`id` TEXT NOT NULL, `conversationId` TEXT NOT NULL, `senderId` TEXT NOT NULL, `senderName` TEXT NOT NULL, `text` TEXT NOT NULL, `timestamp` INTEGER NOT NULL, `timeFormatted` TEXT NOT NULL, `isFromMe` INTEGER NOT NULL, `attachmentName` TEXT, `attachmentSize` TEXT, PRIMARY KEY(`id`))")
        db.execSQL("CREATE TABLE IF NOT EXISTS `session_notes` (`id` TEXT NOT NULL, `patientId` TEXT NOT NULL, `patientName` TEXT NOT NULL, `patientAge` INTEGER NOT NULL, `professionalId` TEXT NOT NULL, `dateDisplay` TEXT NOT NULL, `timeDisplay` TEXT NOT NULL, `type` TEXT NOT NULL, `subjective` TEXT NOT NULL, `objective` TEXT NOT NULL, `assessment` TEXT NOT NULL, `plan` TEXT NOT NULL, `keyThemesJson` TEXT NOT NULL, `isDraft` INTEGER NOT NULL, PRIMARY KEY(`id`))")
        db.execSQL("CREATE TABLE IF NOT EXISTS `support_plans` (`id` TEXT NOT NULL, `patientId` TEXT NOT NULL, `patientName` TEXT NOT NULL, `goalsJson` TEXT NOT NULL, `interventionsJson` TEXT NOT NULL, `nextReviewDate` TEXT NOT NULL, `additionalNotes` TEXT NOT NULL, PRIMARY KEY(`id`))")
        db.execSQL("CREATE TABLE IF NOT EXISTS `notifications` (`id` TEXT NOT NULL, `userId` TEXT NOT NULL, `title` TEXT NOT NULL, `message` TEXT NOT NULL, `timeFormatted` TEXT NOT NULL, `isRead` INTEGER NOT NULL, PRIMARY KEY(`id`))")
        db.execSQL("CREATE TABLE IF NOT EXISTS `reports` (`id` TEXT NOT NULL, `patientId` TEXT NOT NULL, `patientName` TEXT NOT NULL, `title` TEXT NOT NULL, `dateDisplay` TEXT NOT NULL, `summary` TEXT NOT NULL, `tagsJson` TEXT NOT NULL, PRIMARY KEY(`id`))")
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)")
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '55dbaf1feb12a27284f156174d9e2ca5')")
      }

      public override fun dropAllTables(db: SupportSQLiteDatabase) {
        db.execSQL("DROP TABLE IF EXISTS `users`")
        db.execSQL("DROP TABLE IF EXISTS `mood_entries`")
        db.execSQL("DROP TABLE IF EXISTS `sleep_entries`")
        db.execSQL("DROP TABLE IF EXISTS `assessment_results`")
        db.execSQL("DROP TABLE IF EXISTS `appointments`")
        db.execSQL("DROP TABLE IF EXISTS `conversations`")
        db.execSQL("DROP TABLE IF EXISTS `messages`")
        db.execSQL("DROP TABLE IF EXISTS `session_notes`")
        db.execSQL("DROP TABLE IF EXISTS `support_plans`")
        db.execSQL("DROP TABLE IF EXISTS `notifications`")
        db.execSQL("DROP TABLE IF EXISTS `reports`")
        val _callbacks: List<RoomDatabase.Callback>? = mCallbacks
        if (_callbacks != null) {
          for (_callback: RoomDatabase.Callback in _callbacks) {
            _callback.onDestructiveMigration(db)
          }
        }
      }

      public override fun onCreate(db: SupportSQLiteDatabase) {
        val _callbacks: List<RoomDatabase.Callback>? = mCallbacks
        if (_callbacks != null) {
          for (_callback: RoomDatabase.Callback in _callbacks) {
            _callback.onCreate(db)
          }
        }
      }

      public override fun onOpen(db: SupportSQLiteDatabase) {
        mDatabase = db
        internalInitInvalidationTracker(db)
        val _callbacks: List<RoomDatabase.Callback>? = mCallbacks
        if (_callbacks != null) {
          for (_callback: RoomDatabase.Callback in _callbacks) {
            _callback.onOpen(db)
          }
        }
      }

      public override fun onPreMigrate(db: SupportSQLiteDatabase) {
        dropFtsSyncTriggers(db)
      }

      public override fun onPostMigrate(db: SupportSQLiteDatabase) {
      }

      public override fun onValidateSchema(db: SupportSQLiteDatabase):
          RoomOpenHelper.ValidationResult {
        val _columnsUsers: HashMap<String, TableInfo.Column> = HashMap<String, TableInfo.Column>(21)
        _columnsUsers.put("id", TableInfo.Column("id", "TEXT", true, 1, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsUsers.put("fullName", TableInfo.Column("fullName", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsUsers.put("email", TableInfo.Column("email", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsUsers.put("phone", TableInfo.Column("phone", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsUsers.put("role", TableInfo.Column("role", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsUsers.put("age", TableInfo.Column("age", "INTEGER", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsUsers.put("gender", TableInfo.Column("gender", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsUsers.put("occupation", TableInfo.Column("occupation", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsUsers.put("location", TableInfo.Column("location", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsUsers.put("avatarUrl", TableInfo.Column("avatarUrl", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsUsers.put("isActive", TableInfo.Column("isActive", "INTEGER", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsUsers.put("qualification", TableInfo.Column("qualification", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsUsers.put("specialization", TableInfo.Column("specialization", "TEXT", true, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        _columnsUsers.put("experienceYears", TableInfo.Column("experienceYears", "INTEGER", true, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        _columnsUsers.put("registrationNumber", TableInfo.Column("registrationNumber", "TEXT", true,
            0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsUsers.put("bio", TableInfo.Column("bio", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsUsers.put("rating", TableInfo.Column("rating", "REAL", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsUsers.put("reviewCount", TableInfo.Column("reviewCount", "INTEGER", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsUsers.put("consultationFee", TableInfo.Column("consultationFee", "TEXT", true, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        _columnsUsers.put("verificationStatus", TableInfo.Column("verificationStatus", "TEXT", true,
            0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsUsers.put("isOnline", TableInfo.Column("isOnline", "INTEGER", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysUsers: HashSet<TableInfo.ForeignKey> = HashSet<TableInfo.ForeignKey>(0)
        val _indicesUsers: HashSet<TableInfo.Index> = HashSet<TableInfo.Index>(0)
        val _infoUsers: TableInfo = TableInfo("users", _columnsUsers, _foreignKeysUsers,
            _indicesUsers)
        val _existingUsers: TableInfo = read(db, "users")
        if (!_infoUsers.equals(_existingUsers)) {
          return RoomOpenHelper.ValidationResult(false, """
              |users(com.neurova.data.local.entity.UserEntity).
              | Expected:
              |""".trimMargin() + _infoUsers + """
              |
              | Found:
              |""".trimMargin() + _existingUsers)
        }
        val _columnsMoodEntries: HashMap<String, TableInfo.Column> =
            HashMap<String, TableInfo.Column>(6)
        _columnsMoodEntries.put("id", TableInfo.Column("id", "TEXT", true, 1, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsMoodEntries.put("userId", TableInfo.Column("userId", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsMoodEntries.put("dateString", TableInfo.Column("dateString", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsMoodEntries.put("moodType", TableInfo.Column("moodType", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsMoodEntries.put("note", TableInfo.Column("note", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsMoodEntries.put("timestamp", TableInfo.Column("timestamp", "INTEGER", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysMoodEntries: HashSet<TableInfo.ForeignKey> =
            HashSet<TableInfo.ForeignKey>(0)
        val _indicesMoodEntries: HashSet<TableInfo.Index> = HashSet<TableInfo.Index>(0)
        val _infoMoodEntries: TableInfo = TableInfo("mood_entries", _columnsMoodEntries,
            _foreignKeysMoodEntries, _indicesMoodEntries)
        val _existingMoodEntries: TableInfo = read(db, "mood_entries")
        if (!_infoMoodEntries.equals(_existingMoodEntries)) {
          return RoomOpenHelper.ValidationResult(false, """
              |mood_entries(com.neurova.data.local.entity.MoodEntity).
              | Expected:
              |""".trimMargin() + _infoMoodEntries + """
              |
              | Found:
              |""".trimMargin() + _existingMoodEntries)
        }
        val _columnsSleepEntries: HashMap<String, TableInfo.Column> =
            HashMap<String, TableInfo.Column>(9)
        _columnsSleepEntries.put("id", TableInfo.Column("id", "TEXT", true, 1, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsSleepEntries.put("userId", TableInfo.Column("userId", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsSleepEntries.put("dateString", TableInfo.Column("dateString", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsSleepEntries.put("dayOfWeek", TableInfo.Column("dayOfWeek", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsSleepEntries.put("totalHours", TableInfo.Column("totalHours", "REAL", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsSleepEntries.put("bedtime", TableInfo.Column("bedtime", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsSleepEntries.put("wakeUpTime", TableInfo.Column("wakeUpTime", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsSleepEntries.put("quality", TableInfo.Column("quality", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsSleepEntries.put("timestamp", TableInfo.Column("timestamp", "INTEGER", true, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysSleepEntries: HashSet<TableInfo.ForeignKey> =
            HashSet<TableInfo.ForeignKey>(0)
        val _indicesSleepEntries: HashSet<TableInfo.Index> = HashSet<TableInfo.Index>(0)
        val _infoSleepEntries: TableInfo = TableInfo("sleep_entries", _columnsSleepEntries,
            _foreignKeysSleepEntries, _indicesSleepEntries)
        val _existingSleepEntries: TableInfo = read(db, "sleep_entries")
        if (!_infoSleepEntries.equals(_existingSleepEntries)) {
          return RoomOpenHelper.ValidationResult(false, """
              |sleep_entries(com.neurova.data.local.entity.SleepEntity).
              | Expected:
              |""".trimMargin() + _infoSleepEntries + """
              |
              | Found:
              |""".trimMargin() + _existingSleepEntries)
        }
        val _columnsAssessmentResults: HashMap<String, TableInfo.Column> =
            HashMap<String, TableInfo.Column>(9)
        _columnsAssessmentResults.put("id", TableInfo.Column("id", "TEXT", true, 1, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsAssessmentResults.put("userId", TableInfo.Column("userId", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsAssessmentResults.put("assessmentCode", TableInfo.Column("assessmentCode", "TEXT",
            true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAssessmentResults.put("score", TableInfo.Column("score", "INTEGER", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsAssessmentResults.put("severityLevel", TableInfo.Column("severityLevel", "TEXT",
            true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAssessmentResults.put("interpretation", TableInfo.Column("interpretation", "TEXT",
            true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAssessmentResults.put("previousScoreDifference",
            TableInfo.Column("previousScoreDifference", "INTEGER", false, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsAssessmentResults.put("completedAt", TableInfo.Column("completedAt", "INTEGER",
            true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAssessmentResults.put("dateDisplay", TableInfo.Column("dateDisplay", "TEXT", true,
            0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysAssessmentResults: HashSet<TableInfo.ForeignKey> =
            HashSet<TableInfo.ForeignKey>(0)
        val _indicesAssessmentResults: HashSet<TableInfo.Index> = HashSet<TableInfo.Index>(0)
        val _infoAssessmentResults: TableInfo = TableInfo("assessment_results",
            _columnsAssessmentResults, _foreignKeysAssessmentResults, _indicesAssessmentResults)
        val _existingAssessmentResults: TableInfo = read(db, "assessment_results")
        if (!_infoAssessmentResults.equals(_existingAssessmentResults)) {
          return RoomOpenHelper.ValidationResult(false, """
              |assessment_results(com.neurova.data.local.entity.AssessmentResultEntity).
              | Expected:
              |""".trimMargin() + _infoAssessmentResults + """
              |
              | Found:
              |""".trimMargin() + _existingAssessmentResults)
        }
        val _columnsAppointments: HashMap<String, TableInfo.Column> =
            HashMap<String, TableInfo.Column>(12)
        _columnsAppointments.put("id", TableInfo.Column("id", "TEXT", true, 1, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsAppointments.put("userId", TableInfo.Column("userId", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsAppointments.put("userName", TableInfo.Column("userName", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsAppointments.put("professionalId", TableInfo.Column("professionalId", "TEXT", true,
            0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAppointments.put("professionalName", TableInfo.Column("professionalName", "TEXT",
            true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAppointments.put("professionalTitle", TableInfo.Column("professionalTitle", "TEXT",
            true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAppointments.put("dateString", TableInfo.Column("dateString", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsAppointments.put("timeSlot", TableInfo.Column("timeSlot", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsAppointments.put("type", TableInfo.Column("type", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsAppointments.put("status", TableInfo.Column("status", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsAppointments.put("notes", TableInfo.Column("notes", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsAppointments.put("meetLink", TableInfo.Column("meetLink", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysAppointments: HashSet<TableInfo.ForeignKey> =
            HashSet<TableInfo.ForeignKey>(0)
        val _indicesAppointments: HashSet<TableInfo.Index> = HashSet<TableInfo.Index>(0)
        val _infoAppointments: TableInfo = TableInfo("appointments", _columnsAppointments,
            _foreignKeysAppointments, _indicesAppointments)
        val _existingAppointments: TableInfo = read(db, "appointments")
        if (!_infoAppointments.equals(_existingAppointments)) {
          return RoomOpenHelper.ValidationResult(false, """
              |appointments(com.neurova.data.local.entity.AppointmentEntity).
              | Expected:
              |""".trimMargin() + _infoAppointments + """
              |
              | Found:
              |""".trimMargin() + _existingAppointments)
        }
        val _columnsConversations: HashMap<String, TableInfo.Column> =
            HashMap<String, TableInfo.Column>(9)
        _columnsConversations.put("id", TableInfo.Column("id", "TEXT", true, 1, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsConversations.put("userId", TableInfo.Column("userId", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsConversations.put("userName", TableInfo.Column("userName", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsConversations.put("professionalId", TableInfo.Column("professionalId", "TEXT", true,
            0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsConversations.put("professionalName", TableInfo.Column("professionalName", "TEXT",
            true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsConversations.put("professionalTitle", TableInfo.Column("professionalTitle", "TEXT",
            true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsConversations.put("lastMessage", TableInfo.Column("lastMessage", "TEXT", true, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        _columnsConversations.put("timestampFormatted", TableInfo.Column("timestampFormatted",
            "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsConversations.put("unreadCount", TableInfo.Column("unreadCount", "INTEGER", true, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysConversations: HashSet<TableInfo.ForeignKey> =
            HashSet<TableInfo.ForeignKey>(0)
        val _indicesConversations: HashSet<TableInfo.Index> = HashSet<TableInfo.Index>(0)
        val _infoConversations: TableInfo = TableInfo("conversations", _columnsConversations,
            _foreignKeysConversations, _indicesConversations)
        val _existingConversations: TableInfo = read(db, "conversations")
        if (!_infoConversations.equals(_existingConversations)) {
          return RoomOpenHelper.ValidationResult(false, """
              |conversations(com.neurova.data.local.entity.ConversationEntity).
              | Expected:
              |""".trimMargin() + _infoConversations + """
              |
              | Found:
              |""".trimMargin() + _existingConversations)
        }
        val _columnsMessages: HashMap<String, TableInfo.Column> =
            HashMap<String, TableInfo.Column>(10)
        _columnsMessages.put("id", TableInfo.Column("id", "TEXT", true, 1, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsMessages.put("conversationId", TableInfo.Column("conversationId", "TEXT", true, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        _columnsMessages.put("senderId", TableInfo.Column("senderId", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsMessages.put("senderName", TableInfo.Column("senderName", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsMessages.put("text", TableInfo.Column("text", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsMessages.put("timestamp", TableInfo.Column("timestamp", "INTEGER", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsMessages.put("timeFormatted", TableInfo.Column("timeFormatted", "TEXT", true, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        _columnsMessages.put("isFromMe", TableInfo.Column("isFromMe", "INTEGER", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsMessages.put("attachmentName", TableInfo.Column("attachmentName", "TEXT", false, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        _columnsMessages.put("attachmentSize", TableInfo.Column("attachmentSize", "TEXT", false, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysMessages: HashSet<TableInfo.ForeignKey> = HashSet<TableInfo.ForeignKey>(0)
        val _indicesMessages: HashSet<TableInfo.Index> = HashSet<TableInfo.Index>(0)
        val _infoMessages: TableInfo = TableInfo("messages", _columnsMessages, _foreignKeysMessages,
            _indicesMessages)
        val _existingMessages: TableInfo = read(db, "messages")
        if (!_infoMessages.equals(_existingMessages)) {
          return RoomOpenHelper.ValidationResult(false, """
              |messages(com.neurova.data.local.entity.MessageEntity).
              | Expected:
              |""".trimMargin() + _infoMessages + """
              |
              | Found:
              |""".trimMargin() + _existingMessages)
        }
        val _columnsSessionNotes: HashMap<String, TableInfo.Column> =
            HashMap<String, TableInfo.Column>(14)
        _columnsSessionNotes.put("id", TableInfo.Column("id", "TEXT", true, 1, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsSessionNotes.put("patientId", TableInfo.Column("patientId", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsSessionNotes.put("patientName", TableInfo.Column("patientName", "TEXT", true, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSessionNotes.put("patientAge", TableInfo.Column("patientAge", "INTEGER", true, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSessionNotes.put("professionalId", TableInfo.Column("professionalId", "TEXT", true,
            0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSessionNotes.put("dateDisplay", TableInfo.Column("dateDisplay", "TEXT", true, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSessionNotes.put("timeDisplay", TableInfo.Column("timeDisplay", "TEXT", true, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSessionNotes.put("type", TableInfo.Column("type", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsSessionNotes.put("subjective", TableInfo.Column("subjective", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsSessionNotes.put("objective", TableInfo.Column("objective", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsSessionNotes.put("assessment", TableInfo.Column("assessment", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsSessionNotes.put("plan", TableInfo.Column("plan", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsSessionNotes.put("keyThemesJson", TableInfo.Column("keyThemesJson", "TEXT", true, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSessionNotes.put("isDraft", TableInfo.Column("isDraft", "INTEGER", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysSessionNotes: HashSet<TableInfo.ForeignKey> =
            HashSet<TableInfo.ForeignKey>(0)
        val _indicesSessionNotes: HashSet<TableInfo.Index> = HashSet<TableInfo.Index>(0)
        val _infoSessionNotes: TableInfo = TableInfo("session_notes", _columnsSessionNotes,
            _foreignKeysSessionNotes, _indicesSessionNotes)
        val _existingSessionNotes: TableInfo = read(db, "session_notes")
        if (!_infoSessionNotes.equals(_existingSessionNotes)) {
          return RoomOpenHelper.ValidationResult(false, """
              |session_notes(com.neurova.data.local.entity.SessionNoteEntity).
              | Expected:
              |""".trimMargin() + _infoSessionNotes + """
              |
              | Found:
              |""".trimMargin() + _existingSessionNotes)
        }
        val _columnsSupportPlans: HashMap<String, TableInfo.Column> =
            HashMap<String, TableInfo.Column>(7)
        _columnsSupportPlans.put("id", TableInfo.Column("id", "TEXT", true, 1, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsSupportPlans.put("patientId", TableInfo.Column("patientId", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsSupportPlans.put("patientName", TableInfo.Column("patientName", "TEXT", true, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSupportPlans.put("goalsJson", TableInfo.Column("goalsJson", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsSupportPlans.put("interventionsJson", TableInfo.Column("interventionsJson", "TEXT",
            true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSupportPlans.put("nextReviewDate", TableInfo.Column("nextReviewDate", "TEXT", true,
            0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSupportPlans.put("additionalNotes", TableInfo.Column("additionalNotes", "TEXT",
            true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysSupportPlans: HashSet<TableInfo.ForeignKey> =
            HashSet<TableInfo.ForeignKey>(0)
        val _indicesSupportPlans: HashSet<TableInfo.Index> = HashSet<TableInfo.Index>(0)
        val _infoSupportPlans: TableInfo = TableInfo("support_plans", _columnsSupportPlans,
            _foreignKeysSupportPlans, _indicesSupportPlans)
        val _existingSupportPlans: TableInfo = read(db, "support_plans")
        if (!_infoSupportPlans.equals(_existingSupportPlans)) {
          return RoomOpenHelper.ValidationResult(false, """
              |support_plans(com.neurova.data.local.entity.SupportPlanEntity).
              | Expected:
              |""".trimMargin() + _infoSupportPlans + """
              |
              | Found:
              |""".trimMargin() + _existingSupportPlans)
        }
        val _columnsNotifications: HashMap<String, TableInfo.Column> =
            HashMap<String, TableInfo.Column>(6)
        _columnsNotifications.put("id", TableInfo.Column("id", "TEXT", true, 1, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsNotifications.put("userId", TableInfo.Column("userId", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsNotifications.put("title", TableInfo.Column("title", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsNotifications.put("message", TableInfo.Column("message", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsNotifications.put("timeFormatted", TableInfo.Column("timeFormatted", "TEXT", true,
            0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsNotifications.put("isRead", TableInfo.Column("isRead", "INTEGER", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysNotifications: HashSet<TableInfo.ForeignKey> =
            HashSet<TableInfo.ForeignKey>(0)
        val _indicesNotifications: HashSet<TableInfo.Index> = HashSet<TableInfo.Index>(0)
        val _infoNotifications: TableInfo = TableInfo("notifications", _columnsNotifications,
            _foreignKeysNotifications, _indicesNotifications)
        val _existingNotifications: TableInfo = read(db, "notifications")
        if (!_infoNotifications.equals(_existingNotifications)) {
          return RoomOpenHelper.ValidationResult(false, """
              |notifications(com.neurova.data.local.entity.NotificationEntity).
              | Expected:
              |""".trimMargin() + _infoNotifications + """
              |
              | Found:
              |""".trimMargin() + _existingNotifications)
        }
        val _columnsReports: HashMap<String, TableInfo.Column> =
            HashMap<String, TableInfo.Column>(7)
        _columnsReports.put("id", TableInfo.Column("id", "TEXT", true, 1, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsReports.put("patientId", TableInfo.Column("patientId", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsReports.put("patientName", TableInfo.Column("patientName", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsReports.put("title", TableInfo.Column("title", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsReports.put("dateDisplay", TableInfo.Column("dateDisplay", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsReports.put("summary", TableInfo.Column("summary", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsReports.put("tagsJson", TableInfo.Column("tagsJson", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysReports: HashSet<TableInfo.ForeignKey> = HashSet<TableInfo.ForeignKey>(0)
        val _indicesReports: HashSet<TableInfo.Index> = HashSet<TableInfo.Index>(0)
        val _infoReports: TableInfo = TableInfo("reports", _columnsReports, _foreignKeysReports,
            _indicesReports)
        val _existingReports: TableInfo = read(db, "reports")
        if (!_infoReports.equals(_existingReports)) {
          return RoomOpenHelper.ValidationResult(false, """
              |reports(com.neurova.data.local.entity.ReportEntity).
              | Expected:
              |""".trimMargin() + _infoReports + """
              |
              | Found:
              |""".trimMargin() + _existingReports)
        }
        return RoomOpenHelper.ValidationResult(true, null)
      }
    }, "55dbaf1feb12a27284f156174d9e2ca5", "eb3be3e1625c272daab83256bd31ad1c")
    val _sqliteConfig: SupportSQLiteOpenHelper.Configuration =
        SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build()
    val _helper: SupportSQLiteOpenHelper = config.sqliteOpenHelperFactory.create(_sqliteConfig)
    return _helper
  }

  protected override fun createInvalidationTracker(): InvalidationTracker {
    val _shadowTablesMap: HashMap<String, String> = HashMap<String, String>(0)
    val _viewTables: HashMap<String, Set<String>> = HashMap<String, Set<String>>(0)
    return InvalidationTracker(this, _shadowTablesMap, _viewTables,
        "users","mood_entries","sleep_entries","assessment_results","appointments","conversations","messages","session_notes","support_plans","notifications","reports")
  }

  public override fun clearAllTables() {
    super.assertNotMainThread()
    val _db: SupportSQLiteDatabase = super.openHelper.writableDatabase
    try {
      super.beginTransaction()
      _db.execSQL("DELETE FROM `users`")
      _db.execSQL("DELETE FROM `mood_entries`")
      _db.execSQL("DELETE FROM `sleep_entries`")
      _db.execSQL("DELETE FROM `assessment_results`")
      _db.execSQL("DELETE FROM `appointments`")
      _db.execSQL("DELETE FROM `conversations`")
      _db.execSQL("DELETE FROM `messages`")
      _db.execSQL("DELETE FROM `session_notes`")
      _db.execSQL("DELETE FROM `support_plans`")
      _db.execSQL("DELETE FROM `notifications`")
      _db.execSQL("DELETE FROM `reports`")
      super.setTransactionSuccessful()
    } finally {
      super.endTransaction()
      _db.query("PRAGMA wal_checkpoint(FULL)").close()
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM")
      }
    }
  }

  protected override fun getRequiredTypeConverters(): Map<Class<out Any>, List<Class<out Any>>> {
    val _typeConvertersMap: HashMap<Class<out Any>, List<Class<out Any>>> =
        HashMap<Class<out Any>, List<Class<out Any>>>()
    _typeConvertersMap.put(UserDao::class.java, UserDao_Impl.getRequiredConverters())
    _typeConvertersMap.put(MoodDao::class.java, MoodDao_Impl.getRequiredConverters())
    _typeConvertersMap.put(SleepDao::class.java, SleepDao_Impl.getRequiredConverters())
    _typeConvertersMap.put(AssessmentDao::class.java, AssessmentDao_Impl.getRequiredConverters())
    _typeConvertersMap.put(AppointmentDao::class.java, AppointmentDao_Impl.getRequiredConverters())
    _typeConvertersMap.put(ChatDao::class.java, ChatDao_Impl.getRequiredConverters())
    _typeConvertersMap.put(ClinicalDao::class.java, ClinicalDao_Impl.getRequiredConverters())
    return _typeConvertersMap
  }

  public override fun getRequiredAutoMigrationSpecs(): Set<Class<out AutoMigrationSpec>> {
    val _autoMigrationSpecsSet: HashSet<Class<out AutoMigrationSpec>> =
        HashSet<Class<out AutoMigrationSpec>>()
    return _autoMigrationSpecsSet
  }

  public override
      fun getAutoMigrations(autoMigrationSpecs: Map<Class<out AutoMigrationSpec>, AutoMigrationSpec>):
      List<Migration> {
    val _autoMigrations: MutableList<Migration> = ArrayList<Migration>()
    return _autoMigrations
  }

  public override fun userDao(): UserDao = _userDao.value

  public override fun moodDao(): MoodDao = _moodDao.value

  public override fun sleepDao(): SleepDao = _sleepDao.value

  public override fun assessmentDao(): AssessmentDao = _assessmentDao.value

  public override fun appointmentDao(): AppointmentDao = _appointmentDao.value

  public override fun chatDao(): ChatDao = _chatDao.value

  public override fun clinicalDao(): ClinicalDao = _clinicalDao.value
}
