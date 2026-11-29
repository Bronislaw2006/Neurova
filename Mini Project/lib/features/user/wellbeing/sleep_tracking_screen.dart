import 'package:flutter/material.dart';
import '../../../core/theme/app_colors.dart';
import '../../../data/models/sleep_model.dart';
import '../../../shared/widgets/sleep_arc_gauge.dart';
import '../../../shared/widgets/charts/weekly_sleep_chart.dart';

class SleepTrackingScreen extends StatelessWidget {
  final List<SleepEntry> sleepData;
  final VoidCallback onBack;

  const SleepTrackingScreen({
    super.key,
    required this.sleepData,
    required this.onBack,
  });

  @override
  Widget build(BuildContext context) {
    const avgSleep = 6.75; // 6h 45m

    return Scaffold(
      backgroundColor: AppColors.cream,
      appBar: AppBar(
        leading: IconButton(
          icon: const Icon(Icons.arrow_back_rounded, color: AppColors.navy),
          onPressed: onBack,
        ),
        title: const Text('Sleep Tracking'),
      ),
      body: SafeArea(
        child: SingleChildScrollView(
          padding: const EdgeInsets.symmetric(horizontal: 20, vertical: 12),
          child: Column(
            crossAxisAlignment: CrossAxisAlignment.start,
            children: [
              // Arc Gauge Header Card (matching Screen 13 in Document Prototype)
              Container(
                width: double.infinity,
                padding: const EdgeInsets.symmetric(vertical: 24, horizontal: 20),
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
                child: const Column(
                  children: [
                    Text(
                      'Average Sleep This Week',
                      style: TextStyle(
                        fontSize: 14,
                        fontWeight: FontWeight.w600,
                        color: AppColors.textSecondary,
                      ),
                    ),
                    SizedBox(height: 14),
                    SleepArcGauge(hours: avgSleep, targetHours: 8.0),
                    SizedBox(height: 14),
                    Text(
                      'Target: 8h 00m nightly • 84% Efficiency',
                      style: TextStyle(
                        fontSize: 12,
                        fontWeight: FontWeight.w600,
                        color: AppColors.teal,
                      ),
                    ),
                  ],
                ),
              ),
              const SizedBox(height: 20),

              // Weekly Bar Chart Card (matching Screen 13)
              Container(
                padding: const EdgeInsets.all(20),
                decoration: BoxDecoration(
                  color: Colors.white,
                  borderRadius: BorderRadius.circular(24),
                  border: Border.all(color: AppColors.border),
                ),
                child: Column(
                  crossAxisAlignment: CrossAxisAlignment.start,
                  children: [
                    const Row(
                      mainAxisAlignment: MainAxisAlignment.spaceBetween,
                      children: [
                        Text(
                          '7-Day Sleep Duration',
                          style: TextStyle(
                            fontSize: 16,
                            fontWeight: FontWeight.bold,
                            color: AppColors.navy,
                          ),
                        ),
                        Text(
                          'Hours Slept',
                          style: TextStyle(fontSize: 12, color: AppColors.textSecondary),
                        ),
                      ],
                    ),
                    const SizedBox(height: 20),
                    WeeklySleepChart(sleepData: sleepData),
                  ],
                ),
              ),
              const SizedBox(height: 20),

              // Sleep Stages & Hygiene Tips Card
              Container(
                padding: const EdgeInsets.all(18),
                decoration: BoxDecoration(
                  color: AppColors.sky.withValues(alpha: 0.5),
                  borderRadius: BorderRadius.circular(22),
                  border: Border.all(color: const Color(0xFFBAE6FD)),
                ),
                child: const Column(
                  crossAxisAlignment: CrossAxisAlignment.start,
                  children: [
                    Row(
                      children: [
                        Text('🌙', style: TextStyle(fontSize: 22)),
                        SizedBox(width: 10),
                        Text(
                          'Sleep Hygiene Guidance',
                          style: TextStyle(
                            fontSize: 15,
                            fontWeight: FontWeight.bold,
                            color: AppColors.navy,
                          ),
                        ),
                      ],
                    ),
                    SizedBox(height: 10),
                    Text(
                      '• Your shortest sleep occurred Thursday (5.5h) aligning with high reported anxiety.\n'
                      '• Dim screens 45 minutes before bed.\n'
                      '• Practice the 4-7-8 breathing exercise in bed to soothe pre-sleep cognitive worry.',
                      style: TextStyle(fontSize: 13, color: AppColors.navy, height: 1.5),
                    ),
                  ],
                ),
              ),
            ],
          ),
        ),
      ),
    );
  }
}
