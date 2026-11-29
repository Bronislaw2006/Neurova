import 'package:flutter/material.dart';
import '../../../core/theme/app_colors.dart';
import '../../../data/models/assessment_model.dart';
import '../../../shared/widgets/charts/score_range_bar.dart';
import '../../../shared/widgets/neurova_button.dart';

class AssessmentDetailScreen extends StatelessWidget {
  final AssessmentResult result;
  final VoidCallback onRetake;
  final VoidCallback onConsultDoctor;
  final VoidCallback onBack;

  const AssessmentDetailScreen({
    super.key,
    required this.result,
    required this.onRetake,
    required this.onConsultDoctor,
    required this.onBack,
  });

  @override
  Widget build(BuildContext context) {
    final type = result.assessmentType;

    // Define standard ranges
    List<(String, int, int)> ranges;
    switch (type) {
      case AssessmentType.phq9:
        ranges = const [
          ('Minimal', 0, 4),
          ('Mild', 5, 9),
          ('Moderate', 10, 14),
          ('Mod. Severe', 15, 19),
          ('Severe', 20, 27),
        ];
        break;
      case AssessmentType.gad7:
        ranges = const [
          ('Minimal', 0, 4),
          ('Mild', 5, 9),
          ('Moderate', 10, 14),
          ('Severe', 15, 21),
        ];
        break;
      case AssessmentType.pcl5:
        ranges = const [
          ('Low', 0, 13),
          ('Moderate', 14, 26),
          ('High', 27, 40),
        ];
        break;
      default:
        ranges = const [
          ('Low', 0, 7),
          ('Subthreshold', 8, 14),
          ('Moderate', 15, 21),
          ('Severe', 22, 28),
        ];
    }

    return Scaffold(
      backgroundColor: AppColors.cream,
      appBar: AppBar(
        leading: IconButton(
          icon: const Icon(Icons.arrow_back_rounded, color: AppColors.navy),
          onPressed: onBack,
        ),
        title: Text('${type.code} Detailed Breakdown'),
      ),
      body: SafeArea(
        child: SingleChildScrollView(
          padding: const EdgeInsets.symmetric(horizontal: 20, vertical: 12),
          child: Column(
            crossAxisAlignment: CrossAxisAlignment.start,
            children: [
              // Score Header Banner
              Container(
                width: double.infinity,
                padding: const EdgeInsets.all(22),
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
                    Row(
                      mainAxisAlignment: MainAxisAlignment.spaceBetween,
                      children: [
                        Column(
                          crossAxisAlignment: CrossAxisAlignment.start,
                          children: [
                            Text(
                              type.title,
                              style: const TextStyle(
                                fontSize: 16,
                                fontWeight: FontWeight.bold,
                                color: AppColors.navy,
                              ),
                            ),
                            Text(
                              'Completed on ${result.dateDisplay}',
                              style: const TextStyle(fontSize: 12, color: AppColors.textSecondary),
                            ),
                          ],
                        ),
                        Container(
                          padding: const EdgeInsets.symmetric(horizontal: 12, vertical: 6),
                          decoration: BoxDecoration(
                            color: AppColors.sky,
                            borderRadius: BorderRadius.circular(14),
                          ),
                          child: Text(
                            result.severityLevel,
                            style: const TextStyle(
                              fontSize: 13,
                              fontWeight: FontWeight.bold,
                              color: AppColors.skyDark,
                            ),
                          ),
                        ),
                      ],
                    ),
                    const SizedBox(height: 20),
                    Row(
                      mainAxisAlignment: MainAxisAlignment.center,
                      crossAxisAlignment: CrossAxisAlignment.baseline,
                      textBaseline: TextBaseline.alphabetic,
                      children: [
                        Text(
                          '${result.score}',
                          style: const TextStyle(
                            fontSize: 48,
                            fontWeight: FontWeight.bold,
                            color: AppColors.navy,
                          ),
                        ),
                        Text(
                          ' / ${result.maxScore}',
                          style: const TextStyle(
                            fontSize: 18,
                            fontWeight: FontWeight.w600,
                            color: AppColors.textHint,
                          ),
                        ),
                      ],
                    ),
                    const SizedBox(height: 8),
                    Row(
                      mainAxisAlignment: MainAxisAlignment.center,
                      children: [
                        Icon(
                          result.previousScoreDifference <= 0
                              ? Icons.trending_down_rounded
                              : Icons.trending_up_rounded,
                          size: 18,
                          color: result.previousScoreDifference <= 0
                              ? AppColors.success
                              : AppColors.error,
                        ),
                        const SizedBox(width: 4),
                        Text(
                          '${result.previousScoreDifference.abs()} pts ${result.previousScoreDifference <= 0 ? 'lower' : 'higher'} than previous intake',
                          style: TextStyle(
                            fontSize: 12,
                            fontWeight: FontWeight.w600,
                            color: result.previousScoreDifference <= 0
                                ? AppColors.success
                                : AppColors.error,
                          ),
                        ),
                      ],
                    ),
                    const SizedBox(height: 24),

                    // Range Bar
                    ScoreRangeBar(
                      score: result.score,
                      maxScore: result.maxScore,
                      ranges: ranges,
                    ),
                  ],
                ),
              ),
              const SizedBox(height: 20),

              // Clinical Interpretation Card
              Container(
                padding: const EdgeInsets.all(20),
                decoration: BoxDecoration(
                  color: Colors.white,
                  borderRadius: BorderRadius.circular(22),
                  border: Border.all(color: AppColors.border),
                ),
                child: Column(
                  crossAxisAlignment: CrossAxisAlignment.start,
                  children: [
                    const Row(
                      children: [
                        Text('📋', style: TextStyle(fontSize: 20)),
                        SizedBox(width: 10),
                        Text(
                          'Clinical Interpretation',
                          style: TextStyle(
                            fontSize: 15,
                            fontWeight: FontWeight.bold,
                            color: AppColors.navy,
                          ),
                        ),
                      ],
                    ),
                    const SizedBox(height: 10),
                    Text(
                      result.interpretation,
                      style: const TextStyle(
                        fontSize: 13,
                        color: AppColors.textPrimary,
                        height: 1.5,
                      ),
                    ),
                  ],
                ),
              ),
              const SizedBox(height: 20),

              // Action Buttons
              NeurovaButton(
                text: 'Consult Dr. Ananya Rao',
                onClick: onConsultDoctor,
              ),
              const SizedBox(height: 12),
              NeurovaOutlinedButton(
                text: 'Retake Assessment',
                onClick: onRetake,
              ),
              const SizedBox(height: 16),
            ],
          ),
        ),
      ),
    );
  }
}
