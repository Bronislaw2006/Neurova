import 'package:flutter/material.dart';
import '../../core/theme/app_colors.dart';
import '../../data/models/user_model.dart';
import '../../data/models/appointment_model.dart';

class ProfHomeScreen extends StatelessWidget {
  final UserModel professional;
  final List<AppointmentModel> todayAppointments;
  final ValueChanged<UserModel> onOpenPatientProfile;
  final VoidCallback onStartVideo;
  final VoidCallback onOpenSessionNotes;

  const ProfHomeScreen({
    super.key,
    required this.professional,
    required this.todayAppointments,
    required this.onOpenPatientProfile,
    required this.onStartVideo,
    required this.onOpenSessionNotes,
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
              // Top Doctor Greeting Header
              Row(
                mainAxisAlignment: MainAxisAlignment.spaceBetween,
                children: [
                  Row(
                    children: [
                      Container(
                        width: 48,
                        height: 48,
                        decoration: const BoxDecoration(
                          color: AppColors.peach,
                          shape: BoxShape.circle,
                        ),
                        alignment: Alignment.center,
                        child: Text(
                          professional.gender == 'Female' ? '👩‍⚕️' : '👨‍⚕️',
                          style: const TextStyle(fontSize: 24),
                        ),
                      ),
                      const SizedBox(width: 12),
                      Column(
                        crossAxisAlignment: CrossAxisAlignment.start,
                        children: [
                          const Text('Welcome back,', style: TextStyle(fontSize: 12, color: AppColors.textSecondary)),
                          Text(
                            professional.fullName,
                            style: const TextStyle(fontSize: 18, fontWeight: FontWeight.bold, color: AppColors.navy),
                          ),
                          Text(
                            '${professional.occupation} • Online',
                            style: const TextStyle(fontSize: 11, color: AppColors.sage),
                          ),
                        ],
                      ),
                    ],
                  ),
                  Container(
                    padding: const EdgeInsets.symmetric(horizontal: 10, vertical: 4),
                    decoration: BoxDecoration(
                      color: AppColors.sageLight,
                      borderRadius: BorderRadius.circular(12),
                      border: Border.all(color: AppColors.sageBorder),
                    ),
                    child: const Text('PRO SUITE', style: TextStyle(fontSize: 11, fontWeight: FontWeight.bold, color: AppColors.sage)),
                  ),
                ],
              ),
              const SizedBox(height: 20),

              // Quick Statistics Row
              Row(
                children: [
                  _buildStatTile('Scheduled', '${todayAppointments.length}', AppColors.sky, AppColors.skyDark),
                  const SizedBox(width: 10),
                  _buildStatTile('Pending Review', '2', AppColors.peach, AppColors.peachDark),
                  const SizedBox(width: 10),
                  _buildStatTile('Active Caseload', '14', AppColors.sageLight, AppColors.sage),
                ],
              ),
              const SizedBox(height: 24),

              // Today's Consultation Schedule (matching Page 7 Schedule in Document Prototype)
              Row(
                mainAxisAlignment: MainAxisAlignment.spaceBetween,
                children: [
                  const Text(
                    "Today's Appointments",
                    style: TextStyle(fontSize: 17, fontWeight: FontWeight.bold, color: AppColors.navy),
                  ),
                  Text(
                    '${todayAppointments.length} sessions',
                    style: const TextStyle(fontSize: 12, color: AppColors.textSecondary),
                  ),
                ],
              ),
              const SizedBox(height: 12),

              ...todayAppointments.map((apt) {
                return Padding(
                  padding: const EdgeInsets.only(bottom: 12),
                  child: Container(
                    padding: const EdgeInsets.all(16),
                    decoration: BoxDecoration(
                      color: Colors.white,
                      borderRadius: BorderRadius.circular(20),
                      border: Border.all(color: AppColors.border),
                    ),
                    child: Column(
                      crossAxisAlignment: CrossAxisAlignment.start,
                      children: [
                        Row(
                          mainAxisAlignment: MainAxisAlignment.spaceBetween,
                          children: [
                            Row(
                              children: [
                                Text(
                                  apt.timeSlot.split(' - ').first,
                                  style: const TextStyle(fontSize: 14, fontWeight: FontWeight.bold, color: AppColors.navy),
                                ),
                                const SizedBox(width: 8),
                                Container(
                                  padding: const EdgeInsets.symmetric(horizontal: 8, vertical: 2),
                                  decoration: BoxDecoration(
                                    color: apt.type == AppointmentType.online ? AppColors.sky : AppColors.peach,
                                    borderRadius: BorderRadius.circular(8),
                                  ),
                                  child: Text(
                                    apt.type == AppointmentType.online ? 'Video Consult' : 'In-person',
                                    style: TextStyle(
                                      fontSize: 10,
                                      fontWeight: FontWeight.bold,
                                      color: apt.type == AppointmentType.online ? AppColors.skyDark : AppColors.peachDark,
                                    ),
                                  ),
                                ),
                              ],
                            ),
                            Container(
                              padding: const EdgeInsets.symmetric(horizontal: 8, vertical: 2),
                              decoration: BoxDecoration(
                                color: AppColors.lavender,
                                borderRadius: BorderRadius.circular(8),
                              ),
                              child: const Text(
                                'AI Summary Ready',
                                style: TextStyle(fontSize: 10, fontWeight: FontWeight.bold, color: AppColors.lavenderDark),
                              ),
                            ),
                          ],
                        ),
                        const SizedBox(height: 8),
                        Text(
                          apt.userName,
                          style: const TextStyle(fontSize: 16, fontWeight: FontWeight.bold, color: AppColors.navy),
                        ),
                        const SizedBox(height: 4),
                        Text(
                          apt.notes,
                          style: const TextStyle(fontSize: 12, color: AppColors.textSecondary),
                        ),
                        const Divider(height: 20),
                        Row(
                          mainAxisAlignment: MainAxisAlignment.end,
                          children: [
                            TextButton.icon(
                              onPressed: () {
                                onOpenPatientProfile(
                                  UserModel(
                                    id: apt.userId,
                                    fullName: apt.userName,
                                    email: '${apt.userId}@example.com',
                                    phone: '+91 98201 43210',
                                    role: UserRole.patient,
                                    age: 28,
                                    occupation: 'Product Manager',
                                  ),
                                );
                              },
                              icon: const Icon(Icons.person_outline, size: 16, color: AppColors.navy),
                              label: const Text('Open Profile', style: TextStyle(fontSize: 12, fontWeight: FontWeight.bold, color: AppColors.navy)),
                            ),
                            const SizedBox(width: 8),
                            ElevatedButton.icon(
                              onPressed: onStartVideo,
                              style: ElevatedButton.styleFrom(
                                backgroundColor: AppColors.navy,
                                foregroundColor: Colors.white,
                                padding: const EdgeInsets.symmetric(horizontal: 14, vertical: 8),
                                shape: RoundedRectangleBorder(borderRadius: BorderRadius.circular(16)),
                                elevation: 0,
                              ),
                              icon: const Icon(Icons.videocam_rounded, size: 16),
                              label: const Text('Start Video', style: TextStyle(fontSize: 12, fontWeight: FontWeight.bold)),
                            ),
                          ],
                        ),
                      ],
                    ),
                  ),
                );
              }),
            ],
          ),
        ),
      ),
    );
  }

  Widget _buildStatTile(String label, String value, Color bg, Color textColor) {
    return Expanded(
      child: Container(
        padding: const EdgeInsets.all(14),
        decoration: BoxDecoration(
          color: bg,
          borderRadius: BorderRadius.circular(18),
        ),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: [
            Text(value, style: TextStyle(fontSize: 22, fontWeight: FontWeight.bold, color: textColor)),
            const SizedBox(height: 2),
            Text(label, style: TextStyle(fontSize: 11, fontWeight: FontWeight.w600, color: textColor)),
          ],
        ),
      ),
    );
  }
}
