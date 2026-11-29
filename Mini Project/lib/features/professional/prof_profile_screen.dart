import 'package:flutter/material.dart';
import '../../core/theme/app_colors.dart';
import '../../data/models/user_model.dart';
import '../../shared/widgets/neurova_button.dart';

class ProfProfileScreen extends StatelessWidget {
  final UserModel professional;
  final ValueChanged<UserRole> onQuickSwitchRole;
  final VoidCallback onLogout;
  final VoidCallback onBack;

  const ProfProfileScreen({
    super.key,
    required this.professional,
    required this.onQuickSwitchRole,
    required this.onLogout,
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
        title: const Text('Doctor Portal Profile'),
      ),
      body: SafeArea(
        child: SingleChildScrollView(
          padding: const EdgeInsets.symmetric(horizontal: 20, vertical: 12),
          child: Column(
            crossAxisAlignment: CrossAxisAlignment.start,
            children: [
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
                      decoration: const BoxDecoration(
                        color: AppColors.peach,
                        shape: BoxShape.circle,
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
                          style: const TextStyle(fontSize: 20, fontWeight: FontWeight.bold, color: AppColors.navy),
                        ),
                        const SizedBox(width: 6),
                        const Icon(Icons.verified_rounded, size: 20, color: AppColors.teal),
                      ],
                    ),
                    const SizedBox(height: 2),
                    Text(
                      '${professional.occupation} • ${professional.qualification}',
                      style: const TextStyle(fontSize: 13, color: AppColors.textSecondary),
                    ),
                    const SizedBox(height: 12),
                    Container(
                      padding: const EdgeInsets.symmetric(horizontal: 12, vertical: 4),
                      decoration: BoxDecoration(
                        color: AppColors.sageLight,
                        borderRadius: BorderRadius.circular(12),
                      ),
                      child: Text(
                        'Licence: ${professional.registrationNumber}',
                        style: const TextStyle(fontSize: 12, fontWeight: FontWeight.bold, color: AppColors.sage),
                      ),
                    ),
                  ],
                ),
              ),
              const SizedBox(height: 20),

              // Practice Specs
              Container(
                padding: const EdgeInsets.all(20),
                decoration: BoxDecoration(
                  color: Colors.white,
                  borderRadius: BorderRadius.circular(22),
                  border: Border.all(color: AppColors.border),
                ),
                child: Column(
                  children: [
                    _buildRow('Consultation Fee', professional.consultationFee),
                    const Divider(height: 20),
                    _buildRow('Clinical Experience', '${professional.experienceYears} Years'),
                    const Divider(height: 20),
                    _buildRow('Licence Status', 'Verified & Active (RCI)'),
                    const Divider(height: 20),
                    _buildRow('Video Call Platform', 'WebRTC Secure P2P'),
                  ],
                ),
              ),
              const SizedBox(height: 20),

              // Quick Persona Switcher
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
                    const Text(
                      'Switch Persona (Evaluation Mode)',
                      style: TextStyle(fontSize: 15, fontWeight: FontWeight.bold, color: AppColors.navy),
                    ),
                    const SizedBox(height: 4),
                    const Text(
                      'Instant 1-tap persona preview:',
                      style: TextStyle(fontSize: 12, color: AppColors.textSecondary),
                    ),
                    const SizedBox(height: 12),
                    Wrap(
                      spacing: 8,
                      runSpacing: 8,
                      children: [
                        _buildRoleSwitchButton('Patient (Sarah)', UserRole.patient, onQuickSwitchRole),
                        _buildRoleSwitchButton('Doctor (Dr. Rao)', UserRole.psychologist, onQuickSwitchRole),
                        _buildRoleSwitchButton('Counsellor (Priya)', UserRole.counsellor, onQuickSwitchRole),
                        _buildRoleSwitchButton('Admin', UserRole.admin, onQuickSwitchRole),
                      ],
                    ),
                  ],
                ),
              ),
              const SizedBox(height: 24),

              NeurovaOutlinedButton(
                text: 'Sign Out',
                onClick: onLogout,
                textColor: const Color(0xFFEF4444),
                borderColor: const Color(0xFFFCA5A5),
                icon: Icons.logout_rounded,
              ),
              const SizedBox(height: 14),
            ],
          ),
        ),
      ),
    );
  }

  Widget _buildRow(String label, String value) {
    return Row(
      mainAxisAlignment: MainAxisAlignment.spaceBetween,
      children: [
        Text(label, style: const TextStyle(fontSize: 13, color: AppColors.textSecondary)),
        Text(value, style: const TextStyle(fontSize: 13, fontWeight: FontWeight.bold, color: AppColors.navy)),
      ],
    );
  }

  Widget _buildRoleSwitchButton(String label, UserRole role, ValueChanged<UserRole> onSelect) {
    return InkWell(
      onTap: () => onSelect(role),
      borderRadius: BorderRadius.circular(16),
      child: Container(
        padding: const EdgeInsets.symmetric(horizontal: 14, vertical: 8),
        decoration: BoxDecoration(
          color: AppColors.cream,
          borderRadius: BorderRadius.circular(16),
          border: Border.all(color: AppColors.border),
        ),
        child: Text(label, style: const TextStyle(fontSize: 12, fontWeight: FontWeight.bold, color: AppColors.navy)),
      ),
    );
  }
}
