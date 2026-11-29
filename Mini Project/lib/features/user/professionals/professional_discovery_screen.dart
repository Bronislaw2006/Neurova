import 'package:flutter/material.dart';
import '../../../core/theme/app_colors.dart';
import '../../../data/models/user_model.dart';

class ProfessionalDiscoveryScreen extends StatefulWidget {
  final List<UserModel> professionals;
  final ValueChanged<UserModel> onSelectProfessional;
  final VoidCallback onBack;

  const ProfessionalDiscoveryScreen({
    super.key,
    required this.professionals,
    required this.onSelectProfessional,
    required this.onBack,
  });

  @override
  State<ProfessionalDiscoveryScreen> createState() => _ProfessionalDiscoveryScreenState();
}

class _ProfessionalDiscoveryScreenState extends State<ProfessionalDiscoveryScreen> {
  String _searchQuery = '';
  String _selectedFilterChip = 'All';
  final List<String> _filters = ['All', 'Clinical Psychologists', 'Counsellors', 'Online Now'];

  @override
  Widget build(BuildContext context) {
    final filtered = widget.professionals.filterList((prof) {
      final matchesQuery = prof.fullName.toLowerCase().contains(_searchQuery.toLowerCase()) ||
          prof.specialization.toLowerCase().contains(_searchQuery.toLowerCase()) ||
          prof.occupation.toLowerCase().contains(_searchQuery.toLowerCase());

      final matchesChip = switch (_selectedFilterChip) {
        'Clinical Psychologists' => prof.role == UserRole.psychologist,
        'Counsellors' => prof.role == UserRole.counsellor,
        'Online Now' => prof.isOnline,
        _ => true,
      };

      return matchesQuery && matchesChip;
    });

    return Scaffold(
      backgroundColor: AppColors.cream,
      appBar: AppBar(
        leading: IconButton(
          icon: const Icon(Icons.arrow_back_rounded, color: AppColors.navy),
          onPressed: widget.onBack,
        ),
        title: const Text('Find a Professional'),
      ),
      body: SafeArea(
        child: SingleChildScrollView(
          padding: const EdgeInsets.symmetric(horizontal: 20, vertical: 12),
          child: Column(
            crossAxisAlignment: CrossAxisAlignment.start,
            children: [
              // Search Bar (matching Screen 33)
              TextField(
                onChanged: (val) => setState(() => _searchQuery = val),
                style: const TextStyle(fontSize: 14, color: AppColors.textPrimary),
                decoration: InputDecoration(
                  hintText: 'Search by doctor name or specialty...',
                  hintStyle: const TextStyle(fontSize: 14, color: AppColors.textHint),
                  prefixIcon: const Icon(Icons.search_rounded, color: AppColors.navy, size: 22),
                  filled: true,
                  fillColor: Colors.white,
                  contentPadding: const EdgeInsets.symmetric(horizontal: 16, vertical: 14),
                  border: OutlineInputBorder(
                    borderRadius: BorderRadius.circular(24),
                    borderSide: const BorderSide(color: AppColors.border),
                  ),
                ),
              ),
              const SizedBox(height: 14),

              // Filter Chips
              SingleChildScrollView(
                scrollDirection: Axis.horizontal,
                child: Row(
                  children: _filters.map((filter) {
                    final isSelected = _selectedFilterChip == filter;
                    return Padding(
                      padding: const EdgeInsets.only(right: 8),
                      child: FilterChip(
                        label: Text(filter),
                        selected: isSelected,
                        onSelected: (_) => setState(() => _selectedFilterChip = filter),
                        backgroundColor: Colors.white,
                        selectedColor: AppColors.navy,
                        labelStyle: TextStyle(
                          fontSize: 12,
                          fontWeight: isSelected ? FontWeight.bold : FontWeight.w500,
                          color: isSelected ? Colors.white : AppColors.navy,
                        ),
                        shape: RoundedRectangleBorder(
                          borderRadius: BorderRadius.circular(18),
                          side: BorderSide(
                            color: isSelected ? AppColors.navy : AppColors.border,
                          ),
                        ),
                      ),
                    );
                  }).toList(),
                ),
              ),
              const SizedBox(height: 20),

              // Doctor List (matching Screen 33)
              ...filtered.map((prof) {
                return Padding(
                  padding: const EdgeInsets.only(bottom: 14),
                  child: _ProfessionalCard(
                    professional: prof,
                    onTap: () => widget.onSelectProfessional(prof),
                  ),
                );
              }),
            ],
          ),
        ),
      ),
    );
  }
}

extension on List<UserModel> {
  List<UserModel> filterList(bool Function(UserModel) test) {
    return where(test).toList();
  }
}

class _ProfessionalCard extends StatelessWidget {
  final UserModel professional;
  final VoidCallback onTap;

  const _ProfessionalCard({
    required this.professional,
    required this.onTap,
  });

  @override
  Widget build(BuildContext context) {
    return InkWell(
      onTap: onTap,
      borderRadius: BorderRadius.circular(22),
      child: Container(
        padding: const EdgeInsets.all(18),
        decoration: BoxDecoration(
          color: Colors.white,
          borderRadius: BorderRadius.circular(22),
          border: Border.all(color: AppColors.border),
          boxShadow: [
            BoxShadow(
              color: Colors.black.withValues(alpha: 0.02),
              blurRadius: 8,
              offset: const Offset(0, 3),
            ),
          ],
        ),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: [
            Row(
              children: [
                Container(
                  width: 52,
                  height: 52,
                  decoration: BoxDecoration(
                    color: AppColors.peach,
                    shape: BoxShape.circle,
                    border: Border.all(color: AppColors.border),
                  ),
                  alignment: Alignment.center,
                  child: Text(
                    professional.gender == 'Female' ? '👩‍⚕️' : '👨‍⚕️',
                    style: const TextStyle(fontSize: 26),
                  ),
                ),
                const SizedBox(width: 14),
                Expanded(
                  child: Column(
                    crossAxisAlignment: CrossAxisAlignment.start,
                    children: [
                      Row(
                        children: [
                          Text(
                            professional.fullName,
                            style: const TextStyle(
                              fontSize: 16,
                              fontWeight: FontWeight.bold,
                              color: AppColors.navy,
                            ),
                          ),
                          const SizedBox(width: 6),
                          const Icon(Icons.verified_rounded, size: 16, color: AppColors.teal),
                        ],
                      ),
                      const SizedBox(height: 2),
                      Text(
                        '${professional.occupation} • ${professional.experienceYears}y exp',
                        style: const TextStyle(fontSize: 12, color: AppColors.textSecondary),
                      ),
                      const SizedBox(height: 4),
                      Row(
                        children: [
                          const Icon(Icons.star_rounded, size: 15, color: Color(0xFFF59E0B)),
                          const SizedBox(width: 3),
                          Text(
                            '${professional.rating} (${professional.reviewCount} reviews)',
                            style: const TextStyle(fontSize: 11, fontWeight: FontWeight.bold, color: AppColors.navy),
                          ),
                        ],
                      ),
                    ],
                  ),
                ),
              ],
            ),
            const SizedBox(height: 12),
            Text(
              professional.specialization,
              style: const TextStyle(fontSize: 12, color: AppColors.teal, fontWeight: FontWeight.w600),
            ),
            const SizedBox(height: 6),
            Text(
              professional.bio,
              maxLines: 2,
              overflow: TextOverflow.ellipsis,
              style: const TextStyle(fontSize: 12, color: AppColors.textSecondary, height: 1.4),
            ),
            const Divider(height: 20),
            Row(
              mainAxisAlignment: MainAxisAlignment.spaceBetween,
              children: [
                Text(
                  professional.consultationFee,
                  style: const TextStyle(
                    fontSize: 13,
                    fontWeight: FontWeight.bold,
                    color: AppColors.navy,
                  ),
                ),
                Container(
                  padding: const EdgeInsets.symmetric(horizontal: 14, vertical: 6),
                  decoration: BoxDecoration(
                    color: AppColors.navy,
                    borderRadius: BorderRadius.circular(16),
                  ),
                  child: const Text(
                    'Book Session',
                    style: TextStyle(
                      fontSize: 12,
                      fontWeight: FontWeight.bold,
                      color: Colors.white,
                    ),
                  ),
                ),
              ],
            ),
          ],
        ),
      ),
    );
  }
}
