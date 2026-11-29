import 'package:flutter/material.dart';
import '../../core/theme/app_colors.dart';
import '../../shared/widgets/botanical_emblem.dart';
import '../../shared/widgets/neurova_button.dart';

class WelcomeScreen extends StatelessWidget {
  final VoidCallback onContinue;
  final VoidCallback onBack;

  const WelcomeScreen({
    super.key,
    required this.onContinue,
    required this.onBack,
  });

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      backgroundColor: AppColors.cream,
      body: SafeArea(
        child: Padding(
          padding: const EdgeInsets.symmetric(horizontal: 24, vertical: 20),
          child: Column(
            crossAxisAlignment: CrossAxisAlignment.start,
            children: [
              IconButton(
                icon: const Icon(Icons.arrow_back_rounded, color: AppColors.navy),
                onPressed: onBack,
              ),
              const SizedBox(height: 16),
              const Center(
                child: BotanicalEmblem(size: 48, leafColor: AppColors.sage),
              ),
              const SizedBox(height: 20),
              const Text(
                'Welcome to\nNEUROVA',
                style: TextStyle(
                  fontSize: 30,
                  fontWeight: FontWeight.bold,
                  color: AppColors.navy,
                  height: 1.2,
                ),
              ),
              const SizedBox(height: 12),
              const Text(
                'A safe digital space where personal daily check-ins, standardized psychological screenings, and certified mental health professionals meet.',
                style: TextStyle(
                  fontSize: 14,
                  color: AppColors.textSecondary,
                  height: 1.5,
                ),
              ),
              const SizedBox(height: 28),

              // Value Highlights
              Expanded(
                child: ListView(
                  children: const [
                    _FeatureTile(
                      icon: '🌱',
                      title: 'Mindful Daily Tracking',
                      description: 'Log your mood, sleep, and emotional triggers with gentle daily prompts.',
                    ),
                    SizedBox(height: 16),
                    _FeatureTile(
                      icon: '📊',
                      title: 'Standardized Screenings',
                      description: 'Take validated PHQ-9, GAD-7, and PCL-5 clinical scales with automatic scoring.',
                    ),
                    SizedBox(height: 16),
                    _FeatureTile(
                      icon: '🤖',
                      title: 'Safe AI Guide',
                      description: 'Trained to suggest evidence-based coping tools, breathing exercises, and instant crisis triage.',
                    ),
                    SizedBox(height: 16),
                    _FeatureTile(
                      icon: '👩‍⚕️',
                      title: 'Licensed Psychologists',
                      description: 'Human clinical oversight with secure appointments, live video sessions, and SOAP notes.',
                    ),
                  ],
                ),
              ),

              const SizedBox(height: 16),
              NeurovaButton(
                text: 'Continue',
                onClick: onContinue,
              ),
            ],
          ),
        ),
      ),
    );
  }
}

class _FeatureTile extends StatelessWidget {
  final String icon;
  final String title;
  final String description;

  const _FeatureTile({
    required this.icon,
    required this.title,
    required this.description,
  });

  @override
  Widget build(BuildContext context) {
    return Container(
      padding: const EdgeInsets.all(16),
      decoration: BoxDecoration(
        color: Colors.white,
        borderRadius: BorderRadius.circular(18),
        border: Border.all(color: AppColors.border),
      ),
      child: Row(
        crossAxisAlignment: CrossAxisAlignment.start,
        children: [
          Container(
            width: 44,
            height: 44,
            decoration: BoxDecoration(
              color: AppColors.sageLight,
              borderRadius: BorderRadius.circular(12),
            ),
            alignment: Alignment.center,
            child: Text(icon, style: const TextStyle(fontSize: 22)),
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
