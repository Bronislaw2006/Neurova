import 'package:flutter/material.dart';
import '../../../core/theme/app_colors.dart';
import '../../../shared/widgets/neurova_button.dart';

class AiGuideLandingScreen extends StatelessWidget {
  final VoidCallback onStartChat;
  final VoidCallback onExploreBreathing;
  final VoidCallback onOpenHandoff;
  final VoidCallback onBack;

  const AiGuideLandingScreen({
    super.key,
    required this.onStartChat,
    required this.onExploreBreathing,
    required this.onOpenHandoff,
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
        title: const Text('NEUROVA AI Guide'),
      ),
      body: SafeArea(
        child: SingleChildScrollView(
          padding: const EdgeInsets.symmetric(horizontal: 20, vertical: 12),
          child: Column(
            crossAxisAlignment: CrossAxisAlignment.start,
            children: [
              // Hero Greeting Card (matching prototype Screen 30)
              Container(
                padding: const EdgeInsets.all(22),
                decoration: BoxDecoration(
                  color: Colors.white,
                  borderRadius: BorderRadius.circular(26),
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
                    Row(
                      children: [
                        const Expanded(
                          child: Column(
                            crossAxisAlignment: CrossAxisAlignment.start,
                            children: [
                              Text(
                                "You're\nnot alone",
                                style: TextStyle(
                                  fontSize: 28,
                                  fontWeight: FontWeight.bold,
                                  color: AppColors.navy,
                                  height: 1.2,
                                ),
                              ),
                              SizedBox(height: 8),
                              Text(
                                'Here to listen, support, and help you navigate your emotional wellbeing.',
                                style: TextStyle(
                                  fontSize: 13,
                                  color: AppColors.textSecondary,
                                  height: 1.4,
                                ),
                              ),
                            ],
                          ),
                        ),
                        Container(
                          width: 76,
                          height: 76,
                          decoration: BoxDecoration(
                            color: AppColors.lavender,
                            borderRadius: BorderRadius.circular(20),
                          ),
                          alignment: Alignment.center,
                          child: const Text('✨', style: TextStyle(fontSize: 36)),
                        ),
                      ],
                    ),
                    const SizedBox(height: 22),
                    NeurovaButton(
                      text: 'Start a Conversation',
                      onClick: onStartChat,
                    ),
                    const SizedBox(height: 10),
                    NeurovaOutlinedButton(
                      text: 'Interactive Grounding & Breathing',
                      onClick: onExploreBreathing,
                    ),
                  ],
                ),
              ),
              const SizedBox(height: 24),

              // Connect with Professional Card (Screen 32 Handoff)
              InkWell(
                onTap: onOpenHandoff,
                borderRadius: BorderRadius.circular(22),
                child: Container(
                  padding: const EdgeInsets.all(18),
                  decoration: BoxDecoration(
                    color: AppColors.peach.withValues(alpha: 0.6),
                    borderRadius: BorderRadius.circular(22),
                    border: Border.all(color: const Color(0xFFFEE2E2)),
                  ),
                  child: const Row(
                    children: [
                      Text('🤝', style: TextStyle(fontSize: 28)),
                      SizedBox(width: 14),
                      Expanded(
                        child: Column(
                          crossAxisAlignment: CrossAxisAlignment.start,
                          children: [
                            Text(
                              'Connect with a Professional',
                              style: TextStyle(
                                fontSize: 15,
                                fontWeight: FontWeight.bold,
                                color: AppColors.navy,
                              ),
                            ),
                            SizedBox(height: 4),
                            Text(
                              'Your AI summary indicates it might be a good time to speak with a clinical psychologist.',
                              style: TextStyle(fontSize: 12, color: AppColors.navy, height: 1.35),
                            ),
                          ],
                        ),
                      ),
                      Icon(Icons.chevron_right_rounded, color: AppColors.navy),
                    ],
                  ),
                ),
              ),
              const SizedBox(height: 24),

              // Explore Topics
              const Text(
                'Explore Coping Topics',
                style: TextStyle(
                  fontSize: 16,
                  fontWeight: FontWeight.bold,
                  color: AppColors.navy,
                ),
              ),
              const SizedBox(height: 12),

              Wrap(
                spacing: 10,
                runSpacing: 10,
                children: [
                  _buildTopicChip('🌬️ 4-7-8 Breathing', onStartChat),
                  _buildTopicChip('🧠 Exam Anxiety', onStartChat),
                  _buildTopicChip('🌙 Sleep Hygiene', onStartChat),
                  _buildTopicChip('🧘 Sensory Grounding', onStartChat),
                  _buildTopicChip('📝 Cognitive Reframing', onStartChat),
                  _buildTopicChip('💼 Workplace Burnout', onStartChat),
                ],
              ),
            ],
          ),
        ),
      ),
    );
  }

  Widget _buildTopicChip(String label, VoidCallback onTap) {
    return InkWell(
      onTap: onTap,
      borderRadius: BorderRadius.circular(20),
      child: Container(
        padding: const EdgeInsets.symmetric(horizontal: 16, vertical: 10),
        decoration: BoxDecoration(
          color: Colors.white,
          borderRadius: BorderRadius.circular(20),
          border: Border.all(color: AppColors.border),
        ),
        child: Text(
          label,
          style: const TextStyle(
            fontSize: 13,
            fontWeight: FontWeight.w600,
            color: AppColors.navy,
          ),
        ),
      ),
    );
  }
}
