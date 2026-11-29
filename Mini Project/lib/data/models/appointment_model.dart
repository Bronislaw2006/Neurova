enum AppointmentType {
  online,
  inPerson;

  String get displayName => this == AppointmentType.online ? 'Video Consultation' : 'In-person Consultation';
}

enum AppointmentStatus {
  upcoming,
  completed,
  cancelled;

  String get displayName {
    switch (this) {
      case AppointmentStatus.upcoming:
        return 'Upcoming';
      case AppointmentStatus.completed:
        return 'Completed';
      case AppointmentStatus.cancelled:
        return 'Cancelled';
    }
  }
}

class AppointmentModel {
  final String id;
  final String userId;
  final String userName;
  final String professionalId;
  final String professionalName;
  final String professionalTitle;
  final String dateString;
  final String timeSlot;
  final AppointmentType type;
  final AppointmentStatus status;
  final String notes;
  final String meetLink;
  final bool shareAssessments;

  const AppointmentModel({
    required this.id,
    required this.userId,
    required this.userName,
    required this.professionalId,
    required this.professionalName,
    required this.professionalTitle,
    required this.dateString,
    required this.timeSlot,
    this.type = AppointmentType.online,
    this.status = AppointmentStatus.upcoming,
    this.notes = '',
    this.meetLink = 'https://meet.neurova.app/session-842',
    this.shareAssessments = true,
  });

  AppointmentModel copyWith({
    String? id,
    String? userId,
    String? userName,
    String? professionalId,
    String? professionalName,
    String? professionalTitle,
    String? dateString,
    String? timeSlot,
    AppointmentType? type,
    AppointmentStatus? status,
    String? notes,
    String? meetLink,
    bool? shareAssessments,
  }) {
    return AppointmentModel(
      id: id ?? this.id,
      userId: userId ?? this.userId,
      userName: userName ?? this.userName,
      professionalId: professionalId ?? this.professionalId,
      professionalName: professionalName ?? this.professionalName,
      professionalTitle: professionalTitle ?? this.professionalTitle,
      dateString: dateString ?? this.dateString,
      timeSlot: timeSlot ?? this.timeSlot,
      type: type ?? this.type,
      status: status ?? this.status,
      notes: notes ?? this.notes,
      meetLink: meetLink ?? this.meetLink,
      shareAssessments: shareAssessments ?? this.shareAssessments,
    );
  }
}
