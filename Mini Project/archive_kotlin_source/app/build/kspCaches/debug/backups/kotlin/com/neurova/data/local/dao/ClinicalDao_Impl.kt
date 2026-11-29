package com.neurova.`data`.local.dao

import android.database.Cursor
import androidx.room.CoroutinesRoom
import androidx.room.EntityInsertionAdapter
import androidx.room.RoomDatabase
import androidx.room.RoomSQLiteQuery
import androidx.room.RoomSQLiteQuery.Companion.acquire
import androidx.room.SharedSQLiteStatement
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.query
import androidx.sqlite.db.SupportSQLiteStatement
import com.neurova.`data`.local.entity.NotificationEntity
import com.neurova.`data`.local.entity.ReportEntity
import com.neurova.`data`.local.entity.SessionNoteEntity
import com.neurova.`data`.local.entity.SupportPlanEntity
import java.lang.Class
import java.util.ArrayList
import java.util.concurrent.Callable
import javax.`annotation`.processing.Generated
import kotlin.Boolean
import kotlin.Int
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlin.jvm.JvmStatic
import kotlinx.coroutines.flow.Flow

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION"])
public class ClinicalDao_Impl(
  __db: RoomDatabase,
) : ClinicalDao {
  private val __db: RoomDatabase

  private val __insertionAdapterOfSessionNoteEntity: EntityInsertionAdapter<SessionNoteEntity>

  private val __insertionAdapterOfSupportPlanEntity: EntityInsertionAdapter<SupportPlanEntity>

  private val __insertionAdapterOfReportEntity: EntityInsertionAdapter<ReportEntity>

  private val __insertionAdapterOfNotificationEntity: EntityInsertionAdapter<NotificationEntity>

  private val __preparedStmtOfMarkNotificationRead: SharedSQLiteStatement
  init {
    this.__db = __db
    this.__insertionAdapterOfSessionNoteEntity = object :
        EntityInsertionAdapter<SessionNoteEntity>(__db) {
      protected override fun createQuery(): String =
          "INSERT OR REPLACE INTO `session_notes` (`id`,`patientId`,`patientName`,`patientAge`,`professionalId`,`dateDisplay`,`timeDisplay`,`type`,`subjective`,`objective`,`assessment`,`plan`,`keyThemesJson`,`isDraft`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SupportSQLiteStatement, entity: SessionNoteEntity) {
        statement.bindString(1, entity.id)
        statement.bindString(2, entity.patientId)
        statement.bindString(3, entity.patientName)
        statement.bindLong(4, entity.patientAge.toLong())
        statement.bindString(5, entity.professionalId)
        statement.bindString(6, entity.dateDisplay)
        statement.bindString(7, entity.timeDisplay)
        statement.bindString(8, entity.type)
        statement.bindString(9, entity.subjective)
        statement.bindString(10, entity.objective)
        statement.bindString(11, entity.assessment)
        statement.bindString(12, entity.plan)
        statement.bindString(13, entity.keyThemesJson)
        val _tmp: Int = if (entity.isDraft) 1 else 0
        statement.bindLong(14, _tmp.toLong())
      }
    }
    this.__insertionAdapterOfSupportPlanEntity = object :
        EntityInsertionAdapter<SupportPlanEntity>(__db) {
      protected override fun createQuery(): String =
          "INSERT OR REPLACE INTO `support_plans` (`id`,`patientId`,`patientName`,`goalsJson`,`interventionsJson`,`nextReviewDate`,`additionalNotes`) VALUES (?,?,?,?,?,?,?)"

      protected override fun bind(statement: SupportSQLiteStatement, entity: SupportPlanEntity) {
        statement.bindString(1, entity.id)
        statement.bindString(2, entity.patientId)
        statement.bindString(3, entity.patientName)
        statement.bindString(4, entity.goalsJson)
        statement.bindString(5, entity.interventionsJson)
        statement.bindString(6, entity.nextReviewDate)
        statement.bindString(7, entity.additionalNotes)
      }
    }
    this.__insertionAdapterOfReportEntity = object : EntityInsertionAdapter<ReportEntity>(__db) {
      protected override fun createQuery(): String =
          "INSERT OR REPLACE INTO `reports` (`id`,`patientId`,`patientName`,`title`,`dateDisplay`,`summary`,`tagsJson`) VALUES (?,?,?,?,?,?,?)"

      protected override fun bind(statement: SupportSQLiteStatement, entity: ReportEntity) {
        statement.bindString(1, entity.id)
        statement.bindString(2, entity.patientId)
        statement.bindString(3, entity.patientName)
        statement.bindString(4, entity.title)
        statement.bindString(5, entity.dateDisplay)
        statement.bindString(6, entity.summary)
        statement.bindString(7, entity.tagsJson)
      }
    }
    this.__insertionAdapterOfNotificationEntity = object :
        EntityInsertionAdapter<NotificationEntity>(__db) {
      protected override fun createQuery(): String =
          "INSERT OR REPLACE INTO `notifications` (`id`,`userId`,`title`,`message`,`timeFormatted`,`isRead`) VALUES (?,?,?,?,?,?)"

      protected override fun bind(statement: SupportSQLiteStatement, entity: NotificationEntity) {
        statement.bindString(1, entity.id)
        statement.bindString(2, entity.userId)
        statement.bindString(3, entity.title)
        statement.bindString(4, entity.message)
        statement.bindString(5, entity.timeFormatted)
        val _tmp: Int = if (entity.isRead) 1 else 0
        statement.bindLong(6, _tmp.toLong())
      }
    }
    this.__preparedStmtOfMarkNotificationRead = object : SharedSQLiteStatement(__db) {
      public override fun createQuery(): String {
        val _query: String = "UPDATE notifications SET isRead = 1 WHERE id = ?"
        return _query
      }
    }
  }

  public override suspend fun insertSessionNote(note: SessionNoteEntity): Unit =
      CoroutinesRoom.execute(__db, true, object : Callable<Unit> {
    public override fun call() {
      __db.beginTransaction()
      try {
        __insertionAdapterOfSessionNoteEntity.insert(note)
        __db.setTransactionSuccessful()
      } finally {
        __db.endTransaction()
      }
    }
  })

  public override suspend fun insertSessionNotes(notes: List<SessionNoteEntity>): Unit =
      CoroutinesRoom.execute(__db, true, object : Callable<Unit> {
    public override fun call() {
      __db.beginTransaction()
      try {
        __insertionAdapterOfSessionNoteEntity.insert(notes)
        __db.setTransactionSuccessful()
      } finally {
        __db.endTransaction()
      }
    }
  })

  public override suspend fun insertSupportPlan(plan: SupportPlanEntity): Unit =
      CoroutinesRoom.execute(__db, true, object : Callable<Unit> {
    public override fun call() {
      __db.beginTransaction()
      try {
        __insertionAdapterOfSupportPlanEntity.insert(plan)
        __db.setTransactionSuccessful()
      } finally {
        __db.endTransaction()
      }
    }
  })

  public override suspend fun insertReports(reports: List<ReportEntity>): Unit =
      CoroutinesRoom.execute(__db, true, object : Callable<Unit> {
    public override fun call() {
      __db.beginTransaction()
      try {
        __insertionAdapterOfReportEntity.insert(reports)
        __db.setTransactionSuccessful()
      } finally {
        __db.endTransaction()
      }
    }
  })

  public override suspend fun insertNotification(notification: NotificationEntity): Unit =
      CoroutinesRoom.execute(__db, true, object : Callable<Unit> {
    public override fun call() {
      __db.beginTransaction()
      try {
        __insertionAdapterOfNotificationEntity.insert(notification)
        __db.setTransactionSuccessful()
      } finally {
        __db.endTransaction()
      }
    }
  })

  public override suspend fun insertNotifications(notifications: List<NotificationEntity>): Unit =
      CoroutinesRoom.execute(__db, true, object : Callable<Unit> {
    public override fun call() {
      __db.beginTransaction()
      try {
        __insertionAdapterOfNotificationEntity.insert(notifications)
        __db.setTransactionSuccessful()
      } finally {
        __db.endTransaction()
      }
    }
  })

  public override suspend fun markNotificationRead(id: String): Unit = CoroutinesRoom.execute(__db,
      true, object : Callable<Unit> {
    public override fun call() {
      val _stmt: SupportSQLiteStatement = __preparedStmtOfMarkNotificationRead.acquire()
      var _argIndex: Int = 1
      _stmt.bindString(_argIndex, id)
      try {
        __db.beginTransaction()
        try {
          _stmt.executeUpdateDelete()
          __db.setTransactionSuccessful()
        } finally {
          __db.endTransaction()
        }
      } finally {
        __preparedStmtOfMarkNotificationRead.release(_stmt)
      }
    }
  })

  public override fun getSessionNotes(patientId: String): Flow<List<SessionNoteEntity>> {
    val _sql: String = "SELECT * FROM session_notes WHERE patientId = ? ORDER BY dateDisplay DESC"
    val _statement: RoomSQLiteQuery = acquire(_sql, 1)
    var _argIndex: Int = 1
    _statement.bindString(_argIndex, patientId)
    return CoroutinesRoom.createFlow(__db, false, arrayOf("session_notes"), object :
        Callable<List<SessionNoteEntity>> {
      public override fun call(): List<SessionNoteEntity> {
        val _cursor: Cursor = query(__db, _statement, false, null)
        try {
          val _cursorIndexOfId: Int = getColumnIndexOrThrow(_cursor, "id")
          val _cursorIndexOfPatientId: Int = getColumnIndexOrThrow(_cursor, "patientId")
          val _cursorIndexOfPatientName: Int = getColumnIndexOrThrow(_cursor, "patientName")
          val _cursorIndexOfPatientAge: Int = getColumnIndexOrThrow(_cursor, "patientAge")
          val _cursorIndexOfProfessionalId: Int = getColumnIndexOrThrow(_cursor, "professionalId")
          val _cursorIndexOfDateDisplay: Int = getColumnIndexOrThrow(_cursor, "dateDisplay")
          val _cursorIndexOfTimeDisplay: Int = getColumnIndexOrThrow(_cursor, "timeDisplay")
          val _cursorIndexOfType: Int = getColumnIndexOrThrow(_cursor, "type")
          val _cursorIndexOfSubjective: Int = getColumnIndexOrThrow(_cursor, "subjective")
          val _cursorIndexOfObjective: Int = getColumnIndexOrThrow(_cursor, "objective")
          val _cursorIndexOfAssessment: Int = getColumnIndexOrThrow(_cursor, "assessment")
          val _cursorIndexOfPlan: Int = getColumnIndexOrThrow(_cursor, "plan")
          val _cursorIndexOfKeyThemesJson: Int = getColumnIndexOrThrow(_cursor, "keyThemesJson")
          val _cursorIndexOfIsDraft: Int = getColumnIndexOrThrow(_cursor, "isDraft")
          val _result: MutableList<SessionNoteEntity> =
              ArrayList<SessionNoteEntity>(_cursor.getCount())
          while (_cursor.moveToNext()) {
            val _item: SessionNoteEntity
            val _tmpId: String
            _tmpId = _cursor.getString(_cursorIndexOfId)
            val _tmpPatientId: String
            _tmpPatientId = _cursor.getString(_cursorIndexOfPatientId)
            val _tmpPatientName: String
            _tmpPatientName = _cursor.getString(_cursorIndexOfPatientName)
            val _tmpPatientAge: Int
            _tmpPatientAge = _cursor.getInt(_cursorIndexOfPatientAge)
            val _tmpProfessionalId: String
            _tmpProfessionalId = _cursor.getString(_cursorIndexOfProfessionalId)
            val _tmpDateDisplay: String
            _tmpDateDisplay = _cursor.getString(_cursorIndexOfDateDisplay)
            val _tmpTimeDisplay: String
            _tmpTimeDisplay = _cursor.getString(_cursorIndexOfTimeDisplay)
            val _tmpType: String
            _tmpType = _cursor.getString(_cursorIndexOfType)
            val _tmpSubjective: String
            _tmpSubjective = _cursor.getString(_cursorIndexOfSubjective)
            val _tmpObjective: String
            _tmpObjective = _cursor.getString(_cursorIndexOfObjective)
            val _tmpAssessment: String
            _tmpAssessment = _cursor.getString(_cursorIndexOfAssessment)
            val _tmpPlan: String
            _tmpPlan = _cursor.getString(_cursorIndexOfPlan)
            val _tmpKeyThemesJson: String
            _tmpKeyThemesJson = _cursor.getString(_cursorIndexOfKeyThemesJson)
            val _tmpIsDraft: Boolean
            val _tmp: Int
            _tmp = _cursor.getInt(_cursorIndexOfIsDraft)
            _tmpIsDraft = _tmp != 0
            _item =
                SessionNoteEntity(_tmpId,_tmpPatientId,_tmpPatientName,_tmpPatientAge,_tmpProfessionalId,_tmpDateDisplay,_tmpTimeDisplay,_tmpType,_tmpSubjective,_tmpObjective,_tmpAssessment,_tmpPlan,_tmpKeyThemesJson,_tmpIsDraft)
            _result.add(_item)
          }
          return _result
        } finally {
          _cursor.close()
        }
      }

      protected fun finalize() {
        _statement.release()
      }
    })
  }

  public override fun getSupportPlan(patientId: String): Flow<SupportPlanEntity?> {
    val _sql: String = "SELECT * FROM support_plans WHERE patientId = ? LIMIT 1"
    val _statement: RoomSQLiteQuery = acquire(_sql, 1)
    var _argIndex: Int = 1
    _statement.bindString(_argIndex, patientId)
    return CoroutinesRoom.createFlow(__db, false, arrayOf("support_plans"), object :
        Callable<SupportPlanEntity?> {
      public override fun call(): SupportPlanEntity? {
        val _cursor: Cursor = query(__db, _statement, false, null)
        try {
          val _cursorIndexOfId: Int = getColumnIndexOrThrow(_cursor, "id")
          val _cursorIndexOfPatientId: Int = getColumnIndexOrThrow(_cursor, "patientId")
          val _cursorIndexOfPatientName: Int = getColumnIndexOrThrow(_cursor, "patientName")
          val _cursorIndexOfGoalsJson: Int = getColumnIndexOrThrow(_cursor, "goalsJson")
          val _cursorIndexOfInterventionsJson: Int = getColumnIndexOrThrow(_cursor,
              "interventionsJson")
          val _cursorIndexOfNextReviewDate: Int = getColumnIndexOrThrow(_cursor, "nextReviewDate")
          val _cursorIndexOfAdditionalNotes: Int = getColumnIndexOrThrow(_cursor, "additionalNotes")
          val _result: SupportPlanEntity?
          if (_cursor.moveToFirst()) {
            val _tmpId: String
            _tmpId = _cursor.getString(_cursorIndexOfId)
            val _tmpPatientId: String
            _tmpPatientId = _cursor.getString(_cursorIndexOfPatientId)
            val _tmpPatientName: String
            _tmpPatientName = _cursor.getString(_cursorIndexOfPatientName)
            val _tmpGoalsJson: String
            _tmpGoalsJson = _cursor.getString(_cursorIndexOfGoalsJson)
            val _tmpInterventionsJson: String
            _tmpInterventionsJson = _cursor.getString(_cursorIndexOfInterventionsJson)
            val _tmpNextReviewDate: String
            _tmpNextReviewDate = _cursor.getString(_cursorIndexOfNextReviewDate)
            val _tmpAdditionalNotes: String
            _tmpAdditionalNotes = _cursor.getString(_cursorIndexOfAdditionalNotes)
            _result =
                SupportPlanEntity(_tmpId,_tmpPatientId,_tmpPatientName,_tmpGoalsJson,_tmpInterventionsJson,_tmpNextReviewDate,_tmpAdditionalNotes)
          } else {
            _result = null
          }
          return _result
        } finally {
          _cursor.close()
        }
      }

      protected fun finalize() {
        _statement.release()
      }
    })
  }

  public override fun getReports(patientId: String): Flow<List<ReportEntity>> {
    val _sql: String = "SELECT * FROM reports WHERE patientId = ?"
    val _statement: RoomSQLiteQuery = acquire(_sql, 1)
    var _argIndex: Int = 1
    _statement.bindString(_argIndex, patientId)
    return CoroutinesRoom.createFlow(__db, false, arrayOf("reports"), object :
        Callable<List<ReportEntity>> {
      public override fun call(): List<ReportEntity> {
        val _cursor: Cursor = query(__db, _statement, false, null)
        try {
          val _cursorIndexOfId: Int = getColumnIndexOrThrow(_cursor, "id")
          val _cursorIndexOfPatientId: Int = getColumnIndexOrThrow(_cursor, "patientId")
          val _cursorIndexOfPatientName: Int = getColumnIndexOrThrow(_cursor, "patientName")
          val _cursorIndexOfTitle: Int = getColumnIndexOrThrow(_cursor, "title")
          val _cursorIndexOfDateDisplay: Int = getColumnIndexOrThrow(_cursor, "dateDisplay")
          val _cursorIndexOfSummary: Int = getColumnIndexOrThrow(_cursor, "summary")
          val _cursorIndexOfTagsJson: Int = getColumnIndexOrThrow(_cursor, "tagsJson")
          val _result: MutableList<ReportEntity> = ArrayList<ReportEntity>(_cursor.getCount())
          while (_cursor.moveToNext()) {
            val _item: ReportEntity
            val _tmpId: String
            _tmpId = _cursor.getString(_cursorIndexOfId)
            val _tmpPatientId: String
            _tmpPatientId = _cursor.getString(_cursorIndexOfPatientId)
            val _tmpPatientName: String
            _tmpPatientName = _cursor.getString(_cursorIndexOfPatientName)
            val _tmpTitle: String
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle)
            val _tmpDateDisplay: String
            _tmpDateDisplay = _cursor.getString(_cursorIndexOfDateDisplay)
            val _tmpSummary: String
            _tmpSummary = _cursor.getString(_cursorIndexOfSummary)
            val _tmpTagsJson: String
            _tmpTagsJson = _cursor.getString(_cursorIndexOfTagsJson)
            _item =
                ReportEntity(_tmpId,_tmpPatientId,_tmpPatientName,_tmpTitle,_tmpDateDisplay,_tmpSummary,_tmpTagsJson)
            _result.add(_item)
          }
          return _result
        } finally {
          _cursor.close()
        }
      }

      protected fun finalize() {
        _statement.release()
      }
    })
  }

  public override fun getNotifications(userId: String): Flow<List<NotificationEntity>> {
    val _sql: String = "SELECT * FROM notifications WHERE userId = ? ORDER BY timeFormatted DESC"
    val _statement: RoomSQLiteQuery = acquire(_sql, 1)
    var _argIndex: Int = 1
    _statement.bindString(_argIndex, userId)
    return CoroutinesRoom.createFlow(__db, false, arrayOf("notifications"), object :
        Callable<List<NotificationEntity>> {
      public override fun call(): List<NotificationEntity> {
        val _cursor: Cursor = query(__db, _statement, false, null)
        try {
          val _cursorIndexOfId: Int = getColumnIndexOrThrow(_cursor, "id")
          val _cursorIndexOfUserId: Int = getColumnIndexOrThrow(_cursor, "userId")
          val _cursorIndexOfTitle: Int = getColumnIndexOrThrow(_cursor, "title")
          val _cursorIndexOfMessage: Int = getColumnIndexOrThrow(_cursor, "message")
          val _cursorIndexOfTimeFormatted: Int = getColumnIndexOrThrow(_cursor, "timeFormatted")
          val _cursorIndexOfIsRead: Int = getColumnIndexOrThrow(_cursor, "isRead")
          val _result: MutableList<NotificationEntity> =
              ArrayList<NotificationEntity>(_cursor.getCount())
          while (_cursor.moveToNext()) {
            val _item: NotificationEntity
            val _tmpId: String
            _tmpId = _cursor.getString(_cursorIndexOfId)
            val _tmpUserId: String
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId)
            val _tmpTitle: String
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle)
            val _tmpMessage: String
            _tmpMessage = _cursor.getString(_cursorIndexOfMessage)
            val _tmpTimeFormatted: String
            _tmpTimeFormatted = _cursor.getString(_cursorIndexOfTimeFormatted)
            val _tmpIsRead: Boolean
            val _tmp: Int
            _tmp = _cursor.getInt(_cursorIndexOfIsRead)
            _tmpIsRead = _tmp != 0
            _item =
                NotificationEntity(_tmpId,_tmpUserId,_tmpTitle,_tmpMessage,_tmpTimeFormatted,_tmpIsRead)
            _result.add(_item)
          }
          return _result
        } finally {
          _cursor.close()
        }
      }

      protected fun finalize() {
        _statement.release()
      }
    })
  }

  public companion object {
    @JvmStatic
    public fun getRequiredConverters(): List<Class<*>> = emptyList()
  }
}
