import 'package:flutter/material.dart';
import '../../../core/theme/app_colors.dart';
import '../../../data/models/assessment_model.dart';
import '../../../shared/widgets/neurova_button.dart';

class AssessmentCompletedScreen extends StatelessWidget {
  final AssessmentType assessmentType;
  final VoidCallback onViewResults;
  final VoidCallback onBackToHome;

  const AssessmentCompletedScreen({
    super.key,
    required this.assessmentType,
    required this.onViewResults,
    required this.onBackToHome,
  });

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      backgroundColor: AppColors.cream,
      body: SafeArea(
        child: Padding(
          padding: const EdgeInsets.symmetric(horizontal: 28, vertical: 24),
          child: Column(
            mainAxisAlignment: MainAxisAlignment.spaceBetween,
            children: [
              const SizedBox(height: 20),
              Column(
                children: [
                  Container(
                    width: 90,
                    height: 90,
                    decoration: BoxDecoration(
                      color: AppColors.sageLight,
                      shape: BoxShape.circle,
                      border: Border.all(color: AppColors.sageBorder, width: 2),
                    ),
                    alignment: Alignment.center,
                    child: const Icon(
                      Icons.check_circle_rounded,
                      color: AppColors.sage,
                      size: 56,
                    ),
                  ),
                  const SizedBox(height: 24),
                  Text(
                    '${assessmentType.code}\nCompleted',
                    textAlign: TextAlign.center,
                    style: const TextStyle(
                      fontSize: 26,
                      fontWeight: FontWeight.bold,
                      color: AppColors.navy,
                      height: 1.25,
                    ),
                  ),
                  const SizedBox(height: 12),
                  const Text(
                    'Thank you for taking time to reflect. Your clinical responses have been automatically scored and summarized for your professional profile.',
                    textAlign: TextAlign.center,
                    style: TextStyle(
                      fontSize: 14,
                      color: AppColors.textSecondary,
                      height: 1.5,
                    ),
                  ),
                  const SizedBox(height: 32),

                  Container(
                    padding: const EdgeInsets.all(16),
                    decoration: BoxDecoration(
                      color: Colors.white,
                      borderRadius: BorderRadius.circular(20),
                      border: Border.all(color: AppColors.border),
                    ),
                    child: const Row(
                      children: [
                        Text('🛡️', style: TextStyle(fontSize: 24)),
                        SizedBox(width: 14),
                        Expanded(
                          child: Text(
                            'Confidential & Clinical: Only certified psychologists with your consent will be able to review these detailed responses.',
                            style: TextStyle(fontSize: 12, color: AppColors.navy, height: 1.4),
                          ),
                        ),
                      ],
                    ),
                  ),
                ],
              ),

              Column(
                children: [
                  NeurovaButton(
                    text: 'View Results Overview',
                    onClick: onViewResults,
                  ),
                  const SizedBox(height: 12),
                  NeurovaOutlinedButton(
                    text: 'Back to Home',
                    onClick: onBackToHome,
                  ),
                  const SizedBox(height: 12),
                ],
              ),
            ],
          ),
        ),
      ),
    );
  }
}
