import 'package:flutter/material.dart';
import '../../../core/theme/app_colors.dart';
import '../../../data/models/user_model.dart';
import '../../../data/models/appointment_model.dart';
import '../../../shared/widgets/neurova_button.dart';

class SelectDateTimeScreen extends StatefulWidget {
  final UserModel professional;
  final Function(String date, String timeSlot, AppointmentType type) onConfirmBooking;
  final VoidCallback onBack;

  const SelectDateTimeScreen({
    super.key,
    required this.professional,
    required this.onConfirmBooking,
    required this.onBack,
  });

  @override
  State<SelectDateTimeScreen> createState() => _SelectDateTimeScreenState();
}

class _SelectDateTimeScreenState extends State<SelectDateTimeScreen> {
  int _selectedDateIndex = 0;
  String _selectedTimeSlot = '10:00 AM - 10:50 AM';
  AppointmentType _selectedType = AppointmentType.online;

  final List<(String, String)> _dates = [
    ('Oct 12', 'Mon'),
    ('Oct 13', 'Tue'),
    ('Oct 14', 'Wed'),
    ('Oct 15', 'Thu'),
    ('Oct 16', 'Fri'),
  ];

  final List<String> _morningSlots = [
    '09:00 AM - 09:50 AM',
    '10:00 AM - 10:50 AM',
    '11:30 AM - 12:20 PM',
  ];

  final List<String> _afternoonSlots = [
    '02:00 PM - 02:50 PM',
    '03:30 PM - 04:20 PM',
    '05:00 PM - 05:50 PM',
  ];

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      backgroundColor: AppColors.cream,
      appBar: AppBar(
        leading: IconButton(
          icon: const Icon(Icons.arrow_back_rounded, color: AppColors.navy),
          onPressed: widget.onBack,
        ),
        title: const Text('Select Date & Time'),
      ),
      body: SafeArea(
        child: SingleChildScrollView(
          padding: const EdgeInsets.symmetric(horizontal: 20, vertical: 12),
          child: Column(
            crossAxisAlignment: CrossAxisAlignment.start,
            children: [
              // Doctor Mini Banner
              Container(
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
                      decoration: const BoxDecoration(
                        color: AppColors.peach,
                        shape: BoxShape.circle,
                      ),
                      alignment: Alignment.center,
                      child: Text(widget.professional.gender == 'Female' ? '👩‍⚕️' : '👨‍⚕️', style: const TextStyle(fontSize: 22)),
                    ),
                    const SizedBox(width: 12),
                    Expanded(
                      child: Column(
                        crossAxisAlignment: CrossAxisAlignment.start,
                        children: [
                          Text(
                            widget.professional.fullName,
                            style: const TextStyle(fontSize: 15, fontWeight: FontWeight.bold, color: AppColors.navy),
                          ),
                          Text(
                            '${widget.professional.occupation} • ${widget.professional.consultationFee}',
                            style: const TextStyle(fontSize: 12, color: AppColors.textSecondary),
                          ),
                        ],
                      ),
                    ),
                  ],
                ),
              ),
              const SizedBox(height: 24),

              // Date Picker Chips
              const Text(
                'Available Dates (October 2026)',
                style: TextStyle(fontSize: 16, fontWeight: FontWeight.bold, color: AppColors.navy),
              ),
              const SizedBox(height: 12),

              SingleChildScrollView(
                scrollDirection: Axis.horizontal,
                child: Row(
                  children: List.generate(_dates.length, (i) {
                    final d = _dates[i];
                    final isSelected = _selectedDateIndex == i;

                    return Padding(
                      padding: const EdgeInsets.only(right: 10),
                      child: InkWell(
                        onTap: () => setState(() => _selectedDateIndex = i),
                        borderRadius: BorderRadius.circular(18),
                        child: AnimatedContainer(
                          duration: const Duration(milliseconds: 150),
                          padding: const EdgeInsets.symmetric(horizontal: 18, vertical: 14),
                          decoration: BoxDecoration(
                            color: isSelected ? AppColors.navy : Colors.white,
                            borderRadius: BorderRadius.circular(18),
                            border: Border.all(
                              color: isSelected ? AppColors.navy : AppColors.border,
                            ),
                          ),
                          child: Column(
                            children: [
                              Text(
                                d.$2,
                                style: TextStyle(
                                  fontSize: 12,
                                  fontWeight: FontWeight.w600,
                                  color: isSelected ? Colors.white.withValues(alpha: 0.8) : AppColors.textHint,
                                ),
                              ),
                              const SizedBox(height: 4),
                              Text(
                                d.$1,
                                style: TextStyle(
                                  fontSize: 15,
                                  fontWeight: FontWeight.bold,
                                  color: isSelected ? Colors.white : AppColors.navy,
                                ),
                              ),
                            ],
                          ),
                        ),
                      ),
                    );
                  }),
                ),
              ),
              const SizedBox(height: 24),

              // Consultation Mode Toggle (Video vs In-person)
              const Text(
                'Consultation Mode',
                style: TextStyle(fontSize: 16, fontWeight: FontWeight.bold, color: AppColors.navy),
              ),
              const SizedBox(height: 12),

              Row(
                children: [
                  Expanded(
                    child: _ModeChip(
                      icon: Icons.videocam_rounded,
                      label: 'Video Call',
                      isSelected: _selectedType == AppointmentType.online,
                      onTap: () => setState(() => _selectedType = AppointmentType.online),
                    ),
                  ),
                  const SizedBox(width: 12),
                  Expanded(
                    child: _ModeChip(
                      icon: Icons.location_on_rounded,
                      label: 'In-person',
                      isSelected: _selectedType == AppointmentType.inPerson,
                      onTap: () => setState(() => _selectedType = AppointmentType.inPerson),
                    ),
                  ),
                ],
              ),
              const SizedBox(height: 24),

              // Time Slots (Morning & Afternoon)
              const Text(
                'Morning Time Slots',
                style: TextStyle(fontSize: 15, fontWeight: FontWeight.bold, color: AppColors.navy),
              ),
              const SizedBox(height: 10),

              Wrap(
                spacing: 10,
                runSpacing: 10,
                children: _morningSlots.map((slot) => _buildSlotChip(slot)).toList(),
              ),
              const SizedBox(height: 20),

              const Text(
                'Afternoon & Evening Slots',
                style: TextStyle(fontSize: 15, fontWeight: FontWeight.bold, color: AppColors.navy),
              ),
              const SizedBox(height: 10),

              Wrap(
                spacing: 10,
                runSpacing: 10,
                children: _afternoonSlots.map((slot) => _buildSlotChip(slot)).toList(),
              ),
              const SizedBox(height: 32),

              NeurovaButton(
                text: 'Confirm Booking',
                onClick: () {
                  final date = '${_dates[_selectedDateIndex].$2}, ${_dates[_selectedDateIndex].$1} 2026';
                  widget.onConfirmBooking(date, _selectedTimeSlot, _selectedType);
                },
              ),
              const SizedBox(height: 14),
            ],
          ),
        ),
      ),
    );
  }

  Widget _buildSlotChip(String slot) {
    final isSelected = _selectedTimeSlot == slot;
    return InkWell(
      onTap: () => setState(() => _selectedTimeSlot = slot),
      borderRadius: BorderRadius.circular(18),
      child: Container(
        padding: const EdgeInsets.symmetric(horizontal: 14, vertical: 10),
        decoration: BoxDecoration(
          color: isSelected ? AppColors.navy : Colors.white,
          borderRadius: BorderRadius.circular(18),
          border: Border.all(color: isSelected ? AppColors.navy : AppColors.border),
        ),
        child: Text(
          slot,
          style: TextStyle(
            fontSize: 12,
            fontWeight: FontWeight.bold,
            color: isSelected ? Colors.white : AppColors.navy,
          ),
        ),
      ),
    );
  }
}

class _ModeChip extends StatelessWidget {
  final IconData icon;
  final String label;
  final bool isSelected;
  final VoidCallback onTap;

  const _ModeChip({
    required this.icon,
    required this.label,
    required this.isSelected,
    required this.onTap,
  });

  @override
  Widget build(BuildContext context) {
    return InkWell(
      onTap: onTap,
      borderRadius: BorderRadius.circular(18),
      child: Container(
        padding: const EdgeInsets.symmetric(vertical: 14),
        decoration: BoxDecoration(
          color: isSelected ? AppColors.navy : Colors.white,
          borderRadius: BorderRadius.circular(18),
          border: Border.all(color: isSelected ? AppColors.navy : AppColors.border),
        ),
        child: Row(
          mainAxisAlignment: MainAxisAlignment.center,
          children: [
            Icon(icon, size: 18, color: isSelected ? Colors.white : AppColors.navy),
            const SizedBox(width: 8),
            Text(
              label,
              style: TextStyle(
                fontSize: 13,
                fontWeight: FontWeight.bold,
                color: isSelected ? Colors.white : AppColors.navy,
              ),
            ),
          ],
        ),
      ),
    );
  }
}
