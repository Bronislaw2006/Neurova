class SessionNote {
  final String id;
  final String patientId;
  final String patientName;
  final int patientAge;
  final String professionalId;
  final String dateDisplay;
  final String timeDisplay;
  final String type;
  final String subjective;
  final String objective;
  final String assessment;
  final String plan;
  final List<String> keyThemes;
  final bool isDraft;

  const SessionNote({
    required this.id,
    required this.patientId,
    required this.patientName,
    required this.patientAge,
    required this.professionalId,
    required this.dateDisplay,
    required this.timeDisplay,
    this.type = 'Online Video',
    required this.subjective,
    required this.objective,
    required this.assessment,
    required this.plan,
    this.keyThemes = const [],
    this.isDraft = false,
  });

  SessionNote copyWith({
    String? id,
    String? patientId,
    String? patientName,
    int? patientAge,
    String? professionalId,
    String? dateDisplay,
    String? timeDisplay,
    String? type,
    String? subjective,
    String? objective,
    String? assessment,
    String? plan,
    List<String>? keyThemes,
    bool? isDraft,
  }) {
    return SessionNote(
      id: id ?? this.id,
      patientId: patientId ?? this.patientId,
      patientName: patientName ?? this.patientName,
      patientAge: patientAge ?? this.patientAge,
      professionalId: professionalId ?? this.professionalId,
      dateDisplay: dateDisplay ?? this.dateDisplay,
      timeDisplay: timeDisplay ?? this.timeDisplay,
      type: type ?? this.type,
      subjective: subjective ?? this.subjective,
      objective: objective ?? this.objective,
      assessment: assessment ?? this.assessment,
      plan: plan ?? this.plan,
      keyThemes: keyThemes ?? this.keyThemes,
      isDraft: isDraft ?? this.isDraft,
    );
  }
}

class PlanItem {
  final String id;
  final String title;
  final bool isCompleted;

  const PlanItem({
    required this.id,
    required this.title,
    this.isCompleted = false,
  });

  PlanItem copyWith({String? id, String? title, bool? isCompleted}) {
    return PlanItem(
      id: id ?? this.id,
      title: title ?? this.title,
      isCompleted: isCompleted ?? this.isCompleted,
    );
  }
}

class SupportPlan {
  final String id;
  final String patientId;
  final String patientName;
  final List<PlanItem> goals;
  final List<PlanItem> interventions;
  final String nextReviewDate;
  final String additionalNotes;

  const SupportPlan({
    required this.id,
    required this.patientId,
    required this.patientName,
    required this.goals,
    required this.interventions,
    required this.nextReviewDate,
    this.additionalNotes = '',
  });

  SupportPlan copyWith({
    String? id,
    String? patientId,
    String? patientName,
    List<PlanItem>? goals,
    List<PlanItem>? interventions,
    String? nextReviewDate,
    String? additionalNotes,
  }) {
    return SupportPlan(
      id: id ?? this.id,
      patientId: patientId ?? this.patientId,
      patientName: patientName ?? this.patientName,
      goals: goals ?? this.goals,
      interventions: interventions ?? this.interventions,
      nextReviewDate: nextReviewDate ?? this.nextReviewDate,
      additionalNotes: additionalNotes ?? this.additionalNotes,
    );
  }
}

class ClinicalReport {
  final String id;
  final String patientId;
  final String patientName;
  final String title;
  final String dateDisplay;
  final String summary;
  final List<String> tags;

  const ClinicalReport({
    required this.id,
    required this.patientId,
    required this.patientName,
    required this.title,
    required this.dateDisplay,
    required this.summary,
    this.tags = const [],
  });
}

class ResourceItem {
  final String id;
  final String title;
  final String category;
  final String format; // PDF, Video, Worksheet
  final String duration;
  final String description;

  const ResourceItem({
    required this.id,
    required this.title,
    required this.category,
    required this.format,
    required this.duration,
    required this.description,
  });
}
