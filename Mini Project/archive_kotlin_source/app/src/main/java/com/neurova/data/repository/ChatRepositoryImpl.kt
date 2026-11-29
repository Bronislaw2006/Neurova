package com.neurova.data.repository

import com.neurova.data.local.dao.ChatDao
import com.neurova.data.local.entity.ConversationEntity
import com.neurova.data.local.entity.MessageEntity
import com.neurova.domain.model.Conversation
import com.neurova.domain.model.Message
import com.neurova.domain.repository.ChatRepository
import com.neurova.utils.AiSafetyEngine
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

class ChatRepositoryImpl(
    private val chatDao: ChatDao
) : ChatRepository {

    private val timeFormat = SimpleDateFormat("hh:mm a", Locale.getDefault())

    private val aiMessagesFlow = MutableStateFlow<List<Message>>(
        listOf(
            Message(
                id = "ai_msg_0",
                conversationId = "conv_ai",
                senderId = "ai_neurova",
                senderName = "NEUROVA AI Guide",
                text = "Hi Sarah, I'm NEUROVA, your mental health AI guide. I'm here to listen, provide guidance and support you. How are you feeling today?",
                timestamp = System.currentTimeMillis() - 1000 * 60 * 15,
                timeFormatted = "10:15 AM",
                isFromMe = false
            )
        )
    )

    override fun getConversationsForUser(userId: String): Flow<List<Conversation>> {
        return chatDao.getConversations(userId).map { list ->
            list.map { it.toDomain() }
        }
    }

    override fun getMessagesForConversation(conversationId: String): Flow<List<Message>> {
        return chatDao.getMessages(conversationId).map { list ->
            list.map { it.toDomain() }
        }
    }

    override suspend fun sendMessage(
        conversationId: String,
        senderId: String,
        senderName: String,
        text: String,
        isFromMe: Boolean,
        attachmentName: String?
    ): Message {
        val timeStr = timeFormat.format(Date())
        val msgEntity = MessageEntity(
            id = "msg_" + UUID.randomUUID().toString().take(8),
            conversationId = conversationId,
            senderId = senderId,
            senderName = senderName,
            text = text,
            timestamp = System.currentTimeMillis(),
            timeFormatted = timeStr,
            isFromMe = isFromMe,
            attachmentName = attachmentName,
            attachmentSize = if (attachmentName != null) "1.2 MB • PDF" else null
        )
        chatDao.insertMessage(msgEntity)
        return msgEntity.toDomain()
    }

    override suspend fun sendAiChatMessage(userMessage: String): Message {
        val timeStr = timeFormat.format(Date())
        val userMsg = Message(
            id = "ai_user_" + UUID.randomUUID().toString().take(8),
            conversationId = "conv_ai",
            senderId = "user_me",
            senderName = "You",
            text = userMessage,
            timestamp = System.currentTimeMillis(),
            timeFormatted = timeStr,
            isFromMe = true
        )

        val aiResponseText = AiSafetyEngine.generateSafeAiResponse(userMessage)
        val aiMsg = Message(
            id = "ai_bot_" + UUID.randomUUID().toString().take(8),
            conversationId = "conv_ai",
            senderId = "ai_neurova",
            senderName = "NEUROVA AI Guide",
            text = aiResponseText,
            timestamp = System.currentTimeMillis() + 100,
            timeFormatted = timeStr,
            isFromMe = false
        )

        aiMessagesFlow.value = aiMessagesFlow.value + userMsg + aiMsg
        return aiMsg
    }

    override fun getAiChatHistory(): Flow<List<Message>> {
        return aiMessagesFlow.asStateFlow()
    }
}

fun ConversationEntity.toDomain(): Conversation {
    return Conversation(
        id = id,
        userId = userId,
        userName = userName,
        professionalId = professionalId,
        professionalName = professionalName,
        professionalTitle = professionalTitle,
        lastMessage = lastMessage,
        timestampFormatted = timestampFormatted,
        unreadCount = unreadCount
    )
}

fun MessageEntity.toDomain(): Message {
    return Message(
        id = id,
        conversationId = conversationId,
        senderId = senderId,
        senderName = senderName,
        text = text,
        timestamp = timestamp,
        timeFormatted = timeFormatted,
        isFromMe = isFromMe,
        attachmentName = attachmentName,
        attachmentSize = attachmentSize
    )
}
