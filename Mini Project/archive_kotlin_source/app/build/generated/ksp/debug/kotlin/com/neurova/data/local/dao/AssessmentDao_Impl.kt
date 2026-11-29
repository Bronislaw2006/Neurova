package com.neurova.`data`.local.dao

import android.database.Cursor
import android.os.CancellationSignal
import androidx.room.CoroutinesRoom
import androidx.room.CoroutinesRoom.Companion.execute
import androidx.room.EntityInsertionAdapter
import androidx.room.RoomDatabase
import androidx.room.RoomSQLiteQuery
import androidx.room.RoomSQLiteQuery.Companion.acquire
import androidx.room.util.createCancellationSignal
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.query
import androidx.sqlite.db.SupportSQLiteStatement
import com.neurova.`data`.local.entity.AssessmentResultEntity
import java.lang.Class
import java.util.ArrayList
import java.util.concurrent.Callable
import javax.`annotation`.processing.Generated
import kotlin.Int
import kotlin.Long
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlin.jvm.JvmStatic
import kotlinx.coroutines.flow.Flow

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION"])
public class AssessmentDao_Impl(
  __db: RoomDatabase,
) : AssessmentDao {
  private val __db: RoomDatabase

  private val __insertionAdapterOfAssessmentResultEntity:
      EntityInsertionAdapter<AssessmentResultEntity>
  init {
    this.__db = __db
    this.__insertionAdapterOfAssessmentResultEntity = object :
        EntityInsertionAdapter<AssessmentResultEntity>(__db) {
      protected override fun createQuery(): String =
          "INSERT OR REPLACE INTO `assessment_results` (`id`,`userId`,`assessmentCode`,`score`,`severityLevel`,`interpretation`,`previousScoreDifference`,`completedAt`,`dateDisplay`) VALUES (?,?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SupportSQLiteStatement,
          entity: AssessmentResultEntity) {
        statement.bindString(1, entity.id)
        statement.bindString(2, entity.userId)
        statement.bindString(3, entity.assessmentCode)
        statement.bindLong(4, entity.score.toLong())
        statement.bindString(5, entity.severityLevel)
        statement.bindString(6, entity.interpretation)
        val _tmpPreviousScoreDifference: Int? = entity.previousScoreDifference
        if (_tmpPreviousScoreDifference == null) {
          statement.bindNull(7)
        } else {
          statement.bindLong(7, _tmpPreviousScoreDifference.toLong())
        }
        statement.bindLong(8, entity.completedAt)
        statement.bindString(9, entity.dateDisplay)
      }
    }
  }

  public override suspend fun insertResult(result: AssessmentResultEntity): Unit =
      CoroutinesRoom.execute(__db, true, object : Callable<Unit> {
    public override fun call() {
      __db.beginTransaction()
      try {
        __insertionAdapterOfAssessmentResultEntity.insert(result)
        __db.setTransactionSuccessful()
      } finally {
        __db.endTransaction()
      }
    }
  })

  public override suspend fun insertResults(results: List<AssessmentResultEntity>): Unit =
      CoroutinesRoom.execute(__db, true, object : Callable<Unit> {
    public override fun call() {
      __db.beginTransaction()
      try {
        __insertionAdapterOfAssessmentResultEntity.insert(results)
        __db.setTransactionSuccessful()
      } finally {
        __db.endTransaction()
      }
    }
  })

  public override fun getResultsForUser(userId: String): Flow<List<AssessmentResultEntity>> {
    val _sql: String = "SELECT * FROM assessment_results WHERE userId = ? ORDER BY completedAt DESC"
    val _statement: RoomSQLiteQuery = acquire(_sql, 1)
    var _argIndex: Int = 1
    _statement.bindString(_argIndex, userId)
    return CoroutinesRoom.createFlow(__db, false, arrayOf("assessment_results"), object :
        Callable<List<AssessmentResultEntity>> {
      public override fun call(): List<AssessmentResultEntity> {
        val _cursor: Cursor = query(__db, _statement, false, null)
        try {
          val _cursorIndexOfId: Int = getColumnIndexOrThrow(_cursor, "id")
          val _cursorIndexOfUserId: Int = getColumnIndexOrThrow(_cursor, "userId")
          val _cursorIndexOfAssessmentCode: Int = getColumnIndexOrThrow(_cursor, "assessmentCode")
          val _cursorIndexOfScore: Int = getColumnIndexOrThrow(_cursor, "score")
          val _cursorIndexOfSeverityLevel: Int = getColumnIndexOrThrow(_cursor, "severityLevel")
          val _cursorIndexOfInterpretation: Int = getColumnIndexOrThrow(_cursor, "interpretation")
          val _cursorIndexOfPreviousScoreDifference: Int = getColumnIndexOrThrow(_cursor,
              "previousScoreDifference")
          val _cursorIndexOfCompletedAt: Int = getColumnIndexOrThrow(_cursor, "completedAt")
          val _cursorIndexOfDateDisplay: Int = getColumnIndexOrThrow(_cursor, "dateDisplay")
          val _result: MutableList<AssessmentResultEntity> =
              ArrayList<AssessmentResultEntity>(_cursor.getCount())
          while (_cursor.moveToNext()) {
            val _item: AssessmentResultEntity
            val _tmpId: String
            _tmpId = _cursor.getString(_cursorIndexOfId)
            val _tmpUserId: String
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId)
            val _tmpAssessmentCode: String
            _tmpAssessmentCode = _cursor.getString(_cursorIndexOfAssessmentCode)
            val _tmpScore: Int
            _tmpScore = _cursor.getInt(_cursorIndexOfScore)
            val _tmpSeverityLevel: String
            _tmpSeverityLevel = _cursor.getString(_cursorIndexOfSeverityLevel)
            val _tmpInterpretation: String
            _tmpInterpretation = _cursor.getString(_cursorIndexOfInterpretation)
            val _tmpPreviousScoreDifference: Int?
            if (_cursor.isNull(_cursorIndexOfPreviousScoreDifference)) {
              _tmpPreviousScoreDifference = null
            } else {
              _tmpPreviousScoreDifference = _cursor.getInt(_cursorIndexOfPreviousScoreDifference)
            }
            val _tmpCompletedAt: Long
            _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt)
            val _tmpDateDisplay: String
            _tmpDateDisplay = _cursor.getString(_cursorIndexOfDateDisplay)
            _item =
                AssessmentResultEntity(_tmpId,_tmpUserId,_tmpAssessmentCode,_tmpScore,_tmpSeverityLevel,_tmpInterpretation,_tmpPreviousScoreDifference,_tmpCompletedAt,_tmpDateDisplay)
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

  public override suspend fun getLatestResult(userId: String, code: String):
      AssessmentResultEntity? {
    val _sql: String =
        "SELECT * FROM assessment_results WHERE userId = ? AND assessmentCode = ? ORDER BY completedAt DESC LIMIT 1"
    val _statement: RoomSQLiteQuery = acquire(_sql, 2)
    var _argIndex: Int = 1
    _statement.bindString(_argIndex, userId)
    _argIndex = 2
    _statement.bindString(_argIndex, code)
    val _cancellationSignal: CancellationSignal? = createCancellationSignal()
    return execute(__db, false, _cancellationSignal, object : Callable<AssessmentResultEntity?> {
      public override fun call(): AssessmentResultEntity? {
        val _cursor: Cursor = query(__db, _statement, false, null)
        try {
          val _cursorIndexOfId: Int = getColumnIndexOrThrow(_cursor, "id")
          val _cursorIndexOfUserId: Int = getColumnIndexOrThrow(_cursor, "userId")
          val _cursorIndexOfAssessmentCode: Int = getColumnIndexOrThrow(_cursor, "assessmentCode")
          val _cursorIndexOfScore: Int = getColumnIndexOrThrow(_cursor, "score")
          val _cursorIndexOfSeverityLevel: Int = getColumnIndexOrThrow(_cursor, "severityLevel")
          val _cursorIndexOfInterpretation: Int = getColumnIndexOrThrow(_cursor, "interpretation")
          val _cursorIndexOfPreviousScoreDifference: Int = getColumnIndexOrThrow(_cursor,
              "previousScoreDifference")
          val _cursorIndexOfCompletedAt: Int = getColumnIndexOrThrow(_cursor, "completedAt")
          val _cursorIndexOfDateDisplay: Int = getColumnIndexOrThrow(_cursor, "dateDisplay")
          val _result: AssessmentResultEntity?
          if (_cursor.moveToFirst()) {
            val _tmpId: String
            _tmpId = _cursor.getString(_cursorIndexOfId)
            val _tmpUserId: String
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId)
            val _tmpAssessmentCode: String
            _tmpAssessmentCode = _cursor.getString(_cursorIndexOfAssessmentCode)
            val _tmpScore: Int
            _tmpScore = _cursor.getInt(_cursorIndexOfScore)
            val _tmpSeverityLevel: String
            _tmpSeverityLevel = _cursor.getString(_cursorIndexOfSeverityLevel)
            val _tmpInterpretation: String
            _tmpInterpretation = _cursor.getString(_cursorIndexOfInterpretation)
            val _tmpPreviousScoreDifference: Int?
            if (_cursor.isNull(_cursorIndexOfPreviousScoreDifference)) {
              _tmpPreviousScoreDifference = null
            } else {
              _tmpPreviousScoreDifference = _cursor.getInt(_cursorIndexOfPreviousScoreDifference)
            }
            val _tmpCompletedAt: Long
            _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt)
            val _tmpDateDisplay: String
            _tmpDateDisplay = _cursor.getString(_cursorIndexOfDateDisplay)
            _result =
                AssessmentResultEntity(_tmpId,_tmpUserId,_tmpAssessmentCode,_tmpScore,_tmpSeverityLevel,_tmpInterpretation,_tmpPreviousScoreDifference,_tmpCompletedAt,_tmpDateDisplay)
          } else {
            _result = null
          }
          return _result
        } finally {
          _cursor.close()
          _statement.release()
        }
      }
    })
  }

  public companion object {
    @JvmStatic
    public fun getRequiredConverters(): List<Class<*>> = emptyList()
  }
}
