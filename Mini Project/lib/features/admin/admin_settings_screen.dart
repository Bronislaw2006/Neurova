import 'package:flutter/material.dart';
import '../../core/theme/app_colors.dart';
import '../../data/models/user_model.dart';
import '../../shared/widgets/neurova_button.dart';

class AdminSettingsScreen extends StatelessWidget {
  final ValueChanged<UserRole> onQuickSwitchRole;
  final VoidCallback onLogout;
  final VoidCallback onBack;

  const AdminSettingsScreen({
    super.key,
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
        title: const Text('System Security & Settings'),
      ),
      body: SafeArea(
        child: SingleChildScrollView(
          padding: const EdgeInsets.symmetric(horizontal: 20, vertical: 12),
          child: Column(
            crossAxisAlignment: CrossAxisAlignment.start,
            children: [
              // Security Status Card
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
                    const Row(
                      children: [
                        Icon(Icons.security_rounded, color: AppColors.teal, size: 22),
                        SizedBox(width: 10),
                        Text('Security & Clinical Compliance', style: TextStyle(fontSize: 16, fontWeight: FontWeight.bold, color: AppColors.navy)),
                      ],
                    ),
                    const Divider(height: 24),
                    _buildSettingItem('Data at Rest Encryption', 'AES-256 Active', true),
                    const Divider(height: 18),
                    _buildSettingItem('Transport Layer Security', 'TLS 1.3 Strict', true),
                    const Divider(height: 18),
                    _buildSettingItem('Tele-MANAS Triage Escalation', 'Active (14416 Protocol)', true),
                    const Divider(height: 18),
                    _buildSettingItem('LLM Safety Guardrail Filter', 'Crisis Keywords Enabled', true),
                  ],
                ),
              ),
              const SizedBox(height: 20),

              // Switch Persona for Demo Evaluation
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
                      'Preview the app from any persona:',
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
                text: 'Sign Out Administrator',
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

  Widget _buildSettingItem(String title, String val, bool isGood) {
    return Row(
      mainAxisAlignment: MainAxisAlignment.spaceBetween,
      children: [
        Text(title, style: const TextStyle(fontSize: 13, color: AppColors.textPrimary)),
        Row(
          children: [
            Icon(Icons.check_circle_rounded, size: 14, color: isGood ? AppColors.sage : AppColors.warning),
            const SizedBox(width: 4),
            Text(val, style: TextStyle(fontSize: 12, fontWeight: FontWeight.bold, color: isGood ? AppColors.sage : AppColors.warning)),
          ],
        ),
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
