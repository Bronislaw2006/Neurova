import 'package:flutter/material.dart';
import '../../../core/theme/app_colors.dart';
import '../../../data/models/user_model.dart';
import '../../../shared/widgets/neurova_button.dart';

class ProfessionalProfileScreen extends StatelessWidget {
  final UserModel professional;
  final VoidCallback onBookAppointment;
  final VoidCallback onChatClick;
  final VoidCallback onBack;

  const ProfessionalProfileScreen({
    super.key,
    required this.professional,
    required this.onBookAppointment,
    required this.onChatClick,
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
        title: Text(professional.fullName),
        actions: [
          IconButton(
            icon: const Icon(Icons.chat_bubble_outline_rounded, color: AppColors.navy),
            onPressed: onChatClick,
          ),
        ],
      ),
      body: SafeArea(
        child: SingleChildScrollView(
          padding: const EdgeInsets.symmetric(horizontal: 20, vertical: 12),
          child: Column(
            crossAxisAlignment: CrossAxisAlignment.start,
            children: [
              // Doctor Bio Header Card (matching Screen 35 in Document Prototype)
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
                      width: 80,
                      height: 80,
                      decoration: BoxDecoration(
                        color: AppColors.peach,
                        shape: BoxShape.circle,
                        border: Border.all(color: AppColors.border, width: 2),
                      ),
                      alignment: Alignment.center,
                      child: Text(
                        professional.gender == 'Female' ? '👩‍⚕️' : '👨‍⚕️',
                        style: const TextStyle(fontSize: 42),
                      ),
                    ),
                    const SizedBox(height: 14),
                    Row(
                      mainAxisAlignment: MainAxisAlignment.center,
                      children: [
                        Text(
                          professional.fullName,
                          style: const TextStyle(
                            fontSize: 20,
                            fontWeight: FontWeight.bold,
                            color: AppColors.navy,
                          ),
                        ),
                        const SizedBox(width: 6),
                        const Icon(Icons.verified_rounded, size: 20, color: AppColors.teal),
                      ],
                    ),
                    const SizedBox(height: 4),
                    Text(
                      '${professional.occupation} • ${professional.qualification}',
                      textAlign: TextAlign.center,
                      style: const TextStyle(fontSize: 13, color: AppColors.textSecondary),
                    ),
                    const SizedBox(height: 12),

                    // Quick Specs Row
                    Row(
                      mainAxisAlignment: MainAxisAlignment.spaceAround,
                      children: [
                        _buildDoctorSpec('${professional.experienceYears}+ Years', 'Experience'),
                        _buildDoctorSpec('${professional.rating} ★', '${professional.reviewCount} Reviews'),
                        _buildDoctorSpec(professional.consultationFee.split(' /').first, 'Per Session'),
                      ],
                    ),
                  ],
                ),
              ),
              const SizedBox(height: 20),

              // Credentials & Registration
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
                    const Text(
                      'Specialization & Focus Areas',
                      style: TextStyle(fontSize: 15, fontWeight: FontWeight.bold, color: AppColors.navy),
                    ),
                    const SizedBox(height: 8),
                    Text(
                      professional.specialization,
                      style: const TextStyle(fontSize: 13, color: AppColors.teal, height: 1.4),
                    ),
                    const Divider(height: 24),
                    const Text(
                      'Clinical Biography',
                      style: TextStyle(fontSize: 15, fontWeight: FontWeight.bold, color: AppColors.navy),
                    ),
                    const SizedBox(height: 8),
                    Text(
                      professional.bio,
                      style: const TextStyle(fontSize: 13, color: AppColors.textPrimary, height: 1.5),
                    ),
                    const Divider(height: 24),
                    Row(
                      children: [
                        const Icon(Icons.badge_outlined, size: 18, color: AppColors.navy),
                        const SizedBox(width: 8),
                        Text(
                          'Licence ID: ${professional.registrationNumber}',
                          style: const TextStyle(fontSize: 12, fontWeight: FontWeight.w600, color: AppColors.navy),
                        ),
                      ],
                    ),
                  ],
                ),
              ),
              const SizedBox(height: 24),

              // Next Available Slot Highlight (matching Screen 35)
              Container(
                padding: const EdgeInsets.all(16),
                decoration: BoxDecoration(
                  color: AppColors.sageLight,
                  borderRadius: BorderRadius.circular(18),
                  border: Border.all(color: AppColors.sageBorder),
                ),
                child: const Row(
                  children: [
                    Text('📅', style: TextStyle(fontSize: 22)),
                    SizedBox(width: 12),
                    Expanded(
                      child: Column(
                        crossAxisAlignment: CrossAxisAlignment.start,
                        children: [
                          Text(
                            'Next Available Slot',
                            style: TextStyle(fontSize: 12, fontWeight: FontWeight.bold, color: AppColors.sage),
                          ),
                          Text(
                            'Tomorrow, Oct 12 at 10:00 AM (Video)',
                            style: TextStyle(fontSize: 13, fontWeight: FontWeight.w600, color: AppColors.navy),
                          ),
                        ],
                      ),
                    ),
                  ],
                ),
              ),
              const SizedBox(height: 24),

              NeurovaButton(
                text: 'Select Date & Time',
                onClick: onBookAppointment,
              ),
              const SizedBox(height: 14),
            ],
          ),
        ),
      ),
    );
  }

  Widget _buildDoctorSpec(String val, String label) {
    return Column(
      children: [
        Text(val, style: const TextStyle(fontSize: 15, fontWeight: FontWeight.bold, color: AppColors.navy)),
        const SizedBox(height: 2),
        Text(label, style: const TextStyle(fontSize: 11, color: AppColors.textHint)),
      ],
    );
  }
}
