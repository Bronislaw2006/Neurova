import 'package:flutter/material.dart';
import '../../../core/theme/app_colors.dart';
import '../../../data/models/user_model.dart';
import '../../../shared/widgets/neurova_button.dart';

class UserProfileScreen extends StatelessWidget {
  final UserModel user;
  final ValueChanged<UserRole> onQuickSwitchRole;
  final VoidCallback onLogout;
  final VoidCallback onBack;

  const UserProfileScreen({
    super.key,
    required this.user,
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
        title: const Text('My Profile'),
      ),
      body: SafeArea(
        child: SingleChildScrollView(
          padding: const EdgeInsets.symmetric(horizontal: 20, vertical: 12),
          child: Column(
            crossAxisAlignment: CrossAxisAlignment.start,
            children: [
              // User Info Card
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
                      child: const Text('👩', style: TextStyle(fontSize: 42)),
                    ),
                    const SizedBox(height: 14),
                    Text(
                      user.fullName,
                      style: const TextStyle(
                        fontSize: 20,
                        fontWeight: FontWeight.bold,
                        color: AppColors.navy,
                      ),
                    ),
                    const SizedBox(height: 2),
                    Text(
                      user.email,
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
                        'Role: ${user.role.displayName}',
                        style: const TextStyle(fontSize: 12, fontWeight: FontWeight.bold, color: AppColors.sage),
                      ),
                    ),
                  ],
                ),
              ),
              const SizedBox(height: 20),

              // Tele-MANAS Emergency Card
              Container(
                padding: const EdgeInsets.all(18),
                decoration: BoxDecoration(
                  color: const Color(0xFFFEF2F2),
                  borderRadius: BorderRadius.circular(22),
                  border: Border.all(color: const Color(0xFFFCA5A5)),
                ),
                child: const Column(
                  crossAxisAlignment: CrossAxisAlignment.start,
                  children: [
                    Row(
                      children: [
                        Text('🚨', style: TextStyle(fontSize: 22)),
                        SizedBox(width: 10),
                        Text(
                          '24x7 Crisis Support Helplines',
                          style: TextStyle(fontSize: 15, fontWeight: FontWeight.bold, color: Color(0xFF991B1B)),
                        ),
                      ],
                    ),
                    SizedBox(height: 8),
                    Text(
                      '• Tele-MANAS (Govt of India): 14416 or 1800-891-4416 (Toll-Free)\n'
                      '• Emergency Ambulance / Police: 112\n'
                      '• Vandrevala Mental Health Foundation: +91 9999 666 555',
                      style: TextStyle(fontSize: 12, color: Color(0xFF7F1D1D), height: 1.5),
                    ),
                  ],
                ),
              ),
              const SizedBox(height: 20),

              // Persona Switcher for Quick Demo Testing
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
                      'Switch Active Persona (Evaluation Mode)',
                      style: TextStyle(fontSize: 15, fontWeight: FontWeight.bold, color: AppColors.navy),
                    ),
                    const SizedBox(height: 4),
                    const Text(
                      'Jump into other user perspectives with 1 tap:',
                      style: TextStyle(fontSize: 12, color: AppColors.textSecondary),
                    ),
                    const SizedBox(height: 14),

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
              const SizedBox(height: 20),
            ],
          ),
        ),
      ),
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
        child: Text(
          label,
          style: const TextStyle(fontSize: 12, fontWeight: FontWeight.bold, color: AppColors.navy),
        ),
      ),
    );
  }
}
