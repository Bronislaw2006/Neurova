import 'package:flutter/material.dart';
import '../../core/theme/app_colors.dart';
import '../../data/models/user_model.dart';
import '../../shared/widgets/neurova_button.dart';

class RoleSelectionScreen extends StatelessWidget {
  final UserRole selectedRole;
  final ValueChanged<UserRole> onRoleSelected;
  final VoidCallback onContinue;
  final VoidCallback onBack;

  const RoleSelectionScreen({
    super.key,
    required this.selectedRole,
    required this.onRoleSelected,
    required this.onContinue,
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
        title: const Text('Select Your Role'),
      ),
      body: SafeArea(
        child: Padding(
          padding: const EdgeInsets.symmetric(horizontal: 24, vertical: 16),
          child: Column(
            crossAxisAlignment: CrossAxisAlignment.start,
            children: [
              const Text(
                'How will you be using Neurova?',
                style: TextStyle(
                  fontSize: 22,
                  fontWeight: FontWeight.bold,
                  color: AppColors.navy,
                ),
              ),
              const SizedBox(height: 8),
              const Text(
                'Choose the profile that matches your role to access customized dashboards and tools.',
                style: TextStyle(
                  fontSize: 13,
                  color: AppColors.textSecondary,
                ),
              ),
              const SizedBox(height: 24),

              Expanded(
                child: ListView(
                  children: [
                    _RoleOptionCard(
                      title: 'Patient / Individual',
                      subtitle: 'Track daily wellbeing, take clinical assessments, chat with AI Guide & consult psychologists.',
                      icon: '🧘‍♀️',
                      role: UserRole.patient,
                      isSelected: selectedRole == UserRole.patient,
                      onTap: () => onRoleSelected(UserRole.patient),
                    ),
                    const SizedBox(height: 14),
                    _RoleOptionCard(
                      title: 'Clinical Psychologist',
                      subtitle: 'Review patient screening scores, view AI summaries, conduct video sessions & draft SOAP notes.',
                      icon: '👩‍⚕️',
                      role: UserRole.psychologist,
                      isSelected: selectedRole == UserRole.psychologist,
                      onTap: () => onRoleSelected(UserRole.psychologist),
                    ),
                    const SizedBox(height: 14),
                    _RoleOptionCard(
                      title: 'Counselling Psychologist',
                      subtitle: 'Support students & young adults with career clarity, stress management & therapy plans.',
                      icon: '🌱',
                      role: UserRole.counsellor,
                      isSelected: selectedRole == UserRole.counsellor,
                      onTap: () => onRoleSelected(UserRole.counsellor),
                    ),
                    const SizedBox(height: 14),
                    _RoleOptionCard(
                      title: 'Platform Administrator',
                      subtitle: 'Verify doctor licenses, supervise platform security, audit logs & assessment registries.',
                      icon: '🛡️',
                      role: UserRole.admin,
                      isSelected: selectedRole == UserRole.admin,
                      onTap: () => onRoleSelected(UserRole.admin),
                    ),
                  ],
                ),
              ),

              const SizedBox(height: 16),
              NeurovaButton(
                text: 'Continue',
                onClick: onContinue,
              ),
            ],
          ),
        ),
      ),
    );
  }
}

class _RoleOptionCard extends StatelessWidget {
  final String title;
  final String subtitle;
  final String icon;
  final UserRole role;
  final bool isSelected;
  final VoidCallback onTap;

  const _RoleOptionCard({
    required this.title,
    required this.subtitle,
    required this.icon,
    required this.role,
    required this.isSelected,
    required this.onTap,
  });

  @override
  Widget build(BuildContext context) {
    return InkWell(
      onTap: onTap,
      borderRadius: BorderRadius.circular(20),
      child: AnimatedContainer(
        duration: const Duration(milliseconds: 200),
        padding: const EdgeInsets.all(18),
        decoration: BoxDecoration(
          color: isSelected ? Colors.white : Colors.white.withValues(alpha: 0.7),
          borderRadius: BorderRadius.circular(20),
          border: Border.all(
            color: isSelected ? AppColors.navy : AppColors.border,
            width: isSelected ? 2.0 : 1.0,
          ),
          boxShadow: isSelected
              ? [
                  BoxShadow(
                    color: AppColors.navy.withValues(alpha: 0.08),
                    blurRadius: 12,
                    offset: const Offset(0, 4),
                  ),
                ]
              : null,
        ),
        child: Row(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: [
            Container(
              width: 48,
              height: 48,
              decoration: BoxDecoration(
                color: isSelected ? AppColors.navy : AppColors.cream,
                borderRadius: BorderRadius.circular(14),
              ),
              alignment: Alignment.center,
              child: Text(icon, style: const TextStyle(fontSize: 24)),
            ),
            const SizedBox(width: 14),
            Expanded(
              child: Column(
                crossAxisAlignment: CrossAxisAlignment.start,
                children: [
                  Row(
                    mainAxisAlignment: MainAxisAlignment.spaceBetween,
                    children: [
                      Text(
                        title,
                        style: TextStyle(
                          fontSize: 16,
                          fontWeight: FontWeight.bold,
                          color: isSelected ? AppColors.navy : AppColors.textPrimary,
                        ),
                      ),
                      Radio<UserRole>(
                        value: role,
                        groupValue: isSelected ? role : null,
                        onChanged: (_) => onTap(),
                        activeColor: AppColors.navy,
                      ),
                    ],
                  ),
                  const SizedBox(height: 4),
                  Text(
                    subtitle,
                    style: const TextStyle(
                      fontSize: 12,
                      color: AppColors.textSecondary,
                      height: 1.4,
                    ),
                  ),
                ],
              ),
            ),
          ],
        ),
      ),
    );
  }
}
