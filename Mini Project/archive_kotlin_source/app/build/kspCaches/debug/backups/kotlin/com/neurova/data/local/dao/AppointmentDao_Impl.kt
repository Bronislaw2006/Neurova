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
import com.neurova.`data`.local.entity.AppointmentEntity
import java.lang.Class
import java.util.ArrayList
import java.util.concurrent.Callable
import javax.`annotation`.processing.Generated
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
public class AppointmentDao_Impl(
  __db: RoomDatabase,
) : AppointmentDao {
  private val __db: RoomDatabase

  private val __insertionAdapterOfAppointmentEntity: EntityInsertionAdapter<AppointmentEntity>

  private val __preparedStmtOfUpdateStatus: SharedSQLiteStatement

  private val __preparedStmtOfReschedule: SharedSQLiteStatement
  init {
    this.__db = __db
    this.__insertionAdapterOfAppointmentEntity = object :
        EntityInsertionAdapter<AppointmentEntity>(__db) {
      protected override fun createQuery(): String =
          "INSERT OR REPLACE INTO `appointments` (`id`,`userId`,`userName`,`professionalId`,`professionalName`,`professionalTitle`,`dateString`,`timeSlot`,`type`,`status`,`notes`,`meetLink`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SupportSQLiteStatement, entity: AppointmentEntity) {
        statement.bindString(1, entity.id)
        statement.bindString(2, entity.userId)
        statement.bindString(3, entity.userName)
        statement.bindString(4, entity.professionalId)
        statement.bindString(5, entity.professionalName)
        statement.bindString(6, entity.professionalTitle)
        statement.bindString(7, entity.dateString)
        statement.bindString(8, entity.timeSlot)
        statement.bindString(9, entity.type)
        statement.bindString(10, entity.status)
        statement.bindString(11, entity.notes)
        statement.bindString(12, entity.meetLink)
      }
    }
    this.__preparedStmtOfUpdateStatus = object : SharedSQLiteStatement(__db) {
      public override fun createQuery(): String {
        val _query: String = "UPDATE appointments SET status = ? WHERE id = ?"
        return _query
      }
    }
    this.__preparedStmtOfReschedule = object : SharedSQLiteStatement(__db) {
      public override fun createQuery(): String {
        val _query: String = "UPDATE appointments SET dateString = ?, timeSlot = ? WHERE id = ?"
        return _query
      }
    }
  }

  public override suspend fun insertAppointment(appointment: AppointmentEntity): Unit =
      CoroutinesRoom.execute(__db, true, object : Callable<Unit> {
    public override fun call() {
      __db.beginTransaction()
      try {
        __insertionAdapterOfAppointmentEntity.insert(appointment)
        __db.setTransactionSuccessful()
      } finally {
        __db.endTransaction()
      }
    }
  })

  public override suspend fun insertAppointments(appointments: List<AppointmentEntity>): Unit =
      CoroutinesRoom.execute(__db, true, object : Callable<Unit> {
    public override fun call() {
      __db.beginTransaction()
      try {
        __insertionAdapterOfAppointmentEntity.insert(appointments)
        __db.setTransactionSuccessful()
      } finally {
        __db.endTransaction()
      }
    }
  })

  public override suspend fun updateStatus(id: String, status: String): Unit =
      CoroutinesRoom.execute(__db, true, object : Callable<Unit> {
    public override fun call() {
      val _stmt: SupportSQLiteStatement = __preparedStmtOfUpdateStatus.acquire()
      var _argIndex: Int = 1
      _stmt.bindString(_argIndex, status)
      _argIndex = 2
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
        __preparedStmtOfUpdateStatus.release(_stmt)
      }
    }
  })

  public override suspend fun reschedule(
    id: String,
    newDate: String,
    newSlot: String,
  ): Unit = CoroutinesRoom.execute(__db, true, object : Callable<Unit> {
    public override fun call() {
      val _stmt: SupportSQLiteStatement = __preparedStmtOfReschedule.acquire()
      var _argIndex: Int = 1
      _stmt.bindString(_argIndex, newDate)
      _argIndex = 2
      _stmt.bindString(_argIndex, newSlot)
      _argIndex = 3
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
        __preparedStmtOfReschedule.release(_stmt)
      }
    }
  })

  public override fun getAppointmentsForUser(userId: String): Flow<List<AppointmentEntity>> {
    val _sql: String = "SELECT * FROM appointments WHERE userId = ? ORDER BY dateString ASC"
    val _statement: RoomSQLiteQuery = acquire(_sql, 1)
    var _argIndex: Int = 1
    _statement.bindString(_argIndex, userId)
    return CoroutinesRoom.createFlow(__db, false, arrayOf("appointments"), object :
        Callable<List<AppointmentEntity>> {
      public override fun call(): List<AppointmentEntity> {
        val _cursor: Cursor = query(__db, _statement, false, null)
        try {
          val _cursorIndexOfId: Int = getColumnIndexOrThrow(_cursor, "id")
          val _cursorIndexOfUserId: Int = getColumnIndexOrThrow(_cursor, "userId")
          val _cursorIndexOfUserName: Int = getColumnIndexOrThrow(_cursor, "userName")
          val _cursorIndexOfProfessionalId: Int = getColumnIndexOrThrow(_cursor, "professionalId")
          val _cursorIndexOfProfessionalName: Int = getColumnIndexOrThrow(_cursor,
              "professionalName")
          val _cursorIndexOfProfessionalTitle: Int = getColumnIndexOrThrow(_cursor,
              "professionalTitle")
          val _cursorIndexOfDateString: Int = getColumnIndexOrThrow(_cursor, "dateString")
          val _cursorIndexOfTimeSlot: Int = getColumnIndexOrThrow(_cursor, "timeSlot")
          val _cursorIndexOfType: Int = getColumnIndexOrThrow(_cursor, "type")
          val _cursorIndexOfStatus: Int = getColumnIndexOrThrow(_cursor, "status")
          val _cursorIndexOfNotes: Int = getColumnIndexOrThrow(_cursor, "notes")
          val _cursorIndexOfMeetLink: Int = getColumnIndexOrThrow(_cursor, "meetLink")
          val _result: MutableList<AppointmentEntity> =
              ArrayList<AppointmentEntity>(_cursor.getCount())
          while (_cursor.moveToNext()) {
            val _item: AppointmentEntity
            val _tmpId: String
            _tmpId = _cursor.getString(_cursorIndexOfId)
            val _tmpUserId: String
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId)
            val _tmpUserName: String
            _tmpUserName = _cursor.getString(_cursorIndexOfUserName)
            val _tmpProfessionalId: String
            _tmpProfessionalId = _cursor.getString(_cursorIndexOfProfessionalId)
            val _tmpProfessionalName: String
            _tmpProfessionalName = _cursor.getString(_cursorIndexOfProfessionalName)
            val _tmpProfessionalTitle: String
            _tmpProfessionalTitle = _cursor.getString(_cursorIndexOfProfessionalTitle)
            val _tmpDateString: String
            _tmpDateString = _cursor.getString(_cursorIndexOfDateString)
            val _tmpTimeSlot: String
            _tmpTimeSlot = _cursor.getString(_cursorIndexOfTimeSlot)
            val _tmpType: String
            _tmpType = _cursor.getString(_cursorIndexOfType)
            val _tmpStatus: String
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus)
            val _tmpNotes: String
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes)
            val _tmpMeetLink: String
            _tmpMeetLink = _cursor.getString(_cursorIndexOfMeetLink)
            _item =
                AppointmentEntity(_tmpId,_tmpUserId,_tmpUserName,_tmpProfessionalId,_tmpProfessionalName,_tmpProfessionalTitle,_tmpDateString,_tmpTimeSlot,_tmpType,_tmpStatus,_tmpNotes,_tmpMeetLink)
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

  public override fun getAppointmentsForProfessional(profId: String):
      Flow<List<AppointmentEntity>> {
    val _sql: String = "SELECT * FROM appointments WHERE professionalId = ? ORDER BY dateString ASC"
    val _statement: RoomSQLiteQuery = acquire(_sql, 1)
    var _argIndex: Int = 1
    _statement.bindString(_argIndex, profId)
    return CoroutinesRoom.createFlow(__db, false, arrayOf("appointments"), object :
        Callable<List<AppointmentEntity>> {
      public override fun call(): List<AppointmentEntity> {
        val _cursor: Cursor = query(__db, _statement, false, null)
        try {
          val _cursorIndexOfId: Int = getColumnIndexOrThrow(_cursor, "id")
          val _cursorIndexOfUserId: Int = getColumnIndexOrThrow(_cursor, "userId")
          val _cursorIndexOfUserName: Int = getColumnIndexOrThrow(_cursor, "userName")
          val _cursorIndexOfProfessionalId: Int = getColumnIndexOrThrow(_cursor, "professionalId")
          val _cursorIndexOfProfessionalName: Int = getColumnIndexOrThrow(_cursor,
              "professionalName")
          val _cursorIndexOfProfessionalTitle: Int = getColumnIndexOrThrow(_cursor,
              "professionalTitle")
          val _cursorIndexOfDateString: Int = getColumnIndexOrThrow(_cursor, "dateString")
          val _cursorIndexOfTimeSlot: Int = getColumnIndexOrThrow(_cursor, "timeSlot")
          val _cursorIndexOfType: Int = getColumnIndexOrThrow(_cursor, "type")
          val _cursorIndexOfStatus: Int = getColumnIndexOrThrow(_cursor, "status")
          val _cursorIndexOfNotes: Int = getColumnIndexOrThrow(_cursor, "notes")
          val _cursorIndexOfMeetLink: Int = getColumnIndexOrThrow(_cursor, "meetLink")
          val _result: MutableList<AppointmentEntity> =
              ArrayList<AppointmentEntity>(_cursor.getCount())
          while (_cursor.moveToNext()) {
            val _item: AppointmentEntity
            val _tmpId: String
            _tmpId = _cursor.getString(_cursorIndexOfId)
            val _tmpUserId: String
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId)
            val _tmpUserName: String
            _tmpUserName = _cursor.getString(_cursorIndexOfUserName)
            val _tmpProfessionalId: String
            _tmpProfessionalId = _cursor.getString(_cursorIndexOfProfessionalId)
            val _tmpProfessionalName: String
            _tmpProfessionalName = _cursor.getString(_cursorIndexOfProfessionalName)
            val _tmpProfessionalTitle: String
            _tmpProfessionalTitle = _cursor.getString(_cursorIndexOfProfessionalTitle)
            val _tmpDateString: String
            _tmpDateString = _cursor.getString(_cursorIndexOfDateString)
            val _tmpTimeSlot: String
            _tmpTimeSlot = _cursor.getString(_cursorIndexOfTimeSlot)
            val _tmpType: String
            _tmpType = _cursor.getString(_cursorIndexOfType)
            val _tmpStatus: String
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus)
            val _tmpNotes: String
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes)
            val _tmpMeetLink: String
            _tmpMeetLink = _cursor.getString(_cursorIndexOfMeetLink)
            _item =
                AppointmentEntity(_tmpId,_tmpUserId,_tmpUserName,_tmpProfessionalId,_tmpProfessionalName,_tmpProfessionalTitle,_tmpDateString,_tmpTimeSlot,_tmpType,_tmpStatus,_tmpNotes,_tmpMeetLink)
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

  public override fun getAllAppointments(): Flow<List<AppointmentEntity>> {
    val _sql: String = "SELECT * FROM appointments ORDER BY dateString ASC"
    val _statement: RoomSQLiteQuery = acquire(_sql, 0)
    return CoroutinesRoom.createFlow(__db, false, arrayOf("appointments"), object :
        Callable<List<AppointmentEntity>> {
      public override fun call(): List<AppointmentEntity> {
        val _cursor: Cursor = query(__db, _statement, false, null)
        try {
          val _cursorIndexOfId: Int = getColumnIndexOrThrow(_cursor, "id")
          val _cursorIndexOfUserId: Int = getColumnIndexOrThrow(_cursor, "userId")
          val _cursorIndexOfUserName: Int = getColumnIndexOrThrow(_cursor, "userName")
          val _cursorIndexOfProfessionalId: Int = getColumnIndexOrThrow(_cursor, "professionalId")
          val _cursorIndexOfProfessionalName: Int = getColumnIndexOrThrow(_cursor,
              "professionalName")
          val _cursorIndexOfProfessionalTitle: Int = getColumnIndexOrThrow(_cursor,
              "professionalTitle")
          val _cursorIndexOfDateString: Int = getColumnIndexOrThrow(_cursor, "dateString")
          val _cursorIndexOfTimeSlot: Int = getColumnIndexOrThrow(_cursor, "timeSlot")
          val _cursorIndexOfType: Int = getColumnIndexOrThrow(_cursor, "type")
          val _cursorIndexOfStatus: Int = getColumnIndexOrThrow(_cursor, "status")
          val _cursorIndexOfNotes: Int = getColumnIndexOrThrow(_cursor, "notes")
          val _cursorIndexOfMeetLink: Int = getColumnIndexOrThrow(_cursor, "meetLink")
          val _result: MutableList<AppointmentEntity> =
              ArrayList<AppointmentEntity>(_cursor.getCount())
          while (_cursor.moveToNext()) {
            val _item: AppointmentEntity
            val _tmpId: String
            _tmpId = _cursor.getString(_cursorIndexOfId)
            val _tmpUserId: String
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId)
            val _tmpUserName: String
            _tmpUserName = _cursor.getString(_cursorIndexOfUserName)
            val _tmpProfessionalId: String
            _tmpProfessionalId = _cursor.getString(_cursorIndexOfProfessionalId)
            val _tmpProfessionalName: String
            _tmpProfessionalName = _cursor.getString(_cursorIndexOfProfessionalName)
            val _tmpProfessionalTitle: String
            _tmpProfessionalTitle = _cursor.getString(_cursorIndexOfProfessionalTitle)
            val _tmpDateString: String
            _tmpDateString = _cursor.getString(_cursorIndexOfDateString)
            val _tmpTimeSlot: String
            _tmpTimeSlot = _cursor.getString(_cursorIndexOfTimeSlot)
            val _tmpType: String
            _tmpType = _cursor.getString(_cursorIndexOfType)
            val _tmpStatus: String
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus)
            val _tmpNotes: String
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes)
            val _tmpMeetLink: String
            _tmpMeetLink = _cursor.getString(_cursorIndexOfMeetLink)
            _item =
                AppointmentEntity(_tmpId,_tmpUserId,_tmpUserName,_tmpProfessionalId,_tmpProfessionalName,_tmpProfessionalTitle,_tmpDateString,_tmpTimeSlot,_tmpType,_tmpStatus,_tmpNotes,_tmpMeetLink)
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
