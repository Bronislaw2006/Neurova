import 'package:flutter/material.dart';
import '../../core/theme/app_colors.dart';
import '../../data/models/user_model.dart';

class AdminHomeScreen extends StatelessWidget {
  final UserModel admin;
  final VoidCallback onOpenDoctors;
  final VoidCallback onOpenUsers;
  final VoidCallback onOpenAssessments;
  final VoidCallback onOpenSettings;

  const AdminHomeScreen({
    super.key,
    required this.admin,
    required this.onOpenDoctors,
    required this.onOpenUsers,
    required this.onOpenAssessments,
    required this.onOpenSettings,
  });

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      backgroundColor: AppColors.cream,
      body: SafeArea(
        child: SingleChildScrollView(
          padding: const EdgeInsets.symmetric(horizontal: 20, vertical: 12),
          child: Column(
            crossAxisAlignment: CrossAxisAlignment.start,
            children: [
              // Top Admin Bar
              Row(
                mainAxisAlignment: MainAxisAlignment.spaceBetween,
                children: [
                  Column(
                    crossAxisAlignment: CrossAxisAlignment.start,
                    children: [
                      const Text('System Administration', style: TextStyle(fontSize: 12, color: AppColors.textSecondary)),
                      Text(
                        admin.fullName,
                        style: const TextStyle(fontSize: 18, fontWeight: FontWeight.bold, color: AppColors.navy),
                      ),
                      const Text('Platform Operations Center', style: TextStyle(fontSize: 11, color: AppColors.teal)),
                    ],
                  ),
                  Container(
                    padding: const EdgeInsets.symmetric(horizontal: 10, vertical: 4),
                    decoration: BoxDecoration(
                      color: AppColors.lavender,
                      borderRadius: BorderRadius.circular(10),
                    ),
                    child: const Text('ROOT PRIVILEGES', style: TextStyle(fontSize: 10, fontWeight: FontWeight.bold, color: AppColors.lavenderDark)),
                  ),
                ],
              ),
              const SizedBox(height: 20),

              // KPI Metric Cards
              Row(
                children: [
                  _buildMetric('1,420', 'Total Users', AppColors.sky, AppColors.skyDark),
                  const SizedBox(width: 12),
                  _buildMetric('48', 'Psychologists', AppColors.sageLight, AppColors.sage),
                ],
              ),
              const SizedBox(height: 12),
              Row(
                children: [
                  _buildMetric('3,892', 'Screenings Taken', AppColors.peach, AppColors.peachDark),
                  const SizedBox(width: 12),
                  _buildMetric('99.98%', 'API Health', AppColors.lavender, AppColors.lavenderDark),
                ],
              ),
              const SizedBox(height: 24),

              // Admin Action Modules
              const Text(
                'Governance Modules',
                style: TextStyle(fontSize: 16, fontWeight: FontWeight.bold, color: AppColors.navy),
              ),
              const SizedBox(height: 12),

              _buildAdminTile(
                icon: Icons.verified_user_rounded,
                title: 'Doctor Licensure Verifications',
                subtitle: '1 Pending Doctor Application (Vikram Sengupta)',
                badge: '1 Pending',
                badgeColor: AppColors.warning,
                onTap: onOpenDoctors,
              ),
              const SizedBox(height: 12),
              _buildAdminTile(
                icon: Icons.people_outline_rounded,
                title: 'User Access Directory',
                subtitle: 'Manage client accounts, roles, and status',
                onTap: onOpenUsers,
              ),
              const SizedBox(height: 12),
              _buildAdminTile(
                icon: Icons.assignment_outlined,
                title: 'Clinical Question Banks',
                subtitle: 'PHQ-9, GAD-7, PCL-5, ISI scale management',
                onTap: onOpenAssessments,
              ),
              const SizedBox(height: 12),
              _buildAdminTile(
                icon: Icons.security_rounded,
                title: 'Security, Encryption & Audit',
                subtitle: 'AES-256 data protection and access logs',
                onTap: onOpenSettings,
              ),
            ],
          ),
        ),
      ),
    );
  }

  Widget _buildMetric(String value, String label, Color bg, Color textColor) {
    return Expanded(
      child: Container(
        padding: const EdgeInsets.all(16),
        decoration: BoxDecoration(
          color: bg,
          borderRadius: BorderRadius.circular(20),
        ),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: [
            Text(value, style: TextStyle(fontSize: 24, fontWeight: FontWeight.bold, color: textColor)),
            const SizedBox(height: 4),
            Text(label, style: TextStyle(fontSize: 12, fontWeight: FontWeight.w600, color: textColor)),
          ],
        ),
      ),
    );
  }

  Widget _buildAdminTile({
    required IconData icon,
    required String title,
    required String subtitle,
    String? badge,
    Color? badgeColor,
    required VoidCallback onTap,
  }) {
    return InkWell(
      onTap: onTap,
      borderRadius: BorderRadius.circular(20),
      child: Container(
        padding: const EdgeInsets.all(16),
        decoration: BoxDecoration(
          color: Colors.white,
          borderRadius: BorderRadius.circular(20),
          border: Border.all(color: AppColors.border),
        ),
        child: Row(
          children: [
            Container(
              width: 44,
              height: 44,
              decoration: BoxDecoration(
                color: AppColors.cream,
                borderRadius: BorderRadius.circular(14),
              ),
              child: Icon(icon, color: AppColors.navy, size: 22),
            ),
            const SizedBox(width: 14),
            Expanded(
              child: Column(
                crossAxisAlignment: CrossAxisAlignment.start,
                children: [
                  Row(
                    children: [
                      Text(title, style: const TextStyle(fontSize: 14, fontWeight: FontWeight.bold, color: AppColors.navy)),
                      if (badge != null) ...[
                        const SizedBox(width: 8),
                        Container(
                          padding: const EdgeInsets.symmetric(horizontal: 6, vertical: 2),
                          decoration: BoxDecoration(
                            color: (badgeColor ?? AppColors.teal).withValues(alpha: 0.15),
                            borderRadius: BorderRadius.circular(6),
                          ),
                          child: Text(badge, style: TextStyle(fontSize: 10, fontWeight: FontWeight.bold, color: badgeColor ?? AppColors.teal)),
                        ),
                      ],
                    ],
                  ),
                  const SizedBox(height: 2),
                  Text(subtitle, style: const TextStyle(fontSize: 11, color: AppColors.textSecondary)),
                ],
              ),
            ),
            const Icon(Icons.chevron_right_rounded, color: AppColors.navy),
          ],
        ),
      ),
    );
  }
}
