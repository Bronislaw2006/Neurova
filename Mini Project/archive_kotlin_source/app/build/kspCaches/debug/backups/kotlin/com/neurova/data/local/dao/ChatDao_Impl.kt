package com.neurova.`data`.local.dao

import android.database.Cursor
import androidx.room.CoroutinesRoom
import androidx.room.EntityInsertionAdapter
import androidx.room.RoomDatabase
import androidx.room.RoomSQLiteQuery
import androidx.room.RoomSQLiteQuery.Companion.acquire
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.query
import androidx.sqlite.db.SupportSQLiteStatement
import com.neurova.`data`.local.entity.ConversationEntity
import com.neurova.`data`.local.entity.MessageEntity
import java.lang.Class
import java.util.ArrayList
import java.util.concurrent.Callable
import javax.`annotation`.processing.Generated
import kotlin.Boolean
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
public class ChatDao_Impl(
  __db: RoomDatabase,
) : ChatDao {
  private val __db: RoomDatabase

  private val __insertionAdapterOfConversationEntity: EntityInsertionAdapter<ConversationEntity>

  private val __insertionAdapterOfMessageEntity: EntityInsertionAdapter<MessageEntity>
  init {
    this.__db = __db
    this.__insertionAdapterOfConversationEntity = object :
        EntityInsertionAdapter<ConversationEntity>(__db) {
      protected override fun createQuery(): String =
          "INSERT OR REPLACE INTO `conversations` (`id`,`userId`,`userName`,`professionalId`,`professionalName`,`professionalTitle`,`lastMessage`,`timestampFormatted`,`unreadCount`) VALUES (?,?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SupportSQLiteStatement, entity: ConversationEntity) {
        statement.bindString(1, entity.id)
        statement.bindString(2, entity.userId)
        statement.bindString(3, entity.userName)
        statement.bindString(4, entity.professionalId)
        statement.bindString(5, entity.professionalName)
        statement.bindString(6, entity.professionalTitle)
        statement.bindString(7, entity.lastMessage)
        statement.bindString(8, entity.timestampFormatted)
        statement.bindLong(9, entity.unreadCount.toLong())
      }
    }
    this.__insertionAdapterOfMessageEntity = object : EntityInsertionAdapter<MessageEntity>(__db) {
      protected override fun createQuery(): String =
          "INSERT OR REPLACE INTO `messages` (`id`,`conversationId`,`senderId`,`senderName`,`text`,`timestamp`,`timeFormatted`,`isFromMe`,`attachmentName`,`attachmentSize`) VALUES (?,?,?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SupportSQLiteStatement, entity: MessageEntity) {
        statement.bindString(1, entity.id)
        statement.bindString(2, entity.conversationId)
        statement.bindString(3, entity.senderId)
        statement.bindString(4, entity.senderName)
        statement.bindString(5, entity.text)
        statement.bindLong(6, entity.timestamp)
        statement.bindString(7, entity.timeFormatted)
        val _tmp: Int = if (entity.isFromMe) 1 else 0
        statement.bindLong(8, _tmp.toLong())
        val _tmpAttachmentName: String? = entity.attachmentName
        if (_tmpAttachmentName == null) {
          statement.bindNull(9)
        } else {
          statement.bindString(9, _tmpAttachmentName)
        }
        val _tmpAttachmentSize: String? = entity.attachmentSize
        if (_tmpAttachmentSize == null) {
          statement.bindNull(10)
        } else {
          statement.bindString(10, _tmpAttachmentSize)
        }
      }
    }
  }

  public override suspend fun insertConversation(conv: ConversationEntity): Unit =
      CoroutinesRoom.execute(__db, true, object : Callable<Unit> {
    public override fun call() {
      __db.beginTransaction()
      try {
        __insertionAdapterOfConversationEntity.insert(conv)
        __db.setTransactionSuccessful()
      } finally {
        __db.endTransaction()
      }
    }
  })

  public override suspend fun insertConversations(convs: List<ConversationEntity>): Unit =
      CoroutinesRoom.execute(__db, true, object : Callable<Unit> {
    public override fun call() {
      __db.beginTransaction()
      try {
        __insertionAdapterOfConversationEntity.insert(convs)
        __db.setTransactionSuccessful()
      } finally {
        __db.endTransaction()
      }
    }
  })

  public override suspend fun insertMessage(message: MessageEntity): Unit =
      CoroutinesRoom.execute(__db, true, object : Callable<Unit> {
    public override fun call() {
      __db.beginTransaction()
      try {
        __insertionAdapterOfMessageEntity.insert(message)
        __db.setTransactionSuccessful()
      } finally {
        __db.endTransaction()
      }
    }
  })

  public override suspend fun insertMessages(messages: List<MessageEntity>): Unit =
      CoroutinesRoom.execute(__db, true, object : Callable<Unit> {
    public override fun call() {
      __db.beginTransaction()
      try {
        __insertionAdapterOfMessageEntity.insert(messages)
        __db.setTransactionSuccessful()
      } finally {
        __db.endTransaction()
      }
    }
  })

  public override fun getConversations(userId: String): Flow<List<ConversationEntity>> {
    val _sql: String = "SELECT * FROM conversations WHERE userId = ? OR professionalId = ?"
    val _statement: RoomSQLiteQuery = acquire(_sql, 2)
    var _argIndex: Int = 1
    _statement.bindString(_argIndex, userId)
    _argIndex = 2
    _statement.bindString(_argIndex, userId)
    return CoroutinesRoom.createFlow(__db, false, arrayOf("conversations"), object :
        Callable<List<ConversationEntity>> {
      public override fun call(): List<ConversationEntity> {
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
          val _cursorIndexOfLastMessage: Int = getColumnIndexOrThrow(_cursor, "lastMessage")
          val _cursorIndexOfTimestampFormatted: Int = getColumnIndexOrThrow(_cursor,
              "timestampFormatted")
          val _cursorIndexOfUnreadCount: Int = getColumnIndexOrThrow(_cursor, "unreadCount")
          val _result: MutableList<ConversationEntity> =
              ArrayList<ConversationEntity>(_cursor.getCount())
          while (_cursor.moveToNext()) {
            val _item: ConversationEntity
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
            val _tmpLastMessage: String
            _tmpLastMessage = _cursor.getString(_cursorIndexOfLastMessage)
            val _tmpTimestampFormatted: String
            _tmpTimestampFormatted = _cursor.getString(_cursorIndexOfTimestampFormatted)
            val _tmpUnreadCount: Int
            _tmpUnreadCount = _cursor.getInt(_cursorIndexOfUnreadCount)
            _item =
                ConversationEntity(_tmpId,_tmpUserId,_tmpUserName,_tmpProfessionalId,_tmpProfessionalName,_tmpProfessionalTitle,_tmpLastMessage,_tmpTimestampFormatted,_tmpUnreadCount)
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

  public override fun getMessages(convId: String): Flow<List<MessageEntity>> {
    val _sql: String = "SELECT * FROM messages WHERE conversationId = ? ORDER BY timestamp ASC"
    val _statement: RoomSQLiteQuery = acquire(_sql, 1)
    var _argIndex: Int = 1
    _statement.bindString(_argIndex, convId)
    return CoroutinesRoom.createFlow(__db, false, arrayOf("messages"), object :
        Callable<List<MessageEntity>> {
      public override fun call(): List<MessageEntity> {
        val _cursor: Cursor = query(__db, _statement, false, null)
        try {
          val _cursorIndexOfId: Int = getColumnIndexOrThrow(_cursor, "id")
          val _cursorIndexOfConversationId: Int = getColumnIndexOrThrow(_cursor, "conversationId")
          val _cursorIndexOfSenderId: Int = getColumnIndexOrThrow(_cursor, "senderId")
          val _cursorIndexOfSenderName: Int = getColumnIndexOrThrow(_cursor, "senderName")
          val _cursorIndexOfText: Int = getColumnIndexOrThrow(_cursor, "text")
          val _cursorIndexOfTimestamp: Int = getColumnIndexOrThrow(_cursor, "timestamp")
          val _cursorIndexOfTimeFormatted: Int = getColumnIndexOrThrow(_cursor, "timeFormatted")
          val _cursorIndexOfIsFromMe: Int = getColumnIndexOrThrow(_cursor, "isFromMe")
          val _cursorIndexOfAttachmentName: Int = getColumnIndexOrThrow(_cursor, "attachmentName")
          val _cursorIndexOfAttachmentSize: Int = getColumnIndexOrThrow(_cursor, "attachmentSize")
          val _result: MutableList<MessageEntity> = ArrayList<MessageEntity>(_cursor.getCount())
          while (_cursor.moveToNext()) {
            val _item: MessageEntity
            val _tmpId: String
            _tmpId = _cursor.getString(_cursorIndexOfId)
            val _tmpConversationId: String
            _tmpConversationId = _cursor.getString(_cursorIndexOfConversationId)
            val _tmpSenderId: String
            _tmpSenderId = _cursor.getString(_cursorIndexOfSenderId)
            val _tmpSenderName: String
            _tmpSenderName = _cursor.getString(_cursorIndexOfSenderName)
            val _tmpText: String
            _tmpText = _cursor.getString(_cursorIndexOfText)
            val _tmpTimestamp: Long
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp)
            val _tmpTimeFormatted: String
            _tmpTimeFormatted = _cursor.getString(_cursorIndexOfTimeFormatted)
            val _tmpIsFromMe: Boolean
            val _tmp: Int
            _tmp = _cursor.getInt(_cursorIndexOfIsFromMe)
            _tmpIsFromMe = _tmp != 0
            val _tmpAttachmentName: String?
            if (_cursor.isNull(_cursorIndexOfAttachmentName)) {
              _tmpAttachmentName = null
            } else {
              _tmpAttachmentName = _cursor.getString(_cursorIndexOfAttachmentName)
            }
            val _tmpAttachmentSize: String?
            if (_cursor.isNull(_cursorIndexOfAttachmentSize)) {
              _tmpAttachmentSize = null
            } else {
              _tmpAttachmentSize = _cursor.getString(_cursorIndexOfAttachmentSize)
            }
            _item =
                MessageEntity(_tmpId,_tmpConversationId,_tmpSenderId,_tmpSenderName,_tmpText,_tmpTimestamp,_tmpTimeFormatted,_tmpIsFromMe,_tmpAttachmentName,_tmpAttachmentSize)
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
