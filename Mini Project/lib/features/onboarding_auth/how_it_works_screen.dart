import 'package:flutter/material.dart';
import '../../core/theme/app_colors.dart';
import '../../shared/widgets/neurova_button.dart';

class HowItWorksScreen extends StatelessWidget {
  final VoidCallback onContinue;
  final VoidCallback onBack;

  const HowItWorksScreen({
    super.key,
    required this.onContinue,
    required this.onBack,
  });

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      backgroundColor: AppColors.cream,
      appBar: AppBar(
        leading: IconButton(
          icon: const Icon(Icons.arrow_back_rounded, color: AppColors.navy),
          onPressed: onBack,
        ),
        title: const Text('How Neurova Works'),
      ),
      body: SafeArea(
        child: Padding(
          padding: const EdgeInsets.symmetric(horizontal: 24, vertical: 16),
          child: Column(
            crossAxisAlignment: CrossAxisAlignment.start,
            children: [
              const Text(
                'Your Journey to Balance',
                style: TextStyle(
                  fontSize: 24,
                  fontWeight: FontWeight.bold,
                  color: AppColors.navy,
                ),
              ),
              const SizedBox(height: 8),
              const Text(
                'A transparent, step-by-step approach linking self-reflection to clinical care.',
                style: TextStyle(
                  fontSize: 13,
                  color: AppColors.textSecondary,
                ),
              ),
              const SizedBox(height: 28),

              Expanded(
                child: ListView(
                  children: const [
                    _StepCard(
                      stepNumber: '1',
                      title: 'Track Daily Wellbeing',
                      description: 'Log moods, emotional tags, and sleep habits in 30 seconds every morning.',
                      color: AppColors.peach,
                    ),
                    SizedBox(height: 16),
                    _StepCard(
                      stepNumber: '2',
                      title: 'Take Clinical Screenings',
                      description: 'Complete validated questionnaires like PHQ-9 (depression) and GAD-7 (anxiety).',
                      color: AppColors.sky,
                    ),
                    SizedBox(height: 16),
                    _StepCard(
                      stepNumber: '3',
                      title: 'Receive AI Pattern Summaries',
                      description: 'Automatic scoring, trend insights, and instant calming exercises with crisis detection.',
                      color: AppColors.lavender,
                    ),
                    SizedBox(height: 16),
                    _StepCard(
                      stepNumber: '4',
                      title: 'Connect with Certified Professionals',
                      description: 'Book online video sessions with psychologists who review your data beforehand.',
                      color: AppColors.sageLight,
                    ),
                  ],
                ),
              ),

              const SizedBox(height: 16),
              NeurovaButton(
                text: 'Enter Dashboard',
                onClick: onContinue,
              ),
            ],
          ),
        ),
      ),
    );
  }
}

class _StepCard extends StatelessWidget {
  final String stepNumber;
  final String title;
  final String description;
  final Color color;

  const _StepCard({
    required this.stepNumber,
    required this.title,
    required this.description,
    required this.color,
  });

  @override
  Widget build(BuildContext context) {
    return Container(
      padding: const EdgeInsets.all(18),
      decoration: BoxDecoration(
        color: Colors.white,
        borderRadius: BorderRadius.circular(20),
        border: Border.all(color: AppColors.border),
      ),
      child: Row(
        crossAxisAlignment: CrossAxisAlignment.start,
        children: [
          Container(
            width: 36,
            height: 36,
            decoration: BoxDecoration(
              color: color,
              shape: BoxShape.circle,
            ),
            alignment: Alignment.center,
            child: Text(
              stepNumber,
              style: const TextStyle(
                fontSize: 16,
                fontWeight: FontWeight.bold,
                color: AppColors.navy,
              ),
            ),
          ),
          const SizedBox(width: 14),
          Expanded(
            child: Column(
              crossAxisAlignment: CrossAxisAlignment.start,
              children: [
                Text(
                  title,
                  style: const TextStyle(
                    fontSize: 15,
                    fontWeight: FontWeight.bold,
                    color: AppColors.navy,
                  ),
                ),
                const SizedBox(height: 4),
                Text(
                  description,
                  style: const TextStyle(
                    fontSize: 12,
                    color: AppColors.textSecondary,
                    height: 1.4,
                  ),
                ),
              ],
            ),
          ),
        ],
      ),
    );
  }
}
