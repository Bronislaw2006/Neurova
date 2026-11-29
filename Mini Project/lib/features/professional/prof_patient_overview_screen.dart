import 'package:flutter/material.dart';
import '../../core/theme/app_colors.dart';
import '../../data/models/user_model.dart';
import '../../data/models/clinical_model.dart';
import '../../shared/widgets/neurova_button.dart';

class ProfPatientOverviewScreen extends StatefulWidget {
  final UserModel patient;
  final VoidCallback onStartVideo;
  final VoidCallback onMessage;
  final Function(SessionNote) onSaveSessionNote;
  final VoidCallback onBack;

  const ProfPatientOverviewScreen({
    super.key,
    required this.patient,
    required this.onStartVideo,
    required this.onMessage,
    required this.onSaveSessionNote,
    required this.onBack,
  });

  @override
  State<ProfPatientOverviewScreen> createState() => _ProfPatientOverviewScreenState();
}

class _ProfPatientOverviewScreenState extends State<ProfPatientOverviewScreen> {
  final _notesController = TextEditingController(
    text: 'Patient presents with moderate anxiety symptoms (GAD-7: 12) primarily related to workplace stressors. Sleep patterns show slight improvement following 4-7-8 breathing technique.\nPlan: Cognitive reframing drills, boundary-setting on email, review in 14 days.',
  );

  @override
  void dispose() {
    _notesController.dispose();
    super.dispose();
  }

  void _saveNotes() {
    final note = SessionNote(
      id: 'note_${DateTime.now().millisecondsSinceEpoch}',
      patientId: widget.patient.id,
      patientName: widget.patient.fullName,
      patientAge: widget.patient.age,
      professionalId: 'prof_ananya_rao',
      dateDisplay: 'Oct 12, 2026',
      timeDisplay: '10:00 AM - 10:50 AM',
      subjective: 'Patient reports persistent anxiety post-work hours.',
      objective: 'Alert, cooperative, mood anxious, affect congruent.',
      assessment: 'Generalized Anxiety Indicators with Work-related Stressors (F41.1).',
      plan: _notesController.text,
      keyThemes: ['Work Stress', 'Sleep Quality', 'Anxiety'],
      isDraft: false,
    );

    widget.onSaveSessionNote(note);
    ScaffoldMessenger.of(context).showSnackBar(
      const SnackBar(
        content: Text('Session Notes saved to patient\'s confidential health record!'),
        backgroundColor: AppColors.teal,
      ),
    );
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      backgroundColor: AppColors.cream,
      appBar: AppBar(
        leading: IconButton(
          icon: const Icon(Icons.arrow_back_rounded, color: AppColors.navy),
          onPressed: widget.onBack,
        ),
        title: const Text('Pre-Consultation Profile'),
        actions: [
          Container(
            padding: const EdgeInsets.symmetric(horizontal: 10, vertical: 4),
            margin: const EdgeInsets.only(right: 16),
            decoration: BoxDecoration(
              color: AppColors.navy,
              borderRadius: BorderRadius.circular(10),
            ),
            child: const Text(
              'Dr. Rao',
              style: TextStyle(fontSize: 12, fontWeight: FontWeight.bold, color: Colors.white),
            ),
          ),
        ],
      ),
      body: SafeArea(
        child: SingleChildScrollView(
          padding: const EdgeInsets.symmetric(horizontal: 20, vertical: 12),
          child: Column(
            crossAxisAlignment: CrossAxisAlignment.start,
            children: [
              // Patient Demographic & Action Banner (Signature Screen 56/61)
              Container(
                padding: const EdgeInsets.all(20),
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
                  crossAxisAlignment: CrossAxisAlignment.start,
                  children: [
                    Row(
                      children: [
                        Container(
                          width: 58,
                          height: 58,
                          decoration: const BoxDecoration(
                            color: AppColors.peach,
                            shape: BoxShape.circle,
                          ),
                          alignment: Alignment.center,
                          child: const Text('👩', style: TextStyle(fontSize: 32)),
                        ),
                        const SizedBox(width: 14),
                        Expanded(
                          child: Column(
                            crossAxisAlignment: CrossAxisAlignment.start,
                            children: [
                              Text(
                                '${widget.patient.fullName}, ${widget.patient.age} yrs',
                                style: const TextStyle(
                                  fontSize: 18,
                                  fontWeight: FontWeight.bold,
                                  color: AppColors.navy,
                                ),
                              ),
                              const SizedBox(height: 2),
                              const Text(
                                'Patient ID: NM-8422 • Product Manager',
                                style: TextStyle(fontSize: 12, color: AppColors.textSecondary),
                              ),
                              const SizedBox(height: 4),
                              const Row(
                                children: [
                                  Icon(Icons.videocam_rounded, size: 14, color: AppColors.teal),
                                  SizedBox(width: 4),
                                  Text(
                                    'Next Appt: Today, 10:00 AM (Video)',
                                    style: TextStyle(
                                      fontSize: 11,
                                      fontWeight: FontWeight.bold,
                                      color: AppColors.teal,
                                    ),
                                  ),
                                ],
                              ),
                            ],
                          ),
                        ),
                      ],
                    ),
                    const SizedBox(height: 16),
                    Row(
                      children: [
                        Expanded(
                          child: OutlinedButton.icon(
                            onPressed: widget.onMessage,
                            style: OutlinedButton.styleFrom(
                              foregroundColor: AppColors.navy,
                              side: const BorderSide(color: AppColors.border),
                              shape: RoundedRectangleBorder(borderRadius: BorderRadius.circular(16)),
                              padding: const EdgeInsets.symmetric(vertical: 12),
                            ),
                            icon: const Icon(Icons.chat_bubble_outline_rounded, size: 16),
                            label: const Text('Message', style: TextStyle(fontWeight: FontWeight.bold)),
                          ),
                        ),
                        const SizedBox(width: 12),
                        Expanded(
                          child: ElevatedButton.icon(
                            onPressed: widget.onStartVideo,
                            style: ElevatedButton.styleFrom(
                              backgroundColor: AppColors.navy,
                              foregroundColor: Colors.white,
                              shape: RoundedRectangleBorder(borderRadius: BorderRadius.circular(16)),
                              padding: const EdgeInsets.symmetric(vertical: 12),
                              elevation: 0,
                            ),
                            icon: const Icon(Icons.videocam_rounded, size: 18),
                            label: const Text('Start Video', style: TextStyle(fontWeight: FontWeight.bold)),
                          ),
                        ),
                      ],
                    ),
                  ],
                ),
              ),
              const SizedBox(height: 20),

              // Section 1: Patient Input & Assessments (matching Screen 56/61)
              const Text(
                'Patient Input & Assessments',
                style: TextStyle(
                  fontSize: 16,
                  fontWeight: FontWeight.bold,
                  color: AppColors.navy,
                ),
              ),
              const SizedBox(height: 12),

              Container(
                padding: const EdgeInsets.all(18),
                decoration: BoxDecoration(
                  color: Colors.white,
                  borderRadius: BorderRadius.circular(22),
                  border: Border.all(color: AppColors.border),
                ),
                child: Column(
                  crossAxisAlignment: CrossAxisAlignment.start,
                  children: [
                    Row(
                      children: [
                        Expanded(
                          child: _buildScoreBadge(
                            'Latest PHQ-9 (Oct 10)',
                            '9 (Mild)',
                            const Color(0xFFE0F2FE),
                            const Color(0xFF0369A1),
                          ),
                        ),
                        const SizedBox(width: 12),
                        Expanded(
                          child: _buildScoreBadge(
                            'Latest GAD-7 (Oct 10)',
                            '12 (Moderate)',
                            const Color(0xFFFEF3C7),
                            const Color(0xFFB45309),
                          ),
                        ),
                      ],
                    ),
                    const Divider(height: 24),
                    const Text(
                      'Patient Concerns (Self-Selected)',
                      style: TextStyle(fontSize: 13, fontWeight: FontWeight.bold, color: AppColors.navy),
                    ),
                    const SizedBox(height: 8),
                    Wrap(
                      spacing: 8,
                      runSpacing: 8,
                      children: const [
                        _ConcernChip('Sleep Quality'),
                        _ConcernChip('Anxiety'),
                        _ConcernChip('Work Stress'),
                      ],
                    ),
                    const Divider(height: 24),
                    const Text(
                      'Recent Patient Note (Oct 11)',
                      style: TextStyle(fontSize: 13, fontWeight: FontWeight.bold, color: AppColors.navy),
                    ),
                    const SizedBox(height: 6),
                    Container(
                      padding: const EdgeInsets.all(12),
                      decoration: BoxDecoration(
                        color: AppColors.cream,
                        borderRadius: BorderRadius.circular(14),
                      ),
                      child: const Text(
                        '“Feeling slightly better after morning meditation, but dreading the work week.”',
                        style: TextStyle(
                          fontSize: 13,
                          fontStyle: FontStyle.italic,
                          color: AppColors.textPrimary,
                          height: 1.4,
                        ),
                      ),
                    ),
                  ],
                ),
              ),
              const SizedBox(height: 20),

              // Section 2: AI-Assisted Analysis (matching Screen 56/61)
              Container(
                padding: const EdgeInsets.all(18),
                decoration: BoxDecoration(
                  color: AppColors.lavender.withValues(alpha: 0.6),
                  borderRadius: BorderRadius.circular(22),
                  border: Border.all(color: const Color(0xFFDDD6FE)),
                ),
                child: Column(
                  crossAxisAlignment: CrossAxisAlignment.start,
                  children: [
                    Container(
                      padding: const EdgeInsets.symmetric(horizontal: 10, vertical: 4),
                      decoration: BoxDecoration(
                        color: AppColors.lavenderDark,
                        borderRadius: BorderRadius.circular(8),
                      ),
                      child: const Text(
                        'AI-GENERATED — PROFESSIONAL REVIEW REQUIRED',
                        style: TextStyle(
                          fontSize: 10,
                          fontWeight: FontWeight.bold,
                          letterSpacing: 0.8,
                          color: Colors.white,
                        ),
                      ),
                    ),
                    const SizedBox(height: 14),
                    const Text(
                      'Identified Patterns:',
                      style: TextStyle(fontSize: 14, fontWeight: FontWeight.bold, color: AppColors.navy),
                    ),
                    const SizedBox(height: 6),
                    const Text(
                      '• Elevated anxiety indicators noted specifically post-work hours over the last 14 days.\n'
                      '• Sleep disruption (averaging 5.5h) heavily aligns with reported mood dips on Tuesdays and Wednesdays.\n'
                      '• GAD-7 score increased by 3 points since previous assessment (Sept 15).',
                      style: TextStyle(fontSize: 13, color: AppColors.navy, height: 1.45),
                    ),
                    const Divider(height: 20, color: Color(0xFFDDD6FE)),
                    const Text(
                      'AI Intervention Log:',
                      style: TextStyle(fontSize: 14, fontWeight: FontWeight.bold, color: AppColors.navy),
                    ),
                    const SizedBox(height: 6),
                    const Text(
                      'Provided 4-7-8 breathing technique on Oct 9. Patient engaged and reported subjective improvement in falling asleep.',
                      style: TextStyle(fontSize: 13, color: AppColors.navy, height: 1.45),
                    ),
                  ],
                ),
              ),
              const SizedBox(height: 20),

              // Section 3: Clinical Workspace - Session Notes (Draft) (matching Screen 56/61)
              const Text(
                'Clinical Workspace',
                style: TextStyle(fontSize: 16, fontWeight: FontWeight.bold, color: AppColors.navy),
              ),
              const SizedBox(height: 10),

              Container(
                padding: const EdgeInsets.all(18),
                decoration: BoxDecoration(
                  color: Colors.white,
                  borderRadius: BorderRadius.circular(22),
                  border: Border.all(color: AppColors.border),
                ),
                child: Column(
                  crossAxisAlignment: CrossAxisAlignment.start,
                  children: [
                    const Row(
                      mainAxisAlignment: MainAxisAlignment.spaceBetween,
                      children: [
                        Text(
                          'Session Notes (Draft)',
                          style: TextStyle(fontSize: 15, fontWeight: FontWeight.bold, color: AppColors.navy),
                        ),
                        Text('Autosaved', style: TextStyle(fontSize: 11, color: AppColors.textHint)),
                      ],
                    ),
                    const SizedBox(height: 10),
                    TextField(
                      controller: _notesController,
                      maxLines: 5,
                      style: const TextStyle(fontSize: 13, color: AppColors.textPrimary, height: 1.45),
                      decoration: InputDecoration(
                        hintText: 'Type clinical observations here during or after consultation...',
                        filled: true,
                        fillColor: AppColors.cream,
                        contentPadding: const EdgeInsets.all(14),
                        border: OutlineInputBorder(
                          borderRadius: BorderRadius.circular(16),
                          borderSide: BorderSide.none,
                        ),
                      ),
                    ),
                    const SizedBox(height: 16),
                    NeurovaButton(
                      text: 'Save to Secure Record',
                      onClick: _saveNotes,
                      showArrow: false,
                    ),
                  ],
                ),
              ),
              const SizedBox(height: 24),
            ],
          ),
        ),
      ),
    );
  }

  Widget _buildScoreBadge(String label, String value, Color bg, Color textColor) {
    return Container(
      padding: const EdgeInsets.all(12),
      decoration: BoxDecoration(
        color: bg,
        borderRadius: BorderRadius.circular(14),
      ),
      child: Column(
        crossAxisAlignment: CrossAxisAlignment.start,
        children: [
          Text(label, style: const TextStyle(fontSize: 11, color: AppColors.textSecondary)),
          const SizedBox(height: 4),
          Text(value, style: TextStyle(fontSize: 14, fontWeight: FontWeight.bold, color: textColor)),
        ],
      ),
    );
  }
}

class _ConcernChip extends StatelessWidget {
  final String label;

  const _ConcernChip(this.label);

  @override
  Widget build(BuildContext context) {
    return Container(
      padding: const EdgeInsets.symmetric(horizontal: 12, vertical: 6),
      decoration: BoxDecoration(
        color: AppColors.cream,
        borderRadius: BorderRadius.circular(16),
        border: Border.all(color: AppColors.border),
      ),
      child: Text(
        label,
        style: const TextStyle(fontSize: 12, fontWeight: FontWeight.w600, color: AppColors.navy),
      ),
    );
  }
}
