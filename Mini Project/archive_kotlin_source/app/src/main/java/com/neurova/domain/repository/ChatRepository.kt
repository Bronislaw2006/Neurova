package com.neurova.domain.repository

import com.neurova.domain.model.Conversation
import com.neurova.domain.model.Message
import kotlinx.coroutines.flow.Flow

interface ChatRepository {
    fun getConversationsForUser(userId: String): Flow<List<Conversation>>
    fun getMessagesForConversation(conversationId: String): Flow<List<Message>>
    suspend fun sendMessage(
        conversationId: String,
        senderId: String,
        senderName: String,
        text: String,
        isFromMe: Boolean,
        attachmentName: String? = null
    ): Message
    suspend fun sendAiChatMessage(userMessage: String): Message
    fun getAiChatHistory(): Flow<List<Message>>
}
