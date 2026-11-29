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
import com.neurova.`data`.local.entity.SleepEntity
import java.lang.Class
import java.util.ArrayList
import java.util.concurrent.Callable
import javax.`annotation`.processing.Generated
import kotlin.Float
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
public class SleepDao_Impl(
  __db: RoomDatabase,
) : SleepDao {
  private val __db: RoomDatabase

  private val __insertionAdapterOfSleepEntity: EntityInsertionAdapter<SleepEntity>
  init {
    this.__db = __db
    this.__insertionAdapterOfSleepEntity = object : EntityInsertionAdapter<SleepEntity>(__db) {
      protected override fun createQuery(): String =
          "INSERT OR REPLACE INTO `sleep_entries` (`id`,`userId`,`dateString`,`dayOfWeek`,`totalHours`,`bedtime`,`wakeUpTime`,`quality`,`timestamp`) VALUES (?,?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SupportSQLiteStatement, entity: SleepEntity) {
        statement.bindString(1, entity.id)
        statement.bindString(2, entity.userId)
        statement.bindString(3, entity.dateString)
        statement.bindString(4, entity.dayOfWeek)
        statement.bindDouble(5, entity.totalHours.toDouble())
        statement.bindString(6, entity.bedtime)
        statement.bindString(7, entity.wakeUpTime)
        statement.bindString(8, entity.quality)
        statement.bindLong(9, entity.timestamp)
      }
    }
  }

  public override suspend fun insertSleep(sleep: SleepEntity): Unit = CoroutinesRoom.execute(__db,
      true, object : Callable<Unit> {
    public override fun call() {
      __db.beginTransaction()
      try {
        __insertionAdapterOfSleepEntity.insert(sleep)
        __db.setTransactionSuccessful()
      } finally {
        __db.endTransaction()
      }
    }
  })

  public override suspend fun insertSleepList(list: List<SleepEntity>): Unit =
      CoroutinesRoom.execute(__db, true, object : Callable<Unit> {
    public override fun call() {
      __db.beginTransaction()
      try {
        __insertionAdapterOfSleepEntity.insert(list)
        __db.setTransactionSuccessful()
      } finally {
        __db.endTransaction()
      }
    }
  })

  public override fun getSleepEntries(userId: String): Flow<List<SleepEntity>> {
    val _sql: String = "SELECT * FROM sleep_entries WHERE userId = ? ORDER BY timestamp DESC"
    val _statement: RoomSQLiteQuery = acquire(_sql, 1)
    var _argIndex: Int = 1
    _statement.bindString(_argIndex, userId)
    return CoroutinesRoom.createFlow(__db, false, arrayOf("sleep_entries"), object :
        Callable<List<SleepEntity>> {
      public override fun call(): List<SleepEntity> {
        val _cursor: Cursor = query(__db, _statement, false, null)
        try {
          val _cursorIndexOfId: Int = getColumnIndexOrThrow(_cursor, "id")
          val _cursorIndexOfUserId: Int = getColumnIndexOrThrow(_cursor, "userId")
          val _cursorIndexOfDateString: Int = getColumnIndexOrThrow(_cursor, "dateString")
          val _cursorIndexOfDayOfWeek: Int = getColumnIndexOrThrow(_cursor, "dayOfWeek")
          val _cursorIndexOfTotalHours: Int = getColumnIndexOrThrow(_cursor, "totalHours")
          val _cursorIndexOfBedtime: Int = getColumnIndexOrThrow(_cursor, "bedtime")
          val _cursorIndexOfWakeUpTime: Int = getColumnIndexOrThrow(_cursor, "wakeUpTime")
          val _cursorIndexOfQuality: Int = getColumnIndexOrThrow(_cursor, "quality")
          val _cursorIndexOfTimestamp: Int = getColumnIndexOrThrow(_cursor, "timestamp")
          val _result: MutableList<SleepEntity> = ArrayList<SleepEntity>(_cursor.getCount())
          while (_cursor.moveToNext()) {
            val _item: SleepEntity
            val _tmpId: String
            _tmpId = _cursor.getString(_cursorIndexOfId)
            val _tmpUserId: String
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId)
            val _tmpDateString: String
            _tmpDateString = _cursor.getString(_cursorIndexOfDateString)
            val _tmpDayOfWeek: String
            _tmpDayOfWeek = _cursor.getString(_cursorIndexOfDayOfWeek)
            val _tmpTotalHours: Float
            _tmpTotalHours = _cursor.getFloat(_cursorIndexOfTotalHours)
            val _tmpBedtime: String
            _tmpBedtime = _cursor.getString(_cursorIndexOfBedtime)
            val _tmpWakeUpTime: String
            _tmpWakeUpTime = _cursor.getString(_cursorIndexOfWakeUpTime)
            val _tmpQuality: String
            _tmpQuality = _cursor.getString(_cursorIndexOfQuality)
            val _tmpTimestamp: Long
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp)
            _item =
                SleepEntity(_tmpId,_tmpUserId,_tmpDateString,_tmpDayOfWeek,_tmpTotalHours,_tmpBedtime,_tmpWakeUpTime,_tmpQuality,_tmpTimestamp)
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

  public override suspend fun getLatestSleep(userId: String): SleepEntity? {
    val _sql: String =
        "SELECT * FROM sleep_entries WHERE userId = ? ORDER BY timestamp DESC LIMIT 1"
    val _statement: RoomSQLiteQuery = acquire(_sql, 1)
    var _argIndex: Int = 1
    _statement.bindString(_argIndex, userId)
    val _cancellationSignal: CancellationSignal? = createCancellationSignal()
    return execute(__db, false, _cancellationSignal, object : Callable<SleepEntity?> {
      public override fun call(): SleepEntity? {
        val _cursor: Cursor = query(__db, _statement, false, null)
        try {
          val _cursorIndexOfId: Int = getColumnIndexOrThrow(_cursor, "id")
          val _cursorIndexOfUserId: Int = getColumnIndexOrThrow(_cursor, "userId")
          val _cursorIndexOfDateString: Int = getColumnIndexOrThrow(_cursor, "dateString")
          val _cursorIndexOfDayOfWeek: Int = getColumnIndexOrThrow(_cursor, "dayOfWeek")
          val _cursorIndexOfTotalHours: Int = getColumnIndexOrThrow(_cursor, "totalHours")
          val _cursorIndexOfBedtime: Int = getColumnIndexOrThrow(_cursor, "bedtime")
          val _cursorIndexOfWakeUpTime: Int = getColumnIndexOrThrow(_cursor, "wakeUpTime")
          val _cursorIndexOfQuality: Int = getColumnIndexOrThrow(_cursor, "quality")
          val _cursorIndexOfTimestamp: Int = getColumnIndexOrThrow(_cursor, "timestamp")
          val _result: SleepEntity?
          if (_cursor.moveToFirst()) {
            val _tmpId: String
            _tmpId = _cursor.getString(_cursorIndexOfId)
            val _tmpUserId: String
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId)
            val _tmpDateString: String
            _tmpDateString = _cursor.getString(_cursorIndexOfDateString)
            val _tmpDayOfWeek: String
            _tmpDayOfWeek = _cursor.getString(_cursorIndexOfDayOfWeek)
            val _tmpTotalHours: Float
            _tmpTotalHours = _cursor.getFloat(_cursorIndexOfTotalHours)
            val _tmpBedtime: String
            _tmpBedtime = _cursor.getString(_cursorIndexOfBedtime)
            val _tmpWakeUpTime: String
            _tmpWakeUpTime = _cursor.getString(_cursorIndexOfWakeUpTime)
            val _tmpQuality: String
            _tmpQuality = _cursor.getString(_cursorIndexOfQuality)
            val _tmpTimestamp: Long
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp)
            _result =
                SleepEntity(_tmpId,_tmpUserId,_tmpDateString,_tmpDayOfWeek,_tmpTotalHours,_tmpBedtime,_tmpWakeUpTime,_tmpQuality,_tmpTimestamp)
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
