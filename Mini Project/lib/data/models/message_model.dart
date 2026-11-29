class ChatMessage {
  final String id;
  final String conversationId;
  final String senderId;
  final String senderName;
  final String text;
  final DateTime timestamp;
  final String timeFormatted;
  final bool isFromMe;
  final String? attachmentName;
  final String? attachmentSize;

  const ChatMessage({
    required this.id,
    required this.conversationId,
    required this.senderId,
    required this.senderName,
    required this.text,
    required this.timestamp,
    required this.timeFormatted,
    required this.isFromMe,
    this.attachmentName,
    this.attachmentSize,
  });
}

class Conversation {
  final String id;
  final String userId;
  final String userName;
  final String professionalId;
  final String professionalName;
  final String professionalTitle;
  final String lastMessage;
  final String timestampFormatted;
  final int unreadCount;

  const Conversation({
    required this.id,
    required this.userId,
    required this.userName,
    required this.professionalId,
    required this.professionalName,
    required this.professionalTitle,
    required this.lastMessage,
    required this.timestampFormatted,
    this.unreadCount = 0,
  });
}
