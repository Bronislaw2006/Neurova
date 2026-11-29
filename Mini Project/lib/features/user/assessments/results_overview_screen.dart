import 'package:flutter/material.dart';
import '../../../core/theme/app_colors.dart';
import '../../../data/models/assessment_model.dart';
import '../../../shared/widgets/neurova_button.dart';

class ResultsOverviewScreen extends StatelessWidget {
  final List<AssessmentResult> results;
  final ValueChanged<AssessmentType> onViewDetail;
  final VoidCallback onShareWithDoctor;
  final VoidCallback onBack;

  const ResultsOverviewScreen({
    super.key,
    required this.results,
    required this.onViewDetail,
    required this.onShareWithDoctor,
    required this.onBack,
  });

  @override
  Widget build(BuildContext context) {
    // Look up scores
    final phq = results.firstWhere(
      (r) => r.assessmentType == AssessmentType.phq9,
      orElse: () => AssessmentResult(
        id: '',
        userId: '',
        assessmentType: AssessmentType.phq9,
        score: 9,
        maxScore: 27,
        severityLevel: 'Mild',
        interpretation: 'Mild depressive symptoms noted.',
        previousScoreDifference: -3,
        completedAt: DateTime.now(),
        dateDisplay: 'Oct 10, 2026',
      ),
    );

    final gad = results.firstWhere(
      (r) => r.assessmentType == AssessmentType.gad7,
      orElse: () => AssessmentResult(
        id: '',
        userId: '',
        assessmentType: AssessmentType.gad7,
        score: 12,
        maxScore: 21,
        severityLevel: 'Moderate',
        interpretation: 'Moderate anxiety symptoms noted.',
        previousScoreDifference: 3,
        completedAt: DateTime.now(),
        dateDisplay: 'Oct 10, 2026',
      ),
    );

    final pcl = results.firstWhere(
      (r) => r.assessmentType == AssessmentType.pcl5,
      orElse: () => AssessmentResult(
        id: '',
        userId: '',
        assessmentType: AssessmentType.pcl5,
        score: 16,
        maxScore: 40,
        severityLevel: 'Moderate',
        interpretation: 'Moderate stress indicators.',
        previousScoreDifference: 0,
        completedAt: DateTime.now(),
        dateDisplay: 'Oct 08, 2026',
      ),
    );

    final isi = results.firstWhere(
      (r) => r.assessmentType == AssessmentType.isi,
      orElse: () => AssessmentResult(
        id: '',
        userId: '',
        assessmentType: AssessmentType.isi,
        score: 12,
        maxScore: 28,
        severityLevel: 'Moderate',
        interpretation: 'Subthreshold insomnia noted.',
        previousScoreDifference: -1,
        completedAt: DateTime.now(),
        dateDisplay: 'Oct 07, 2026',
      ),
    );

    return Scaffold(
      backgroundColor: AppColors.cream,
      appBar: AppBar(
        leading: IconButton(
          icon: const Icon(Icons.arrow_back_rounded, color: AppColors.navy),
          onPressed: onBack,
        ),
        title: const Text('Results Overview'),
      ),
      body: SafeArea(
        child: SingleChildScrollView(
          padding: const EdgeInsets.symmetric(horizontal: 20, vertical: 12),
          child: Column(
            crossAxisAlignment: CrossAxisAlignment.start,
            children: [
              const Text(
                'Your Clinical Profile',
                style: TextStyle(
                  fontSize: 22,
                  fontWeight: FontWeight.bold,
                  color: AppColors.navy,
                ),
              ),
              const SizedBox(height: 6),
              const Text(
                'Comprehensive screening scores across emotional, stress, and sleep dimensions.',
                style: TextStyle(fontSize: 13, color: AppColors.textSecondary),
              ),
              const SizedBox(height: 20),

              // 2x2 Grid of Scores (matching Screen 23 in Document Prototype)
              Row(
                children: [
                  Expanded(
                    child: _ScoreCard(
                      title: 'PHQ-9',
                      subtitle: '(Depression)',
                      score: '${phq.score}',
                      severity: phq.severityLevel,
                      badgeColor: const Color(0xFFE0F2FE),
                      badgeTextColor: const Color(0xFF0369A1),
                      icon: '🙂',
                      onTap: () => onViewDetail(AssessmentType.phq9),
                    ),
                  ),
                  const SizedBox(width: 14),
                  Expanded(
                    child: _ScoreCard(
                      title: 'GAD-7',
                      subtitle: '(Anxiety)',
                      score: '${gad.score}',
                      severity: gad.severityLevel,
                      badgeColor: const Color(0xFFFEF3C7),
                      badgeTextColor: const Color(0xFFB45309),
                      icon: '🌿',
                      onTap: () => onViewDetail(AssessmentType.gad7),
                    ),
                  ),
                ],
              ),
              const SizedBox(height: 14),

              Row(
                children: [
                  Expanded(
                    child: _ScoreCard(
                      title: 'PCL-5',
                      subtitle: '(Stress)',
                      score: '${pcl.score}',
                      severity: pcl.severityLevel,
                      badgeColor: const Color(0xFFDCFCE7),
                      badgeTextColor: const Color(0xFF15803D),
                      icon: '📊',
                      onTap: () => onViewDetail(AssessmentType.pcl5),
                    ),
                  ),
                  const SizedBox(width: 14),
                  Expanded(
                    child: _ScoreCard(
                      title: 'ISI',
                      subtitle: '(Insomnia)',
                      score: '${isi.score}',
                      severity: isi.severityLevel,
                      badgeColor: const Color(0xFFEDE9FE),
                      badgeTextColor: const Color(0xFF6D28D9),
                      icon: '🌙',
                      onTap: () => onViewDetail(AssessmentType.isi),
                    ),
                  ),
                ],
              ),
              const SizedBox(height: 24),

              // AI Summary for Doctor Box (matching Screen 23)
              Container(
                padding: const EdgeInsets.all(18),
                decoration: BoxDecoration(
                  color: Colors.white,
                  borderRadius: BorderRadius.circular(22),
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
                  crossAxisAlignment: CrossAxisAlignment.start,
                  children: [
                    const Row(
                      children: [
                        Text('✨', style: TextStyle(fontSize: 20)),
                        SizedBox(width: 10),
                        Text(
                          'AI SUMMARY FOR DOCTOR',
                          style: TextStyle(
                            fontSize: 12,
                            fontWeight: FontWeight.bold,
                            letterSpacing: 0.8,
                            color: AppColors.lavenderDark,
                          ),
                        ),
                      ],
                    ),
                    const SizedBox(height: 10),
                    const Text(
                      'Data compiled for your professional clinical review.\n\n'
                      '• Elevated anxiety noted in recent weeks (GAD-7: 12, Moderate) compared to baseline.\n'
                      '• Sleep disruptions (averaging 5.5h) heavily correlate with reported mood dips on Tuesdays and Wednesdays post-work hours.\n'
                      '• Patient engaged with 4-7-8 breathing technique with positive subjective calming response.',
                      style: TextStyle(
                        fontSize: 13,
                        color: AppColors.navy,
                        height: 1.5,
                      ),
                    ),
                    const SizedBox(height: 16),
                    NeurovaButton(
                      text: 'Share with Professional',
                      onClick: onShareWithDoctor,
                    ),
                  ],
                ),
              ),
              const SizedBox(height: 20),
            ],
          ),
        ),
      ),
    );
  }
}

class _ScoreCard extends StatelessWidget {
  final String title;
  final String subtitle;
  final String score;
  final String severity;
  final Color badgeColor;
  final Color badgeTextColor;
  final String icon;
  final VoidCallback onTap;

  const _ScoreCard({
    required this.title,
    required this.subtitle,
    required this.score,
    required this.severity,
    required this.badgeColor,
    required this.badgeTextColor,
    required this.icon,
    required this.onTap,
  });

  @override
  Widget build(BuildContext context) {
    return InkWell(
      onTap: onTap,
      borderRadius: BorderRadius.circular(20),
      child: Container(
        padding: const EdgeInsets.all(16),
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
                    Text(title, style: const TextStyle(fontSize: 16, fontWeight: FontWeight.bold, color: AppColors.navy)),
                    const SizedBox(width: 4),
                    Text(subtitle, style: const TextStyle(fontSize: 11, color: AppColors.textSecondary)),
                  ],
                ),
                Text(icon, style: const TextStyle(fontSize: 18)),
              ],
            ),
            const SizedBox(height: 12),
            Row(
              crossAxisAlignment: CrossAxisAlignment.baseline,
              textBaseline: TextBaseline.alphabetic,
              children: [
                Text(
                  score,
                  style: const TextStyle(
                    fontSize: 28,
                    fontWeight: FontWeight.bold,
                    color: AppColors.navy,
                  ),
                ),
                const SizedBox(width: 4),
                const Text('pts', style: TextStyle(fontSize: 12, color: AppColors.textHint)),
              ],
            ),
            const SizedBox(height: 8),
            Container(
              padding: const EdgeInsets.symmetric(horizontal: 10, vertical: 4),
              decoration: BoxDecoration(
                color: badgeColor,
                borderRadius: BorderRadius.circular(10),
              ),
              child: Text(
                severity,
                style: TextStyle(
                  fontSize: 11,
                  fontWeight: FontWeight.bold,
                  color: badgeTextColor,
                ),
              ),
            ),
          ],
        ),
      ),
    );
  }
}
