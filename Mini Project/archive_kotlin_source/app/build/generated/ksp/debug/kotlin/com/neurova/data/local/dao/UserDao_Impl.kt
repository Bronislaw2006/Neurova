package com.neurova.`data`.local.dao

import android.database.Cursor
import android.os.CancellationSignal
import androidx.room.CoroutinesRoom
import androidx.room.CoroutinesRoom.Companion.execute
import androidx.room.EntityInsertionAdapter
import androidx.room.RoomDatabase
import androidx.room.RoomSQLiteQuery
import androidx.room.RoomSQLiteQuery.Companion.acquire
import androidx.room.SharedSQLiteStatement
import androidx.room.util.createCancellationSignal
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.query
import androidx.sqlite.db.SupportSQLiteStatement
import com.neurova.`data`.local.entity.UserEntity
import java.lang.Class
import java.util.ArrayList
import java.util.concurrent.Callable
import javax.`annotation`.processing.Generated
import kotlin.Boolean
import kotlin.Float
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
public class UserDao_Impl(
  __db: RoomDatabase,
) : UserDao {
  private val __db: RoomDatabase

  private val __insertionAdapterOfUserEntity: EntityInsertionAdapter<UserEntity>

  private val __preparedStmtOfUpdateVerificationStatus: SharedSQLiteStatement

  private val __preparedStmtOfUpdateUserActiveStatus: SharedSQLiteStatement
  init {
    this.__db = __db
    this.__insertionAdapterOfUserEntity = object : EntityInsertionAdapter<UserEntity>(__db) {
      protected override fun createQuery(): String =
          "INSERT OR REPLACE INTO `users` (`id`,`fullName`,`email`,`phone`,`role`,`age`,`gender`,`occupation`,`location`,`avatarUrl`,`isActive`,`qualification`,`specialization`,`experienceYears`,`registrationNumber`,`bio`,`rating`,`reviewCount`,`consultationFee`,`verificationStatus`,`isOnline`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SupportSQLiteStatement, entity: UserEntity) {
        statement.bindString(1, entity.id)
        statement.bindString(2, entity.fullName)
        statement.bindString(3, entity.email)
        statement.bindString(4, entity.phone)
        statement.bindString(5, entity.role)
        statement.bindLong(6, entity.age.toLong())
        statement.bindString(7, entity.gender)
        statement.bindString(8, entity.occupation)
        statement.bindString(9, entity.location)
        statement.bindString(10, entity.avatarUrl)
        val _tmp: Int = if (entity.isActive) 1 else 0
        statement.bindLong(11, _tmp.toLong())
        statement.bindString(12, entity.qualification)
        statement.bindString(13, entity.specialization)
        statement.bindLong(14, entity.experienceYears.toLong())
        statement.bindString(15, entity.registrationNumber)
        statement.bindString(16, entity.bio)
        statement.bindDouble(17, entity.rating.toDouble())
        statement.bindLong(18, entity.reviewCount.toLong())
        statement.bindString(19, entity.consultationFee)
        statement.bindString(20, entity.verificationStatus)
        val _tmp_1: Int = if (entity.isOnline) 1 else 0
        statement.bindLong(21, _tmp_1.toLong())
      }
    }
    this.__preparedStmtOfUpdateVerificationStatus = object : SharedSQLiteStatement(__db) {
      public override fun createQuery(): String {
        val _query: String = "UPDATE users SET verificationStatus = ? WHERE id = ?"
        return _query
      }
    }
    this.__preparedStmtOfUpdateUserActiveStatus = object : SharedSQLiteStatement(__db) {
      public override fun createQuery(): String {
        val _query: String = "UPDATE users SET isActive = ? WHERE id = ?"
        return _query
      }
    }
  }

  public override suspend fun insertUser(user: UserEntity): Unit = CoroutinesRoom.execute(__db,
      true, object : Callable<Unit> {
    public override fun call() {
      __db.beginTransaction()
      try {
        __insertionAdapterOfUserEntity.insert(user)
        __db.setTransactionSuccessful()
      } finally {
        __db.endTransaction()
      }
    }
  })

  public override suspend fun insertUsers(users: List<UserEntity>): Unit =
      CoroutinesRoom.execute(__db, true, object : Callable<Unit> {
    public override fun call() {
      __db.beginTransaction()
      try {
        __insertionAdapterOfUserEntity.insert(users)
        __db.setTransactionSuccessful()
      } finally {
        __db.endTransaction()
      }
    }
  })

  public override suspend fun updateVerificationStatus(id: String, status: String): Unit =
      CoroutinesRoom.execute(__db, true, object : Callable<Unit> {
    public override fun call() {
      val _stmt: SupportSQLiteStatement = __preparedStmtOfUpdateVerificationStatus.acquire()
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
        __preparedStmtOfUpdateVerificationStatus.release(_stmt)
      }
    }
  })

  public override suspend fun updateUserActiveStatus(id: String, isActive: Boolean): Unit =
      CoroutinesRoom.execute(__db, true, object : Callable<Unit> {
    public override fun call() {
      val _stmt: SupportSQLiteStatement = __preparedStmtOfUpdateUserActiveStatus.acquire()
      var _argIndex: Int = 1
      val _tmp: Int = if (isActive) 1 else 0
      _stmt.bindLong(_argIndex, _tmp.toLong())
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
        __preparedStmtOfUpdateUserActiveStatus.release(_stmt)
      }
    }
  })

  public override suspend fun getUserById(id: String): UserEntity? {
    val _sql: String = "SELECT * FROM users WHERE id = ?"
    val _statement: RoomSQLiteQuery = acquire(_sql, 1)
    var _argIndex: Int = 1
    _statement.bindString(_argIndex, id)
    val _cancellationSignal: CancellationSignal? = createCancellationSignal()
    return execute(__db, false, _cancellationSignal, object : Callable<UserEntity?> {
      public override fun call(): UserEntity? {
        val _cursor: Cursor = query(__db, _statement, false, null)
        try {
          val _cursorIndexOfId: Int = getColumnIndexOrThrow(_cursor, "id")
          val _cursorIndexOfFullName: Int = getColumnIndexOrThrow(_cursor, "fullName")
          val _cursorIndexOfEmail: Int = getColumnIndexOrThrow(_cursor, "email")
          val _cursorIndexOfPhone: Int = getColumnIndexOrThrow(_cursor, "phone")
          val _cursorIndexOfRole: Int = getColumnIndexOrThrow(_cursor, "role")
          val _cursorIndexOfAge: Int = getColumnIndexOrThrow(_cursor, "age")
          val _cursorIndexOfGender: Int = getColumnIndexOrThrow(_cursor, "gender")
          val _cursorIndexOfOccupation: Int = getColumnIndexOrThrow(_cursor, "occupation")
          val _cursorIndexOfLocation: Int = getColumnIndexOrThrow(_cursor, "location")
          val _cursorIndexOfAvatarUrl: Int = getColumnIndexOrThrow(_cursor, "avatarUrl")
          val _cursorIndexOfIsActive: Int = getColumnIndexOrThrow(_cursor, "isActive")
          val _cursorIndexOfQualification: Int = getColumnIndexOrThrow(_cursor, "qualification")
          val _cursorIndexOfSpecialization: Int = getColumnIndexOrThrow(_cursor, "specialization")
          val _cursorIndexOfExperienceYears: Int = getColumnIndexOrThrow(_cursor, "experienceYears")
          val _cursorIndexOfRegistrationNumber: Int = getColumnIndexOrThrow(_cursor,
              "registrationNumber")
          val _cursorIndexOfBio: Int = getColumnIndexOrThrow(_cursor, "bio")
          val _cursorIndexOfRating: Int = getColumnIndexOrThrow(_cursor, "rating")
          val _cursorIndexOfReviewCount: Int = getColumnIndexOrThrow(_cursor, "reviewCount")
          val _cursorIndexOfConsultationFee: Int = getColumnIndexOrThrow(_cursor, "consultationFee")
          val _cursorIndexOfVerificationStatus: Int = getColumnIndexOrThrow(_cursor,
              "verificationStatus")
          val _cursorIndexOfIsOnline: Int = getColumnIndexOrThrow(_cursor, "isOnline")
          val _result: UserEntity?
          if (_cursor.moveToFirst()) {
            val _tmpId: String
            _tmpId = _cursor.getString(_cursorIndexOfId)
            val _tmpFullName: String
            _tmpFullName = _cursor.getString(_cursorIndexOfFullName)
            val _tmpEmail: String
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail)
            val _tmpPhone: String
            _tmpPhone = _cursor.getString(_cursorIndexOfPhone)
            val _tmpRole: String
            _tmpRole = _cursor.getString(_cursorIndexOfRole)
            val _tmpAge: Int
            _tmpAge = _cursor.getInt(_cursorIndexOfAge)
            val _tmpGender: String
            _tmpGender = _cursor.getString(_cursorIndexOfGender)
            val _tmpOccupation: String
            _tmpOccupation = _cursor.getString(_cursorIndexOfOccupation)
            val _tmpLocation: String
            _tmpLocation = _cursor.getString(_cursorIndexOfLocation)
            val _tmpAvatarUrl: String
            _tmpAvatarUrl = _cursor.getString(_cursorIndexOfAvatarUrl)
            val _tmpIsActive: Boolean
            val _tmp: Int
            _tmp = _cursor.getInt(_cursorIndexOfIsActive)
            _tmpIsActive = _tmp != 0
            val _tmpQualification: String
            _tmpQualification = _cursor.getString(_cursorIndexOfQualification)
            val _tmpSpecialization: String
            _tmpSpecialization = _cursor.getString(_cursorIndexOfSpecialization)
            val _tmpExperienceYears: Int
            _tmpExperienceYears = _cursor.getInt(_cursorIndexOfExperienceYears)
            val _tmpRegistrationNumber: String
            _tmpRegistrationNumber = _cursor.getString(_cursorIndexOfRegistrationNumber)
            val _tmpBio: String
            _tmpBio = _cursor.getString(_cursorIndexOfBio)
            val _tmpRating: Float
            _tmpRating = _cursor.getFloat(_cursorIndexOfRating)
            val _tmpReviewCount: Int
            _tmpReviewCount = _cursor.getInt(_cursorIndexOfReviewCount)
            val _tmpConsultationFee: String
            _tmpConsultationFee = _cursor.getString(_cursorIndexOfConsultationFee)
            val _tmpVerificationStatus: String
            _tmpVerificationStatus = _cursor.getString(_cursorIndexOfVerificationStatus)
            val _tmpIsOnline: Boolean
            val _tmp_1: Int
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsOnline)
            _tmpIsOnline = _tmp_1 != 0
            _result =
                UserEntity(_tmpId,_tmpFullName,_tmpEmail,_tmpPhone,_tmpRole,_tmpAge,_tmpGender,_tmpOccupation,_tmpLocation,_tmpAvatarUrl,_tmpIsActive,_tmpQualification,_tmpSpecialization,_tmpExperienceYears,_tmpRegistrationNumber,_tmpBio,_tmpRating,_tmpReviewCount,_tmpConsultationFee,_tmpVerificationStatus,_tmpIsOnline)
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

  public override suspend fun getUserByEmail(email: String): UserEntity? {
    val _sql: String = "SELECT * FROM users WHERE email = ? LIMIT 1"
    val _statement: RoomSQLiteQuery = acquire(_sql, 1)
    var _argIndex: Int = 1
    _statement.bindString(_argIndex, email)
    val _cancellationSignal: CancellationSignal? = createCancellationSignal()
    return execute(__db, false, _cancellationSignal, object : Callable<UserEntity?> {
      public override fun call(): UserEntity? {
        val _cursor: Cursor = query(__db, _statement, false, null)
        try {
          val _cursorIndexOfId: Int = getColumnIndexOrThrow(_cursor, "id")
          val _cursorIndexOfFullName: Int = getColumnIndexOrThrow(_cursor, "fullName")
          val _cursorIndexOfEmail: Int = getColumnIndexOrThrow(_cursor, "email")
          val _cursorIndexOfPhone: Int = getColumnIndexOrThrow(_cursor, "phone")
          val _cursorIndexOfRole: Int = getColumnIndexOrThrow(_cursor, "role")
          val _cursorIndexOfAge: Int = getColumnIndexOrThrow(_cursor, "age")
          val _cursorIndexOfGender: Int = getColumnIndexOrThrow(_cursor, "gender")
          val _cursorIndexOfOccupation: Int = getColumnIndexOrThrow(_cursor, "occupation")
          val _cursorIndexOfLocation: Int = getColumnIndexOrThrow(_cursor, "location")
          val _cursorIndexOfAvatarUrl: Int = getColumnIndexOrThrow(_cursor, "avatarUrl")
          val _cursorIndexOfIsActive: Int = getColumnIndexOrThrow(_cursor, "isActive")
          val _cursorIndexOfQualification: Int = getColumnIndexOrThrow(_cursor, "qualification")
          val _cursorIndexOfSpecialization: Int = getColumnIndexOrThrow(_cursor, "specialization")
          val _cursorIndexOfExperienceYears: Int = getColumnIndexOrThrow(_cursor, "experienceYears")
          val _cursorIndexOfRegistrationNumber: Int = getColumnIndexOrThrow(_cursor,
              "registrationNumber")
          val _cursorIndexOfBio: Int = getColumnIndexOrThrow(_cursor, "bio")
          val _cursorIndexOfRating: Int = getColumnIndexOrThrow(_cursor, "rating")
          val _cursorIndexOfReviewCount: Int = getColumnIndexOrThrow(_cursor, "reviewCount")
          val _cursorIndexOfConsultationFee: Int = getColumnIndexOrThrow(_cursor, "consultationFee")
          val _cursorIndexOfVerificationStatus: Int = getColumnIndexOrThrow(_cursor,
              "verificationStatus")
          val _cursorIndexOfIsOnline: Int = getColumnIndexOrThrow(_cursor, "isOnline")
          val _result: UserEntity?
          if (_cursor.moveToFirst()) {
            val _tmpId: String
            _tmpId = _cursor.getString(_cursorIndexOfId)
            val _tmpFullName: String
            _tmpFullName = _cursor.getString(_cursorIndexOfFullName)
            val _tmpEmail: String
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail)
            val _tmpPhone: String
            _tmpPhone = _cursor.getString(_cursorIndexOfPhone)
            val _tmpRole: String
            _tmpRole = _cursor.getString(_cursorIndexOfRole)
            val _tmpAge: Int
            _tmpAge = _cursor.getInt(_cursorIndexOfAge)
            val _tmpGender: String
            _tmpGender = _cursor.getString(_cursorIndexOfGender)
            val _tmpOccupation: String
            _tmpOccupation = _cursor.getString(_cursorIndexOfOccupation)
            val _tmpLocation: String
            _tmpLocation = _cursor.getString(_cursorIndexOfLocation)
            val _tmpAvatarUrl: String
            _tmpAvatarUrl = _cursor.getString(_cursorIndexOfAvatarUrl)
            val _tmpIsActive: Boolean
            val _tmp: Int
            _tmp = _cursor.getInt(_cursorIndexOfIsActive)
            _tmpIsActive = _tmp != 0
            val _tmpQualification: String
            _tmpQualification = _cursor.getString(_cursorIndexOfQualification)
            val _tmpSpecialization: String
            _tmpSpecialization = _cursor.getString(_cursorIndexOfSpecialization)
            val _tmpExperienceYears: Int
            _tmpExperienceYears = _cursor.getInt(_cursorIndexOfExperienceYears)
            val _tmpRegistrationNumber: String
            _tmpRegistrationNumber = _cursor.getString(_cursorIndexOfRegistrationNumber)
            val _tmpBio: String
            _tmpBio = _cursor.getString(_cursorIndexOfBio)
            val _tmpRating: Float
            _tmpRating = _cursor.getFloat(_cursorIndexOfRating)
            val _tmpReviewCount: Int
            _tmpReviewCount = _cursor.getInt(_cursorIndexOfReviewCount)
            val _tmpConsultationFee: String
            _tmpConsultationFee = _cursor.getString(_cursorIndexOfConsultationFee)
            val _tmpVerificationStatus: String
            _tmpVerificationStatus = _cursor.getString(_cursorIndexOfVerificationStatus)
            val _tmpIsOnline: Boolean
            val _tmp_1: Int
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsOnline)
            _tmpIsOnline = _tmp_1 != 0
            _result =
                UserEntity(_tmpId,_tmpFullName,_tmpEmail,_tmpPhone,_tmpRole,_tmpAge,_tmpGender,_tmpOccupation,_tmpLocation,_tmpAvatarUrl,_tmpIsActive,_tmpQualification,_tmpSpecialization,_tmpExperienceYears,_tmpRegistrationNumber,_tmpBio,_tmpRating,_tmpReviewCount,_tmpConsultationFee,_tmpVerificationStatus,_tmpIsOnline)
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

  public override fun getUsersByRole(role: String): Flow<List<UserEntity>> {
    val _sql: String = "SELECT * FROM users WHERE role = ?"
    val _statement: RoomSQLiteQuery = acquire(_sql, 1)
    var _argIndex: Int = 1
    _statement.bindString(_argIndex, role)
    return CoroutinesRoom.createFlow(__db, false, arrayOf("users"), object :
        Callable<List<UserEntity>> {
      public override fun call(): List<UserEntity> {
        val _cursor: Cursor = query(__db, _statement, false, null)
        try {
          val _cursorIndexOfId: Int = getColumnIndexOrThrow(_cursor, "id")
          val _cursorIndexOfFullName: Int = getColumnIndexOrThrow(_cursor, "fullName")
          val _cursorIndexOfEmail: Int = getColumnIndexOrThrow(_cursor, "email")
          val _cursorIndexOfPhone: Int = getColumnIndexOrThrow(_cursor, "phone")
          val _cursorIndexOfRole: Int = getColumnIndexOrThrow(_cursor, "role")
          val _cursorIndexOfAge: Int = getColumnIndexOrThrow(_cursor, "age")
          val _cursorIndexOfGender: Int = getColumnIndexOrThrow(_cursor, "gender")
          val _cursorIndexOfOccupation: Int = getColumnIndexOrThrow(_cursor, "occupation")
          val _cursorIndexOfLocation: Int = getColumnIndexOrThrow(_cursor, "location")
          val _cursorIndexOfAvatarUrl: Int = getColumnIndexOrThrow(_cursor, "avatarUrl")
          val _cursorIndexOfIsActive: Int = getColumnIndexOrThrow(_cursor, "isActive")
          val _cursorIndexOfQualification: Int = getColumnIndexOrThrow(_cursor, "qualification")
          val _cursorIndexOfSpecialization: Int = getColumnIndexOrThrow(_cursor, "specialization")
          val _cursorIndexOfExperienceYears: Int = getColumnIndexOrThrow(_cursor, "experienceYears")
          val _cursorIndexOfRegistrationNumber: Int = getColumnIndexOrThrow(_cursor,
              "registrationNumber")
          val _cursorIndexOfBio: Int = getColumnIndexOrThrow(_cursor, "bio")
          val _cursorIndexOfRating: Int = getColumnIndexOrThrow(_cursor, "rating")
          val _cursorIndexOfReviewCount: Int = getColumnIndexOrThrow(_cursor, "reviewCount")
          val _cursorIndexOfConsultationFee: Int = getColumnIndexOrThrow(_cursor, "consultationFee")
          val _cursorIndexOfVerificationStatus: Int = getColumnIndexOrThrow(_cursor,
              "verificationStatus")
          val _cursorIndexOfIsOnline: Int = getColumnIndexOrThrow(_cursor, "isOnline")
          val _result: MutableList<UserEntity> = ArrayList<UserEntity>(_cursor.getCount())
          while (_cursor.moveToNext()) {
            val _item: UserEntity
            val _tmpId: String
            _tmpId = _cursor.getString(_cursorIndexOfId)
            val _tmpFullName: String
            _tmpFullName = _cursor.getString(_cursorIndexOfFullName)
            val _tmpEmail: String
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail)
            val _tmpPhone: String
            _tmpPhone = _cursor.getString(_cursorIndexOfPhone)
            val _tmpRole: String
            _tmpRole = _cursor.getString(_cursorIndexOfRole)
            val _tmpAge: Int
            _tmpAge = _cursor.getInt(_cursorIndexOfAge)
            val _tmpGender: String
            _tmpGender = _cursor.getString(_cursorIndexOfGender)
            val _tmpOccupation: String
            _tmpOccupation = _cursor.getString(_cursorIndexOfOccupation)
            val _tmpLocation: String
            _tmpLocation = _cursor.getString(_cursorIndexOfLocation)
            val _tmpAvatarUrl: String
            _tmpAvatarUrl = _cursor.getString(_cursorIndexOfAvatarUrl)
            val _tmpIsActive: Boolean
            val _tmp: Int
            _tmp = _cursor.getInt(_cursorIndexOfIsActive)
            _tmpIsActive = _tmp != 0
            val _tmpQualification: String
            _tmpQualification = _cursor.getString(_cursorIndexOfQualification)
            val _tmpSpecialization: String
            _tmpSpecialization = _cursor.getString(_cursorIndexOfSpecialization)
            val _tmpExperienceYears: Int
            _tmpExperienceYears = _cursor.getInt(_cursorIndexOfExperienceYears)
            val _tmpRegistrationNumber: String
            _tmpRegistrationNumber = _cursor.getString(_cursorIndexOfRegistrationNumber)
            val _tmpBio: String
            _tmpBio = _cursor.getString(_cursorIndexOfBio)
            val _tmpRating: Float
            _tmpRating = _cursor.getFloat(_cursorIndexOfRating)
            val _tmpReviewCount: Int
            _tmpReviewCount = _cursor.getInt(_cursorIndexOfReviewCount)
            val _tmpConsultationFee: String
            _tmpConsultationFee = _cursor.getString(_cursorIndexOfConsultationFee)
            val _tmpVerificationStatus: String
            _tmpVerificationStatus = _cursor.getString(_cursorIndexOfVerificationStatus)
            val _tmpIsOnline: Boolean
            val _tmp_1: Int
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsOnline)
            _tmpIsOnline = _tmp_1 != 0
            _item =
                UserEntity(_tmpId,_tmpFullName,_tmpEmail,_tmpPhone,_tmpRole,_tmpAge,_tmpGender,_tmpOccupation,_tmpLocation,_tmpAvatarUrl,_tmpIsActive,_tmpQualification,_tmpSpecialization,_tmpExperienceYears,_tmpRegistrationNumber,_tmpBio,_tmpRating,_tmpReviewCount,_tmpConsultationFee,_tmpVerificationStatus,_tmpIsOnline)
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

  public override fun getAllUsers(): Flow<List<UserEntity>> {
    val _sql: String = "SELECT * FROM users"
    val _statement: RoomSQLiteQuery = acquire(_sql, 0)
    return CoroutinesRoom.createFlow(__db, false, arrayOf("users"), object :
        Callable<List<UserEntity>> {
      public override fun call(): List<UserEntity> {
        val _cursor: Cursor = query(__db, _statement, false, null)
        try {
          val _cursorIndexOfId: Int = getColumnIndexOrThrow(_cursor, "id")
          val _cursorIndexOfFullName: Int = getColumnIndexOrThrow(_cursor, "fullName")
          val _cursorIndexOfEmail: Int = getColumnIndexOrThrow(_cursor, "email")
          val _cursorIndexOfPhone: Int = getColumnIndexOrThrow(_cursor, "phone")
          val _cursorIndexOfRole: Int = getColumnIndexOrThrow(_cursor, "role")
          val _cursorIndexOfAge: Int = getColumnIndexOrThrow(_cursor, "age")
          val _cursorIndexOfGender: Int = getColumnIndexOrThrow(_cursor, "gender")
          val _cursorIndexOfOccupation: Int = getColumnIndexOrThrow(_cursor, "occupation")
          val _cursorIndexOfLocation: Int = getColumnIndexOrThrow(_cursor, "location")
          val _cursorIndexOfAvatarUrl: Int = getColumnIndexOrThrow(_cursor, "avatarUrl")
          val _cursorIndexOfIsActive: Int = getColumnIndexOrThrow(_cursor, "isActive")
          val _cursorIndexOfQualification: Int = getColumnIndexOrThrow(_cursor, "qualification")
          val _cursorIndexOfSpecialization: Int = getColumnIndexOrThrow(_cursor, "specialization")
          val _cursorIndexOfExperienceYears: Int = getColumnIndexOrThrow(_cursor, "experienceYears")
          val _cursorIndexOfRegistrationNumber: Int = getColumnIndexOrThrow(_cursor,
              "registrationNumber")
          val _cursorIndexOfBio: Int = getColumnIndexOrThrow(_cursor, "bio")
          val _cursorIndexOfRating: Int = getColumnIndexOrThrow(_cursor, "rating")
          val _cursorIndexOfReviewCount: Int = getColumnIndexOrThrow(_cursor, "reviewCount")
          val _cursorIndexOfConsultationFee: Int = getColumnIndexOrThrow(_cursor, "consultationFee")
          val _cursorIndexOfVerificationStatus: Int = getColumnIndexOrThrow(_cursor,
              "verificationStatus")
          val _cursorIndexOfIsOnline: Int = getColumnIndexOrThrow(_cursor, "isOnline")
          val _result: MutableList<UserEntity> = ArrayList<UserEntity>(_cursor.getCount())
          while (_cursor.moveToNext()) {
            val _item: UserEntity
            val _tmpId: String
            _tmpId = _cursor.getString(_cursorIndexOfId)
            val _tmpFullName: String
            _tmpFullName = _cursor.getString(_cursorIndexOfFullName)
            val _tmpEmail: String
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail)
            val _tmpPhone: String
            _tmpPhone = _cursor.getString(_cursorIndexOfPhone)
            val _tmpRole: String
            _tmpRole = _cursor.getString(_cursorIndexOfRole)
            val _tmpAge: Int
            _tmpAge = _cursor.getInt(_cursorIndexOfAge)
            val _tmpGender: String
            _tmpGender = _cursor.getString(_cursorIndexOfGender)
            val _tmpOccupation: String
            _tmpOccupation = _cursor.getString(_cursorIndexOfOccupation)
            val _tmpLocation: String
            _tmpLocation = _cursor.getString(_cursorIndexOfLocation)
            val _tmpAvatarUrl: String
            _tmpAvatarUrl = _cursor.getString(_cursorIndexOfAvatarUrl)
            val _tmpIsActive: Boolean
            val _tmp: Int
            _tmp = _cursor.getInt(_cursorIndexOfIsActive)
            _tmpIsActive = _tmp != 0
            val _tmpQualification: String
            _tmpQualification = _cursor.getString(_cursorIndexOfQualification)
            val _tmpSpecialization: String
            _tmpSpecialization = _cursor.getString(_cursorIndexOfSpecialization)
            val _tmpExperienceYears: Int
            _tmpExperienceYears = _cursor.getInt(_cursorIndexOfExperienceYears)
            val _tmpRegistrationNumber: String
            _tmpRegistrationNumber = _cursor.getString(_cursorIndexOfRegistrationNumber)
            val _tmpBio: String
            _tmpBio = _cursor.getString(_cursorIndexOfBio)
            val _tmpRating: Float
            _tmpRating = _cursor.getFloat(_cursorIndexOfRating)
            val _tmpReviewCount: Int
            _tmpReviewCount = _cursor.getInt(_cursorIndexOfReviewCount)
            val _tmpConsultationFee: String
            _tmpConsultationFee = _cursor.getString(_cursorIndexOfConsultationFee)
            val _tmpVerificationStatus: String
            _tmpVerificationStatus = _cursor.getString(_cursorIndexOfVerificationStatus)
            val _tmpIsOnline: Boolean
            val _tmp_1: Int
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsOnline)
            _tmpIsOnline = _tmp_1 != 0
            _item =
                UserEntity(_tmpId,_tmpFullName,_tmpEmail,_tmpPhone,_tmpRole,_tmpAge,_tmpGender,_tmpOccupation,_tmpLocation,_tmpAvatarUrl,_tmpIsActive,_tmpQualification,_tmpSpecialization,_tmpExperienceYears,_tmpRegistrationNumber,_tmpBio,_tmpRating,_tmpReviewCount,_tmpConsultationFee,_tmpVerificationStatus,_tmpIsOnline)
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
