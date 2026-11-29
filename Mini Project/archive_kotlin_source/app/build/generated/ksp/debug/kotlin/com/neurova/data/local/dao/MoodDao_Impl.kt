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
import com.neurova.`data`.local.entity.MoodEntity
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
public class MoodDao_Impl(
  __db: RoomDatabase,
) : MoodDao {
  private val __db: RoomDatabase

  private val __insertionAdapterOfMoodEntity: EntityInsertionAdapter<MoodEntity>
  init {
    this.__db = __db
    this.__insertionAdapterOfMoodEntity = object : EntityInsertionAdapter<MoodEntity>(__db) {
      protected override fun createQuery(): String =
          "INSERT OR REPLACE INTO `mood_entries` (`id`,`userId`,`dateString`,`moodType`,`note`,`timestamp`) VALUES (?,?,?,?,?,?)"

      protected override fun bind(statement: SupportSQLiteStatement, entity: MoodEntity) {
        statement.bindString(1, entity.id)
        statement.bindString(2, entity.userId)
        statement.bindString(3, entity.dateString)
        statement.bindString(4, entity.moodType)
        statement.bindString(5, entity.note)
        statement.bindLong(6, entity.timestamp)
      }
    }
  }

  public override suspend fun insertMood(mood: MoodEntity): Unit = CoroutinesRoom.execute(__db,
      true, object : Callable<Unit> {
    public override fun call() {
      __db.beginTransaction()
      try {
        __insertionAdapterOfMoodEntity.insert(mood)
        __db.setTransactionSuccessful()
      } finally {
        __db.endTransaction()
      }
    }
  })

  public override suspend fun insertMoods(moods: List<MoodEntity>): Unit =
      CoroutinesRoom.execute(__db, true, object : Callable<Unit> {
    public override fun call() {
      __db.beginTransaction()
      try {
        __insertionAdapterOfMoodEntity.insert(moods)
        __db.setTransactionSuccessful()
      } finally {
        __db.endTransaction()
      }
    }
  })

  public override fun getMoodEntries(userId: String): Flow<List<MoodEntity>> {
    val _sql: String = "SELECT * FROM mood_entries WHERE userId = ? ORDER BY timestamp DESC"
    val _statement: RoomSQLiteQuery = acquire(_sql, 1)
    var _argIndex: Int = 1
    _statement.bindString(_argIndex, userId)
    return CoroutinesRoom.createFlow(__db, false, arrayOf("mood_entries"), object :
        Callable<List<MoodEntity>> {
      public override fun call(): List<MoodEntity> {
        val _cursor: Cursor = query(__db, _statement, false, null)
        try {
          val _cursorIndexOfId: Int = getColumnIndexOrThrow(_cursor, "id")
          val _cursorIndexOfUserId: Int = getColumnIndexOrThrow(_cursor, "userId")
          val _cursorIndexOfDateString: Int = getColumnIndexOrThrow(_cursor, "dateString")
          val _cursorIndexOfMoodType: Int = getColumnIndexOrThrow(_cursor, "moodType")
          val _cursorIndexOfNote: Int = getColumnIndexOrThrow(_cursor, "note")
          val _cursorIndexOfTimestamp: Int = getColumnIndexOrThrow(_cursor, "timestamp")
          val _result: MutableList<MoodEntity> = ArrayList<MoodEntity>(_cursor.getCount())
          while (_cursor.moveToNext()) {
            val _item: MoodEntity
            val _tmpId: String
            _tmpId = _cursor.getString(_cursorIndexOfId)
            val _tmpUserId: String
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId)
            val _tmpDateString: String
            _tmpDateString = _cursor.getString(_cursorIndexOfDateString)
            val _tmpMoodType: String
            _tmpMoodType = _cursor.getString(_cursorIndexOfMoodType)
            val _tmpNote: String
            _tmpNote = _cursor.getString(_cursorIndexOfNote)
            val _tmpTimestamp: Long
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp)
            _item = MoodEntity(_tmpId,_tmpUserId,_tmpDateString,_tmpMoodType,_tmpNote,_tmpTimestamp)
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

  public override suspend fun getMoodForDate(userId: String, dateString: String): MoodEntity? {
    val _sql: String = "SELECT * FROM mood_entries WHERE userId = ? AND dateString = ? LIMIT 1"
    val _statement: RoomSQLiteQuery = acquire(_sql, 2)
    var _argIndex: Int = 1
    _statement.bindString(_argIndex, userId)
    _argIndex = 2
    _statement.bindString(_argIndex, dateString)
    val _cancellationSignal: CancellationSignal? = createCancellationSignal()
    return execute(__db, false, _cancellationSignal, object : Callable<MoodEntity?> {
      public override fun call(): MoodEntity? {
        val _cursor: Cursor = query(__db, _statement, false, null)
        try {
          val _cursorIndexOfId: Int = getColumnIndexOrThrow(_cursor, "id")
          val _cursorIndexOfUserId: Int = getColumnIndexOrThrow(_cursor, "userId")
          val _cursorIndexOfDateString: Int = getColumnIndexOrThrow(_cursor, "dateString")
          val _cursorIndexOfMoodType: Int = getColumnIndexOrThrow(_cursor, "moodType")
          val _cursorIndexOfNote: Int = getColumnIndexOrThrow(_cursor, "note")
          val _cursorIndexOfTimestamp: Int = getColumnIndexOrThrow(_cursor, "timestamp")
          val _result: MoodEntity?
          if (_cursor.moveToFirst()) {
            val _tmpId: String
            _tmpId = _cursor.getString(_cursorIndexOfId)
            val _tmpUserId: String
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId)
            val _tmpDateString: String
            _tmpDateString = _cursor.getString(_cursorIndexOfDateString)
            val _tmpMoodType: String
            _tmpMoodType = _cursor.getString(_cursorIndexOfMoodType)
            val _tmpNote: String
            _tmpNote = _cursor.getString(_cursorIndexOfNote)
            val _tmpTimestamp: Long
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp)
            _result =
                MoodEntity(_tmpId,_tmpUserId,_tmpDateString,_tmpMoodType,_tmpNote,_tmpTimestamp)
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
