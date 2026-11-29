import 'package:flutter/material.dart';
import '../../core/theme/app_colors.dart';

enum MoodType {
  veryLow(emoji: '😔', label: 'Very Low', score: 1, color: AppColors.moodVeryLow),
  low(emoji: '😕', label: 'Low', score: 2, color: AppColors.moodLow),
  okay(emoji: '😐', label: 'Okay', score: 3, color: AppColors.moodOkay),
  good(emoji: '🙂', label: 'Good', score: 4, color: AppColors.moodGood),
  great(emoji: '😄', label: 'Great', score: 5, color: AppColors.moodGreat);

  final String emoji;
  final String label;
  final int score;
  final Color color;

  const MoodType({
    required this.emoji,
    required this.label,
    required this.score,
    required this.color,
  });
}

class MoodEntry {
  final String id;
  final String userId;
  final DateTime date;
  final String dateString;
  final MoodType mood;
  final List<String> tags; // e.g. "Calm", "Anxious", "Joyful"
  final String note;
  final int energyLevel; // 1-5

  const MoodEntry({
    required this.id,
    required this.userId,
    required this.date,
    required this.dateString,
    required this.mood,
    this.tags = const [],
    this.note = '',
    this.energyLevel = 3,
  });
}
