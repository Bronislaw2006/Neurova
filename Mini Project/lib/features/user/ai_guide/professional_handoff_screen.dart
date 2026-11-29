import 'package:flutter/material.dart';
import '../../../core/theme/app_colors.dart';
import '../../../shared/widgets/neurova_button.dart';

class ProfessionalHandoffScreen extends StatefulWidget {
  final VoidCallback onFindPsychologist;
  final VoidCallback onBack;

  const ProfessionalHandoffScreen({
    super.key,
    required this.onFindPsychologist,
    required this.onBack,
  });

  @override
  State<ProfessionalHandoffScreen> createState() => _ProfessionalHandoffScreenState();
}

class _ProfessionalHandoffScreenState extends State<ProfessionalHandoffScreen> {
  bool _shareAssessments = true;
  bool _shareMoodNotes = true;

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      backgroundColor: AppColors.cream,
      appBar: AppBar(
        leading: IconButton(
          icon: const Icon(Icons.close_rounded, color: AppColors.navy),
          onPressed: widget.onBack,
        ),
        title: const Text('Clinical Handoff'),
      ),
      body: SafeArea(
        child: Padding(
          padding: const EdgeInsets.symmetric(horizontal: 24, vertical: 16),
          child: Column(
            crossAxisAlignment: CrossAxisAlignment.start,
            children: [
              // Header Card (matching Screen 32 in Document Prototype)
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
                    Container(
                      width: 64,
                      height: 64,
                      decoration: const BoxDecoration(
                        color: AppColors.peach,
                        shape: BoxShape.circle,
                      ),
                      alignment: Alignment.center,
                      child: const Text('🤝', style: TextStyle(fontSize: 32)),
                    ),
                    const SizedBox(height: 16),
                    const Text(
                      'Connect with a\nProfessional',
                      textAlign: TextAlign.center,
                      style: TextStyle(
                        fontSize: 22,
                        fontWeight: FontWeight.bold,
                        color: AppColors.navy,
                        height: 1.25,
                      ),
                    ),
                    const SizedBox(height: 8),
                    const Text(
                      'Your AI summary indicates elevated anxiety and sleep disruption. Speaking with a licensed clinical psychologist can provide personalized care and guidance.',
                      textAlign: TextAlign.center,
                      style: TextStyle(
                        fontSize: 13,
                        color: AppColors.textSecondary,
                        height: 1.45,
                      ),
                    ),
                  ],
                ),
              ),
              const SizedBox(height: 24),

              // Data Sharing Controls (matching Screen 32)
              const Text(
                'Pre-Consultation Sharing',
                style: TextStyle(
                  fontSize: 16,
                  fontWeight: FontWeight.bold,
                  color: AppColors.navy,
                ),
              ),
              const SizedBox(height: 8),
              const Text(
                'Help your psychologist prepare by securely pre-sharing your recent records:',
                style: TextStyle(fontSize: 12, color: AppColors.textSecondary),
              ),
              const SizedBox(height: 14),

              Container(
                decoration: BoxDecoration(
                  color: Colors.white,
                  borderRadius: BorderRadius.circular(20),
                  border: Border.all(color: AppColors.border),
                ),
                child: Column(
                  children: [
                    SwitchListTile(
                      value: _shareAssessments,
                      onChanged: (val) => setState(() => _shareAssessments = val),
                      activeColor: AppColors.navy,
                      title: const Text(
                        'Share Screening Scores (PHQ-9 & GAD-7)',
                        style: TextStyle(fontSize: 13, fontWeight: FontWeight.bold, color: AppColors.navy),
                      ),
                      subtitle: const Text(
                        'Allows doctor to review severity levels prior to the call.',
                        style: TextStyle(fontSize: 11, color: AppColors.textSecondary),
                      ),
                    ),
                    const Divider(height: 1),
                    SwitchListTile(
                      value: _shareMoodNotes,
                      onChanged: (val) => setState(() => _shareMoodNotes = val),
                      activeColor: AppColors.navy,
                      title: const Text(
                        'Share 7-Day Mood & Sleep Log',
                        style: TextStyle(fontSize: 13, fontWeight: FontWeight.bold, color: AppColors.navy),
                      ),
                      subtitle: const Text(
                        'Provides clinical context on weekly triggers and rest patterns.',
                        style: TextStyle(fontSize: 11, color: AppColors.textSecondary),
                      ),
                    ),
                  ],
                ),
              ),

              const Spacer(),
              NeurovaButton(
                text: 'Find a Psychologist',
                onClick: widget.onFindPsychologist,
              ),
              const SizedBox(height: 12),
            ],
          ),
        ),
      ),
    );
  }
}
