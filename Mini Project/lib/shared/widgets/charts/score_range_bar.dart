import 'package:flutter/material.dart';
import '../../../core/theme/app_colors.dart';

class ScoreRangeBar extends StatelessWidget {
  final int score;
  final int maxScore;
  final List<(String, int, int)> ranges; // label, min, max

  const ScoreRangeBar({
    super.key,
    required this.score,
    required this.maxScore,
    required this.ranges,
  });

  @override
  Widget build(BuildContext context) {
    const bandColors = [
      Color(0xFF81C784), // Minimal green
      Color(0xFFFFD54F), // Mild yellow
      Color(0xFFFFB74D), // Moderate orange
      Color(0xFFFF8A65), // Moderately severe
      Color(0xFFE57373), // Severe red
    ];

    return Column(
      crossAxisAlignment: CrossAxisAlignment.start,
      children: [
        // Colored Multi-segment Bar
        ClipRRect(
          borderRadius: BorderRadius.circular(12),
          child: SizedBox(
            height: 12,
            child: Row(
              children: List.generate(ranges.length, (index) {
                final range = ranges[index];
                final weight = (range.$3 - range.$2 + 1).toDouble();
                final color = bandColors[index % bandColors.length];

                return Expanded(
                  flex: weight.toInt(),
                  child: Container(color: color),
                );
              }),
            ),
          ),
        ),
        const SizedBox(height: 8),

        // Range Labels
        Row(
          mainAxisAlignment: MainAxisAlignment.spaceBetween,
          children: ranges.map((r) {
            return Column(
              children: [
                Text(
                  r.$1,
                  style: const TextStyle(
                    fontSize: 10,
                    fontWeight: FontWeight.w600,
                    color: AppColors.textSecondary,
                  ),
                ),
                Text(
                  '(${r.$2}-${r.$3})',
                  style: const TextStyle(
                    fontSize: 9,
                    color: AppColors.textHint,
                  ),
                ),
              ],
            );
          }).toList(),
        ),
      ],
    );
  }
}
