class NotificationModel {
  final String id;
  final String userId;
  final String title;
  final String message;
  final String timeFormatted;
  final bool isRead;

  const NotificationModel({
    required this.id,
    required this.userId,
    required this.title,
    required this.message,
    required this.timeFormatted,
    this.isRead = false,
  });

  NotificationModel copyWith({
    String? id,
    String? userId,
    String? title,
    String? message,
    String? timeFormatted,
    bool? isRead,
  }) {
    return NotificationModel(
      id: id ?? this.id,
      userId: userId ?? this.userId,
      title: title ?? this.title,
      message: message ?? this.message,
      timeFormatted: timeFormatted ?? this.timeFormatted,
      isRead: isRead ?? this.isRead,
    );
  }
}
