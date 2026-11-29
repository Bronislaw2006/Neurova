import 'package:flutter/material.dart';
import '../../core/theme/app_colors.dart';
import '../../data/models/assessment_model.dart';

class AdminAssessmentsScreen extends StatelessWidget {
  final VoidCallback onBack;

  const AdminAssessmentsScreen({super.key, required this.onBack});

  @override
  Widget build(BuildContext context) {
    const scales = AssessmentType.values;

    return Scaffold(
      backgroundColor: AppColors.cream,
      appBar: AppBar(
        leading: IconButton(
          icon: const Icon(Icons.arrow_back_rounded, color: AppColors.navy),
          onPressed: onBack,
        ),
        title: const Text('Clinical Scale Registry'),
      ),
      body: SafeArea(
        child: ListView.separated(
          padding: const EdgeInsets.symmetric(horizontal: 20, vertical: 16),
          itemCount: scales.length,
          separatorBuilder: (_, __) => const SizedBox(height: 12),
          itemBuilder: (context, index) {
            final a = scales[index];
            return Container(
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
                      Row(
                        children: [
                          Text(a.emoji, style: const TextStyle(fontSize: 22)),
                          const SizedBox(width: 10),
                          Text(
                            a.code,
                            style: const TextStyle(fontSize: 16, fontWeight: FontWeight.bold, color: AppColors.navy),
                          ),
                        ],
                      ),
                      Container(
                        padding: const EdgeInsets.symmetric(horizontal: 8, vertical: 2),
                        decoration: BoxDecoration(
                          color: AppColors.sageLight,
                          borderRadius: BorderRadius.circular(8),
                        ),
                        child: const Text('v2.4 Active', style: TextStyle(fontSize: 10, fontWeight: FontWeight.bold, color: AppColors.sage)),
                      ),
                    ],
                  ),
                  const SizedBox(height: 6),
                  Text(a.title, style: const TextStyle(fontSize: 13, fontWeight: FontWeight.w600, color: AppColors.textPrimary)),
                  const SizedBox(height: 4),
                  Text(a.description, style: const TextStyle(fontSize: 12, color: AppColors.textSecondary, height: 1.4)),
                  const Divider(height: 20),
                  Row(
                    mainAxisAlignment: MainAxisAlignment.spaceBetween,
                    children: [
                      Text('${a.totalQuestions} Questions • Max Score: ${a.maxScore}', style: const TextStyle(fontSize: 11, color: AppColors.textHint)),
                      const Text('Standard Scoring Band', style: TextStyle(fontSize: 11, fontWeight: FontWeight.bold, color: AppColors.teal)),
                    ],
                  ),
                ],
              ),
            );
          },
        ),
      ),
    );
  }
}
