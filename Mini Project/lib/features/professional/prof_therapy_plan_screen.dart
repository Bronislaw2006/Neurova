import 'package:flutter/material.dart';
import '../../core/theme/app_colors.dart';
import '../../data/models/clinical_model.dart';

class ProfTherapyPlanScreen extends StatelessWidget {
  final SupportPlan plan;
  final Function(String planId, String goalId) onToggleGoal;
  final VoidCallback onBack;

  const ProfTherapyPlanScreen({
    super.key,
    required this.plan,
    required this.onToggleGoal,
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
        title: Text('Support Plan: ${plan.patientName}'),
      ),
      body: SafeArea(
        child: SingleChildScrollView(
          padding: const EdgeInsets.symmetric(horizontal: 20, vertical: 12),
          child: Column(
            crossAxisAlignment: CrossAxisAlignment.start,
            children: [
              Container(
                padding: const EdgeInsets.all(18),
                decoration: BoxDecoration(
                  color: Colors.white,
                  borderRadius: BorderRadius.circular(22),
                  border: Border.all(color: AppColors.border),
                ),
                child: Row(
                  mainAxisAlignment: MainAxisAlignment.spaceBetween,
                  children: [
                    Column(
                      crossAxisAlignment: CrossAxisAlignment.start,
                      children: [
                        const Text('Next Clinical Review', style: TextStyle(fontSize: 12, color: AppColors.textSecondary)),
                        Text(
                          plan.nextReviewDate,
                          style: const TextStyle(fontSize: 16, fontWeight: FontWeight.bold, color: AppColors.navy),
                        ),
                      ],
                    ),
                    Container(
                      padding: const EdgeInsets.symmetric(horizontal: 10, vertical: 4),
                      decoration: BoxDecoration(
                        color: AppColors.sageLight,
                        borderRadius: BorderRadius.circular(10),
                      ),
                      child: const Text('In Progress', style: TextStyle(fontSize: 11, fontWeight: FontWeight.bold, color: AppColors.sage)),
                    ),
                  ],
                ),
              ),
              const SizedBox(height: 20),

              // Goals List
              const Text(
                'Therapeutic Goals',
                style: TextStyle(fontSize: 16, fontWeight: FontWeight.bold, color: AppColors.navy),
              ),
              const SizedBox(height: 10),

              ...plan.goals.map((g) {
                return Container(
                  margin: const EdgeInsets.only(bottom: 10),
                  decoration: BoxDecoration(
                    color: Colors.white,
                    borderRadius: BorderRadius.circular(18),
                    border: Border.all(color: AppColors.border),
                  ),
                  child: CheckboxListTile(
                    value: g.isCompleted,
                    onChanged: (_) => onToggleGoal(plan.id, g.id),
                    activeColor: AppColors.teal,
                    title: Text(
                      g.title,
                      style: TextStyle(
                        fontSize: 14,
                        fontWeight: FontWeight.w600,
                        color: g.isCompleted ? AppColors.textHint : AppColors.navy,
                        decoration: g.isCompleted ? TextDecoration.lineThrough : null,
                      ),
                    ),
                  ),
                );
              }),
              const SizedBox(height: 20),

              // Interventions List
              const Text(
                'Clinical Interventions & Drills',
                style: TextStyle(fontSize: 16, fontWeight: FontWeight.bold, color: AppColors.navy),
              ),
              const SizedBox(height: 10),

              ...plan.interventions.map((item) {
                return Container(
                  margin: const EdgeInsets.only(bottom: 10),
                  padding: const EdgeInsets.all(16),
                  decoration: BoxDecoration(
                    color: Colors.white,
                    borderRadius: BorderRadius.circular(18),
                    border: Border.all(color: AppColors.border),
                  ),
                  child: Row(
                    children: [
                      const Icon(Icons.check_circle_outline, size: 20, color: AppColors.sage),
                      const SizedBox(width: 12),
                      Expanded(
                        child: Text(
                          item.title,
                          style: const TextStyle(fontSize: 14, fontWeight: FontWeight.w600, color: AppColors.navy),
                        ),
                      ),
                    ],
                  ),
                );
              }),
              const SizedBox(height: 14),

              // Additional Notes
              if (plan.additionalNotes.isNotEmpty) ...[
                Container(
                  padding: const EdgeInsets.all(16),
                  decoration: BoxDecoration(
                    color: AppColors.cream,
                    borderRadius: BorderRadius.circular(18),
                    border: Border.all(color: AppColors.border),
                  ),
                  child: Column(
                    crossAxisAlignment: CrossAxisAlignment.start,
                    children: [
                      const Text('Doctor Notes:', style: TextStyle(fontSize: 12, fontWeight: FontWeight.bold, color: AppColors.navy)),
                      const SizedBox(height: 4),
                      Text(plan.additionalNotes, style: const TextStyle(fontSize: 13, color: AppColors.textSecondary)),
                    ],
                  ),
                ),
              ],
            ],
          ),
        ),
      ),
    );
  }
}
