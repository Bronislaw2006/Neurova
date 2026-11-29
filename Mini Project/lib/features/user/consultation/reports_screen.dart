import 'package:flutter/material.dart';
import '../../../core/theme/app_colors.dart';
import '../../../data/models/clinical_model.dart';

class ReportsScreen extends StatelessWidget {
  final List<ClinicalReport> reports;
  final VoidCallback onBack;

  const ReportsScreen({
    super.key,
    required this.reports,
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
        title: const Text('Clinical Reports & Records'),
      ),
      body: SafeArea(
        child: SingleChildScrollView(
          padding: const EdgeInsets.symmetric(horizontal: 20, vertical: 12),
          child: Column(
            crossAxisAlignment: CrossAxisAlignment.start,
            children: [
              const Text(
                'Clinical Summary Reports',
                style: TextStyle(fontSize: 22, fontWeight: FontWeight.bold, color: AppColors.navy),
              ),
              const SizedBox(height: 6),
              const Text(
                'Confidential reports compiled by your licensed psychologists and clinical intake engines.',
                style: TextStyle(fontSize: 13, color: AppColors.textSecondary),
              ),
              const SizedBox(height: 20),

              ...reports.map((report) {
                return Padding(
                  padding: const EdgeInsets.only(bottom: 14),
                  child: Container(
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
                                const Icon(Icons.description_outlined, color: AppColors.teal, size: 20),
                                const SizedBox(width: 8),
                                Text(
                                  report.title,
                                  style: const TextStyle(
                                    fontSize: 16,
                                    fontWeight: FontWeight.bold,
                                    color: AppColors.navy,
                                  ),
                                ),
                              ],
                            ),
                            Text(
                              report.dateDisplay,
                              style: const TextStyle(fontSize: 11, color: AppColors.textHint),
                            ),
                          ],
                        ),
                        const SizedBox(height: 10),
                        Text(
                          report.summary,
                          style: const TextStyle(fontSize: 13, color: AppColors.textPrimary, height: 1.45),
                        ),
                        const SizedBox(height: 12),
                        Row(
                          mainAxisAlignment: MainAxisAlignment.spaceBetween,
                          children: [
                            Wrap(
                              spacing: 6,
                              children: report.tags.map((tag) {
                                return Container(
                                  padding: const EdgeInsets.symmetric(horizontal: 8, vertical: 3),
                                  decoration: BoxDecoration(
                                    color: AppColors.sageLight,
                                    borderRadius: BorderRadius.circular(8),
                                  ),
                                  child: Text(
                                    tag,
                                    style: const TextStyle(fontSize: 10, fontWeight: FontWeight.bold, color: AppColors.sage),
                                  ),
                                );
                              }).toList(),
                            ),
                            TextButton.icon(
                              onPressed: () {
                                ScaffoldMessenger.of(context).showSnackBar(
                                  SnackBar(content: Text('Downloading ${report.title} PDF...')),
                                );
                              },
                              icon: const Icon(Icons.download_rounded, size: 16, color: AppColors.navy),
                              label: const Text(
                                'Export PDF',
                                style: TextStyle(fontSize: 12, fontWeight: FontWeight.bold, color: AppColors.navy),
                              ),
                            ),
                          ],
                        ),
                      ],
                    ),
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
