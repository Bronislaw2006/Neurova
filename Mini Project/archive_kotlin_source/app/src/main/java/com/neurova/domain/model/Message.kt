package com.neurova.domain.model

data class Conversation(
    val id: String,
    val userId: String,
    val userName: String,
    val professionalId: String,
    val professionalName: String,
    val professionalTitle: String,
    val lastMessage: String,
    val timestampFormatted: String, // e.g. "10:24 AM"
    val unreadCount: Int = 0
)

data class Message(
    val id: String,
    val conversationId: String,
    val senderId: String,
    val senderName: String,
    val text: String,
    val timestamp: Long = System.currentTimeMillis(),
    val timeFormatted: String = "10:04 AM",
    val isFromMe: Boolean = true,
    val attachmentName: String? = null,
    val attachmentSize: String? = null
)
