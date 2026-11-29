import 'package:flutter/material.dart';
import '../../core/theme/app_colors.dart';
import '../../data/seed_data.dart';

class ProfResourcesScreen extends StatelessWidget {
  final VoidCallback onBack;

  const ProfResourcesScreen({super.key, required this.onBack});

  @override
  Widget build(BuildContext context) {
    const resources = SeedData.demoResources;

    return Scaffold(
      backgroundColor: AppColors.cream,
      appBar: AppBar(
        leading: IconButton(
          icon: const Icon(Icons.arrow_back_rounded, color: AppColors.navy),
          onPressed: onBack,
        ),
        title: const Text('Psychoeducation Library'),
      ),
      body: SafeArea(
        child: SingleChildScrollView(
          padding: const EdgeInsets.symmetric(horizontal: 20, vertical: 12),
          child: Column(
            crossAxisAlignment: CrossAxisAlignment.start,
            children: [
              const Text(
                'Clinical Worksheets & Audio',
                style: TextStyle(fontSize: 22, fontWeight: FontWeight.bold, color: AppColors.navy),
              ),
              const SizedBox(height: 6),
              const Text(
                'Assign evidence-based coping exercises directly to your patients.',
                style: TextStyle(fontSize: 13, color: AppColors.textSecondary),
              ),
              const SizedBox(height: 20),

              ...resources.map((res) {
                return Padding(
                  padding: const EdgeInsets.only(bottom: 12),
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
                            Container(
                              padding: const EdgeInsets.symmetric(horizontal: 8, vertical: 3),
                              decoration: BoxDecoration(
                                color: AppColors.sageLight,
                                borderRadius: BorderRadius.circular(8),
                              ),
                              child: Text(
                                res.category,
                                style: const TextStyle(fontSize: 10, fontWeight: FontWeight.bold, color: AppColors.sage),
                              ),
                            ),
                            Text(
                              '${res.format} • ${res.duration}',
                              style: const TextStyle(fontSize: 11, color: AppColors.textHint),
                            ),
                          ],
                        ),
                        const SizedBox(height: 8),
                        Text(
                          res.title,
                          style: const TextStyle(fontSize: 16, fontWeight: FontWeight.bold, color: AppColors.navy),
                        ),
                        const SizedBox(height: 4),
                        Text(
                          res.description,
                          style: const TextStyle(fontSize: 13, color: AppColors.textSecondary, height: 1.4),
                        ),
                        const SizedBox(height: 12),
                        Row(
                          mainAxisAlignment: MainAxisAlignment.end,
                          children: [
                            OutlinedButton.icon(
                              onPressed: () {
                                ScaffoldMessenger.of(context).showSnackBar(
                                  SnackBar(content: Text('Assigned "${res.title}" to Sarah Mehta.')),
                                );
                              },
                              style: OutlinedButton.styleFrom(
                                side: const BorderSide(color: AppColors.navy),
                                shape: RoundedRectangleBorder(borderRadius: BorderRadius.circular(16)),
                                padding: const EdgeInsets.symmetric(horizontal: 14, vertical: 6),
                              ),
                              icon: const Icon(Icons.send_rounded, size: 14, color: AppColors.navy),
                              label: const Text('Assign to Patient', style: TextStyle(fontSize: 12, fontWeight: FontWeight.bold, color: AppColors.navy)),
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
