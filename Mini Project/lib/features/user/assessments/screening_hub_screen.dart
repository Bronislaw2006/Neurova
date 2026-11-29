import 'package:flutter/material.dart';
import '../../../core/theme/app_colors.dart';
import '../../../data/models/assessment_model.dart';

class ScreeningHubScreen extends StatefulWidget {
  final ValueChanged<AssessmentType> onSelectAssessment;
  final VoidCallback onBack;

  const ScreeningHubScreen({
    super.key,
    required this.onSelectAssessment,
    required this.onBack,
  });

  @override
  State<ScreeningHubScreen> createState() => _ScreeningHubScreenState();
}

class _ScreeningHubScreenState extends State<ScreeningHubScreen> {
  AssessmentCategory _selectedCategory = AssessmentCategory.all;

  @override
  Widget build(BuildContext context) {
    final categories = AssessmentCategory.values;
    final allAssessments = AssessmentType.values;
    final displayedAssessments = _selectedCategory == AssessmentCategory.all
        ? allAssessments
        : allAssessments.where((a) => a.category == _selectedCategory).toList();

    return Scaffold(
      backgroundColor: AppColors.cream,
      appBar: AppBar(
        leading: IconButton(
          icon: const Icon(Icons.arrow_back_rounded, color: AppColors.navy),
          onPressed: widget.onBack,
        ),
        title: const Text('Clinical Screenings'),
      ),
      body: SafeArea(
        child: SingleChildScrollView(
          padding: const EdgeInsets.symmetric(horizontal: 20, vertical: 12),
          child: Column(
            crossAxisAlignment: CrossAxisAlignment.start,
            children: [
              const Text(
                'Standardized Assessments',
                style: TextStyle(
                  fontSize: 22,
                  fontWeight: FontWeight.bold,
                  color: AppColors.navy,
                ),
              ),
              const SizedBox(height: 6),
              const Text(
                'Complete validated clinical scales to evaluate your emotional health and provide context for your psychologist.',
                style: TextStyle(fontSize: 13, color: AppColors.textSecondary, height: 1.4),
              ),
              const SizedBox(height: 18),

              // Categories Chips (matching Screen 14)
              SingleChildScrollView(
                scrollDirection: Axis.horizontal,
                child: Row(
                  children: categories.map((cat) {
                    final isSelected = _selectedCategory == cat;
                    return Padding(
                      padding: const EdgeInsets.only(right: 8),
                      child: FilterChip(
                        label: Text(cat.displayName),
                        selected: isSelected,
                        onSelected: (_) => setState(() => _selectedCategory = cat),
                        backgroundColor: Colors.white,
                        selectedColor: AppColors.navy,
                        labelStyle: TextStyle(
                          fontSize: 12,
                          fontWeight: isSelected ? FontWeight.bold : FontWeight.w500,
                          color: isSelected ? Colors.white : AppColors.navy,
                        ),
                        shape: RoundedRectangleBorder(
                          borderRadius: BorderRadius.circular(20),
                          side: BorderSide(
                            color: isSelected ? AppColors.navy : AppColors.border,
                          ),
                        ),
                      ),
                    );
                  }).toList(),
                ),
              ),
              const SizedBox(height: 22),

              // Assessment Cards List (matching Screen 14)
              ...displayedAssessments.map((assessment) {
                return Padding(
                  padding: const EdgeInsets.only(bottom: 14),
                  child: _AssessmentHubCard(
                    assessment: assessment,
                    onTap: () => widget.onSelectAssessment(assessment),
                  ),
                );
              }),
            ],
          ),
        ),
      ),
    );
  }
}

class _AssessmentHubCard extends StatelessWidget {
  final AssessmentType assessment;
  final VoidCallback onTap;

  const _AssessmentHubCard({
    required this.assessment,
    required this.onTap,
  });

  @override
  Widget build(BuildContext context) {
    return InkWell(
      onTap: onTap,
      borderRadius: BorderRadius.circular(20),
      child: Container(
        padding: const EdgeInsets.all(18),
        decoration: BoxDecoration(
          color: Colors.white,
          borderRadius: BorderRadius.circular(20),
          border: Border.all(color: AppColors.border),
          boxShadow: [
            BoxShadow(
              color: Colors.black.withValues(alpha: 0.02),
              blurRadius: 8,
              offset: const Offset(0, 3),
            ),
          ],
        ),
        child: Row(
          children: [
            Container(
              width: 52,
              height: 52,
              decoration: BoxDecoration(
                color: AppColors.cream,
                borderRadius: BorderRadius.circular(16),
                border: Border.all(color: AppColors.border),
              ),
              alignment: Alignment.center,
              child: Text(assessment.emoji, style: const TextStyle(fontSize: 26)),
            ),
            const SizedBox(width: 14),
            Expanded(
              child: Column(
                crossAxisAlignment: CrossAxisAlignment.start,
                children: [
                  Row(
                    children: [
                      Text(
                        assessment.code,
                        style: const TextStyle(
                          fontSize: 16,
                          fontWeight: FontWeight.bold,
                          color: AppColors.navy,
                        ),
                      ),
                      const SizedBox(width: 8),
                      Container(
                        padding: const EdgeInsets.symmetric(horizontal: 8, vertical: 2),
                        decoration: BoxDecoration(
                          color: AppColors.sageLight,
                          borderRadius: BorderRadius.circular(8),
                        ),
                        child: Text(
                          assessment.durationMinutes,
                          style: const TextStyle(
                            fontSize: 10,
                            fontWeight: FontWeight.bold,
                            color: AppColors.sage,
                          ),
                        ),
                      ),
                    ],
                  ),
                  const SizedBox(height: 3),
                  Text(
                    assessment.subtitle,
                    style: const TextStyle(
                      fontSize: 12,
                      color: AppColors.textSecondary,
                    ),
                  ),
                  const SizedBox(height: 6),
                  Text(
                    '${assessment.totalQuestions} questions • Score range 0-${assessment.maxScore}',
                    style: const TextStyle(
                      fontSize: 11,
                      color: AppColors.textHint,
                    ),
                  ),
                ],
              ),
            ),
            const Icon(
              Icons.chevron_right_rounded,
              color: AppColors.navy,
              size: 24,
            ),
          ],
        ),
      ),
    );
  }
}
