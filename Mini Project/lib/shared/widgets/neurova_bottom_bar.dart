import 'package:flutter/material.dart';
import '../../core/theme/app_colors.dart';
import '../../data/models/user_model.dart';

class BottomNavItemData {
  final String label;
  final IconData icon;
  final IconData activeIcon;
  final String route;

  const BottomNavItemData({
    required this.label,
    required this.icon,
    required this.activeIcon,
    required this.route,
  });
}

class NeurovaBottomBar extends StatelessWidget {
  final int currentIndex;
  final UserRole role;
  final ValueChanged<int> onTabSelected;

  const NeurovaBottomBar({
    super.key,
    required this.currentIndex,
    required this.role,
    required this.onTabSelected,
  });

  List<BottomNavItemData> get items {
    switch (role) {
      case UserRole.patient:
        return const [
          BottomNavItemData(
            label: 'Home',
            icon: Icons.home_outlined,
            activeIcon: Icons.home_rounded,
            route: 'user_home',
          ),
          BottomNavItemData(
            label: 'Check-in',
            icon: Icons.sentiment_satisfied_outlined,
            activeIcon: Icons.sentiment_satisfied_rounded,
            route: 'daily_checkin',
          ),
          BottomNavItemData(
            label: 'Screening',
            icon: Icons.assignment_outlined,
            activeIcon: Icons.assignment_rounded,
            route: 'screening_hub',
          ),
          BottomNavItemData(
            label: 'AI Guide',
            icon: Icons.auto_awesome_outlined,
            activeIcon: Icons.auto_awesome_rounded,
            route: 'ai_guide',
          ),
          BottomNavItemData(
            label: 'Appointments',
            icon: Icons.calendar_today_outlined,
            activeIcon: Icons.calendar_month_rounded,
            route: 'appointments',
          ),
          BottomNavItemData(
            label: 'Profile',
            icon: Icons.person_outline_rounded,
            activeIcon: Icons.person_rounded,
            route: 'user_profile',
          ),
        ];
      case UserRole.psychologist:
        return const [
          BottomNavItemData(
            label: 'Dashboard',
            icon: Icons.dashboard_outlined,
            activeIcon: Icons.dashboard_rounded,
            route: 'prof_home',
          ),
          BottomNavItemData(
            label: 'Patients',
            icon: Icons.group_outlined,
            activeIcon: Icons.group_rounded,
            route: 'prof_patients',
          ),
          BottomNavItemData(
            label: 'Appointments',
            icon: Icons.calendar_today_outlined,
            activeIcon: Icons.calendar_month_rounded,
            route: 'prof_appointments',
          ),
          BottomNavItemData(
            label: 'Reports',
            icon: Icons.description_outlined,
            activeIcon: Icons.description_rounded,
            route: 'prof_reports',
          ),
          BottomNavItemData(
            label: 'Profile',
            icon: Icons.person_outline_rounded,
            activeIcon: Icons.person_rounded,
            route: 'prof_profile',
          ),
        ];
      case UserRole.counsellor:
        return const [
          BottomNavItemData(
            label: 'Dashboard',
            icon: Icons.dashboard_outlined,
            activeIcon: Icons.dashboard_rounded,
            route: 'prof_home',
          ),
          BottomNavItemData(
            label: 'Clients',
            icon: Icons.group_outlined,
            activeIcon: Icons.group_rounded,
            route: 'prof_patients',
          ),
          BottomNavItemData(
            label: 'Sessions',
            icon: Icons.calendar_today_outlined,
            activeIcon: Icons.calendar_month_rounded,
            route: 'prof_appointments',
          ),
          BottomNavItemData(
            label: 'Resources',
            icon: Icons.menu_book_outlined,
            activeIcon: Icons.menu_book_rounded,
            route: 'prof_resources',
          ),
          BottomNavItemData(
            label: 'Profile',
            icon: Icons.person_outline_rounded,
            activeIcon: Icons.person_rounded,
            route: 'prof_profile',
          ),
        ];
      case UserRole.admin:
        return const [
          BottomNavItemData(
            label: 'Dashboard',
            icon: Icons.analytics_outlined,
            activeIcon: Icons.analytics_rounded,
            route: 'admin_home',
          ),
          BottomNavItemData(
            label: 'Users',
            icon: Icons.people_outline_rounded,
            activeIcon: Icons.people_rounded,
            route: 'admin_users',
          ),
          BottomNavItemData(
            label: 'Doctors',
            icon: Icons.verified_user_outlined,
            activeIcon: Icons.verified_user_rounded,
            route: 'admin_professionals',
          ),
          BottomNavItemData(
            label: 'Screenings',
            icon: Icons.assignment_outlined,
            activeIcon: Icons.assignment_rounded,
            route: 'admin_assessments',
          ),
          BottomNavItemData(
            label: 'Settings',
            icon: Icons.settings_outlined,
            activeIcon: Icons.settings_rounded,
            route: 'admin_settings',
          ),
        ];
    }
  }

  @override
  Widget build(BuildContext context) {
    final navItems = items;
    return Container(
      decoration: BoxDecoration(
        color: Colors.white,
        border: const Border(
          top: BorderSide(color: AppColors.border, width: 1),
        ),
        boxShadow: [
          BoxShadow(
            color: Colors.black.withValues(alpha: 0.04),
            blurRadius: 10,
            offset: const Offset(0, -3),
          ),
        ],
      ),
      child: SafeArea(
        top: false,
        child: Padding(
          padding: const EdgeInsets.symmetric(vertical: 6, horizontal: 4),
          child: Row(
            mainAxisAlignment: MainAxisAlignment.spaceAround,
            children: List.generate(navItems.length, (index) {
              final item = navItems[index];
              final isSelected = index == currentIndex;

              return InkWell(
                onTap: () => onTabSelected(index),
                borderRadius: BorderRadius.circular(16),
                child: Padding(
                  padding: const EdgeInsets.symmetric(horizontal: 6, vertical: 4),
                  child: Column(
                    mainAxisSize: MainAxisSize.min,
                    children: [
                      Icon(
                        isSelected ? item.activeIcon : item.icon,
                        color: isSelected ? AppColors.navy : AppColors.textHint,
                        size: 22,
                      ),
                      const SizedBox(height: 3),
                      Text(
                        item.label,
                        style: TextStyle(
                          fontSize: 10,
                          fontWeight: isSelected ? FontWeight.w700 : FontWeight.w500,
                          color: isSelected ? AppColors.navy : AppColors.textSecondary,
                        ),
                      ),
                    ],
                  ),
                ),
              );
            }),
          ),
        ),
      ),
    );
  }
}
