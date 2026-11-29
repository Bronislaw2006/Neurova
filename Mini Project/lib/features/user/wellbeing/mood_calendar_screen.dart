import 'package:flutter/material.dart';
import '../../../core/theme/app_colors.dart';
import '../../../data/models/mood_model.dart';

class MoodCalendarScreen extends StatefulWidget {
  final List<MoodEntry> moods;
  final VoidCallback onBack;

  const MoodCalendarScreen({
    super.key,
    required this.moods,
    required this.onBack,
  });

  @override
  State<MoodCalendarScreen> createState() => _MoodCalendarScreenState();
}

class _MoodCalendarScreenState extends State<MoodCalendarScreen> {
  int _selectedDay = 12;

  @override
  Widget build(BuildContext context) {
    const daysOfWeek = ['M', 'T', 'W', 'T', 'F', 'S', 'S'];

    return Scaffold(
      backgroundColor: AppColors.cream,
      appBar: AppBar(
        leading: IconButton(
          icon: const Icon(Icons.arrow_back_rounded, color: AppColors.navy),
          onPressed: widget.onBack,
        ),
        title: const Text('Mood History'),
      ),
      body: SafeArea(
        child: SingleChildScrollView(
          padding: const EdgeInsets.symmetric(horizontal: 20, vertical: 12),
          child: Column(
            crossAxisAlignment: CrossAxisAlignment.start,
            children: [
              // Calendar Card
              Container(
                padding: const EdgeInsets.all(20),
                decoration: BoxDecoration(
                  color: Colors.white,
                  borderRadius: BorderRadius.circular(24),
                  border: Border.all(color: AppColors.border),
                  boxShadow: [
                    BoxShadow(
                      color: Colors.black.withValues(alpha: 0.03),
                      blurRadius: 10,
                      offset: const Offset(0, 4),
                    ),
                  ],
                ),
                child: Column(
                  children: [
                    // Month Selector
                    Row(
                      mainAxisAlignment: MainAxisAlignment.spaceBetween,
                      children: [
                        const Text(
                          'October 2026',
                          style: TextStyle(
                            fontSize: 18,
                            fontWeight: FontWeight.bold,
                            color: AppColors.navy,
                          ),
                        ),
                        Row(
                          children: [
                            IconButton(
                              icon: const Icon(Icons.chevron_left_rounded, color: AppColors.navy),
                              onPressed: () {},
                            ),
                            IconButton(
                              icon: const Icon(Icons.chevron_right_rounded, color: AppColors.navy),
                              onPressed: () {},
                            ),
                          ],
                        ),
                      ],
                    ),
                    const SizedBox(height: 12),

                    // Day of Week Header
                    Row(
                      mainAxisAlignment: MainAxisAlignment.spaceAround,
                      children: daysOfWeek.map((d) {
                        return SizedBox(
                          width: 38,
                          child: Center(
                            child: Text(
                              d,
                              style: const TextStyle(
                                fontSize: 13,
                                fontWeight: FontWeight.bold,
                                color: AppColors.textSecondary,
                              ),
                            ),
                          ),
                        );
                      }).toList(),
                    ),
                    const SizedBox(height: 12),

                    // Calendar Grid (31 days)
                    Wrap(
                      spacing: 6,
                      runSpacing: 8,
                      children: List.generate(31, (index) {
                        final dayNumber = index + 1;
                        final isSelected = dayNumber == _selectedDay;

                        // Mock color assignment for days
                        Color? moodColor;
                        if (dayNumber >= 6 && dayNumber <= 12) {
                          final moodList = [
                            AppColors.moodGood,
                            AppColors.moodOkay,
                            AppColors.moodGreat,
                            AppColors.moodGood,
                            AppColors.moodLow,
                            AppColors.moodOkay,
                            AppColors.moodGood,
                          ];
                          moodColor = moodList[dayNumber - 6];
                        }

                        return InkWell(
                          onTap: () => setState(() => _selectedDay = dayNumber),
                          borderRadius: BorderRadius.circular(16),
                          child: Container(
                            width: 40,
                            height: 48,
                            decoration: BoxDecoration(
                              color: isSelected
                                  ? AppColors.navy
                                  : (moodColor?.withValues(alpha: 0.15) ?? Colors.transparent),
                              borderRadius: BorderRadius.circular(14),
                              border: Border.all(
                                color: isSelected ? AppColors.navy : Colors.transparent,
                                width: 1.5,
                              ),
                            ),
                            child: Column(
                              mainAxisAlignment: MainAxisAlignment.center,
                              children: [
                                Text(
                                  '$dayNumber',
                                  style: TextStyle(
                                    fontSize: 13,
                                    fontWeight: isSelected ? FontWeight.bold : FontWeight.w500,
                                    color: isSelected ? Colors.white : AppColors.textPrimary,
                                  ),
                                ),
                                if (moodColor != null) ...[
                                  const SizedBox(height: 3),
                                  Container(
                                    width: 6,
                                    height: 6,
                                    decoration: BoxDecoration(
                                      color: isSelected ? Colors.white : moodColor,
                                      shape: BoxShape.circle,
                                    ),
                                  ),
                                ],
                              ],
                            ),
                          ),
                        );
                      }),
                    ),
                  ],
                ),
              ),
              const SizedBox(height: 24),

              // Selected Day's Reflection Card (matching Screen 11)
              const Text(
                "Selected Day's Reflection",
                style: TextStyle(
                  fontSize: 16,
                  fontWeight: FontWeight.bold,
                  color: AppColors.navy,
                ),
              ),
              const SizedBox(height: 10),

              Container(
                padding: const EdgeInsets.all(18),
                decoration: BoxDecoration(
                  color: Colors.white,
                  borderRadius: BorderRadius.circular(20),
                  border: Border.all(color: AppColors.border),
                ),
                child: Column(
                  crossAxisAlignment: CrossAxisAlignment.start,
                  children: [
                    Row(
                      mainAxisAlignment: MainAxisAlignment.spaceBetween,
                      children: [
                        Text(
                          'Oct $_selectedDay, 2026',
                          style: const TextStyle(
                            fontSize: 15,
                            fontWeight: FontWeight.bold,
                            color: AppColors.navy,
                          ),
                        ),
                        Container(
                          padding: const EdgeInsets.symmetric(horizontal: 10, vertical: 4),
                          decoration: BoxDecoration(
                            color: AppColors.moodGood.withValues(alpha: 0.2),
                            borderRadius: BorderRadius.circular(12),
                          ),
                          child: const Row(
                            children: [
                              Text('🙂 ', style: TextStyle(fontSize: 12)),
                              Text(
                                'Good',
                                style: TextStyle(
                                  fontSize: 12,
                                  fontWeight: FontWeight.bold,
                                  color: AppColors.moodGood,
                                ),
                              ),
                            ],
                          ),
                        ),
                      ],
                    ),
                    const Divider(height: 20),
                    const Text(
                      'Tags: Calm, Focused',
                      style: TextStyle(fontSize: 12, fontWeight: FontWeight.w600, color: AppColors.teal),
                    ),
                    const SizedBox(height: 6),
                    const Text(
                      '“Feeling slightly better after morning meditation, but dreading the work week.”',
                      style: TextStyle(
                        fontSize: 13,
                        fontStyle: FontStyle.italic,
                        color: AppColors.textPrimary,
                        height: 1.4,
                      ),
                    ),
                  ],
                ),
              ),
            ],
          ),
        ),
      ),
    );
  }
}
