enum AssessmentCategory {
  all,
  depression,
  anxiety,
  stress,
  sleep,
  wellbeing;

  String get displayName {
    switch (this) {
      case AssessmentCategory.all:
        return 'All';
      case AssessmentCategory.depression:
        return 'Depression';
      case AssessmentCategory.anxiety:
        return 'Anxiety';
      case AssessmentCategory.stress:
        return 'Stress';
      case AssessmentCategory.sleep:
        return 'Sleep';
      case AssessmentCategory.wellbeing:
        return 'Wellbeing';
    }
  }
}

enum AssessmentType {
  phq9(
    code: 'PHQ-9',
    title: 'PHQ-9 Assessment',
    subtitle: 'Depression severity screening',
    durationMinutes: '2 mins',
    totalQuestions: 9,
    maxScore: 27,
    category: AssessmentCategory.depression,
    emoji: '😔',
    description:
        'The Patient Health Questionnaire-9 is a globally validated clinical screening tool used to assess symptoms of depression over the past 2 weeks.',
  ),
  gad7(
    code: 'GAD-7',
    title: 'GAD-7 Assessment',
    subtitle: 'Anxiety severity screening',
    durationMinutes: '2 mins',
    totalQuestions: 7,
    maxScore: 21,
    category: AssessmentCategory.anxiety,
    emoji: '🧠',
    description:
        'The Generalized Anxiety Disorder-7 is a standard questionnaire to evaluate anxiety, tension, and persistent worry over the past 2 weeks.',
  ),
  pcl5(
    code: 'PCL-5',
    title: 'Perceived Stress Scale',
    subtitle: 'Stress & coping evaluation',
    durationMinutes: '3 mins',
    totalQuestions: 10,
    maxScore: 40,
    category: AssessmentCategory.stress,
    emoji: '🌿',
    description:
        'Assesses perceived difficulty in coping with daily situations and emotional pressure in the past month.',
  ),
  isi(
    code: 'ISI',
    title: 'Insomnia Severity Index',
    subtitle: 'Sleep quality & disruption',
    durationMinutes: '2 mins',
    totalQuestions: 7,
    maxScore: 28,
    category: AssessmentCategory.sleep,
    emoji: '🌙',
    description:
        'Measures the nature and severity of insomnia symptoms, nighttime awakenings, and daily fatigue impact.',
  ),
  personality(
    code: 'PERSONALITY',
    title: 'Wellbeing & Resilience Check',
    subtitle: 'Self-reflection & cognitive strengths',
    durationMinutes: '3 mins',
    totalQuestions: 10,
    maxScore: 50,
    category: AssessmentCategory.wellbeing,
    emoji: '👤',
    description:
        'Evaluates emotional resilience, conscientiousness, and coping capacity across daily challenges.',
  );

  final String code;
  final String title;
  final String subtitle;
  final String durationMinutes;
  final int totalQuestions;
  final int maxScore;
  final AssessmentCategory category;
  final String emoji;
  final String description;

  const AssessmentType({
    required this.code,
    required this.title,
    required this.subtitle,
    required this.durationMinutes,
    required this.totalQuestions,
    required this.maxScore,
    required this.category,
    required this.emoji,
    required this.description,
  });
}

class QuestionOption {
  final int score;
  final String text;

  const QuestionOption(this.score, this.text);
}

class AssessmentQuestion {
  final int id;
  final AssessmentType assessmentType;
  final int questionNumber;
  final String text;
  final String instruction;
  final List<QuestionOption> options;

  const AssessmentQuestion({
    required this.id,
    required this.assessmentType,
    required this.questionNumber,
    required this.text,
    required this.instruction,
    required this.options,
  });
}

class AssessmentResult {
  final String id;
  final String userId;
  final AssessmentType assessmentType;
  final int score;
  final int maxScore;
  final String severityLevel;
  final String interpretation;
  final int previousScoreDifference;
  final DateTime completedAt;
  final String dateDisplay;

  const AssessmentResult({
    required this.id,
    required this.userId,
    required this.assessmentType,
    required this.score,
    required this.maxScore,
    required this.severityLevel,
    required this.interpretation,
    required this.previousScoreDifference,
    required this.completedAt,
    required this.dateDisplay,
  });
}
