import 'package:flutter/material.dart';
import '../../../core/theme/app_colors.dart';
import '../../../data/models/mood_model.dart';
import '../../../shared/widgets/mood_selector.dart';
import '../../../shared/widgets/neurova_button.dart';

class DailyCheckInScreen extends StatefulWidget {
  final Function(MoodType mood, List<String> tags, String note, int energy) onCheckInSubmit;
  final VoidCallback onBack;

  const DailyCheckInScreen({
    super.key,
    required this.onCheckInSubmit,
    required this.onBack,
  });

  @override
  State<DailyCheckInScreen> createState() => _DailyCheckInScreenState();
}

class _DailyCheckInScreenState extends State<DailyCheckInScreen> {
  int _currentStep = 1;
  MoodType _selectedMood = MoodType.good;
  final Set<String> _selectedTags = {'Calm', 'Focused'};
  int _energyLevel = 4;
  final _noteController = TextEditingController(
    text: 'Feeling slightly better after morning meditation, but dreading the work week.',
  );

  final List<String> _moodTags = [
    'Calm',
    'Anxious',
    'Joyful',
    'Exhausted',
    'Focused',
    'Overwhelmed',
    'Restless',
    'Grateful',
    'Tired',
  ];

  @override
  void dispose() {
    _noteController.dispose();
    super.dispose();
  }

  void _handleNext() {
    if (_currentStep < 3) {
      setState(() => _currentStep++);
    } else {
      widget.onCheckInSubmit(
        _selectedMood,
        _selectedTags.toList(),
        _noteController.text,
        _energyLevel,
      );
    }
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      backgroundColor: AppColors.cream,
      appBar: AppBar(
        leading: IconButton(
          icon: const Icon(Icons.arrow_back_rounded, color: AppColors.navy),
          onPressed: () {
            if (_currentStep > 1) {
              setState(() => _currentStep--);
            } else {
              widget.onBack();
            }
          },
        ),
        title: Text('Step $_currentStep of 3'),
      ),
      body: SafeArea(
        child: Padding(
          padding: const EdgeInsets.symmetric(horizontal: 24, vertical: 16),
          child: Column(
            crossAxisAlignment: CrossAxisAlignment.start,
            children: [
              // Progress Bar
              ClipRRect(
                borderRadius: BorderRadius.circular(10),
                child: LinearProgressIndicator(
                  value: _currentStep / 3,
                  backgroundColor: AppColors.border,
                  valueColor: const AlwaysStoppedAnimation<Color>(AppColors.navy),
                  minHeight: 6,
                ),
              ),
              const SizedBox(height: 24),

              Expanded(
                child: SingleChildScrollView(
                  child: _buildStepContent(),
                ),
              ),

              NeurovaButton(
                text: _currentStep == 3 ? 'Complete Check-in' : 'Continue',
                onClick: _handleNext,
              ),
              const SizedBox(height: 12),
            ],
          ),
        ),
      ),
    );
  }

  Widget _buildStepContent() {
    switch (_currentStep) {
      case 1:
        // Step 1: Mood selection & Tags (matching Screen 09)
        return Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: [
            const Text(
              "What's your mood\nright now?",
              style: TextStyle(
                fontSize: 26,
                fontWeight: FontWeight.bold,
                color: AppColors.navy,
                height: 1.25,
              ),
            ),
            const SizedBox(height: 8),
            const Text(
              'Select the emotion that best captures your current mental state.',
              style: TextStyle(fontSize: 13, color: AppColors.textSecondary),
            ),
            const SizedBox(height: 28),

            Container(
              padding: const EdgeInsets.all(16),
              decoration: BoxDecoration(
                color: Colors.white,
                borderRadius: BorderRadius.circular(20),
                border: Border.all(color: AppColors.border),
              ),
              child: MoodSelector(
                selectedMood: _selectedMood,
                onMoodSelected: (m) => setState(() => _selectedMood = m),
              ),
            ),
            const SizedBox(height: 28),

            const Text(
              'Select feeling tags:',
              style: TextStyle(
                fontSize: 15,
                fontWeight: FontWeight.bold,
                color: AppColors.navy,
              ),
            ),
            const SizedBox(height: 12),

            Wrap(
              spacing: 10,
              runSpacing: 10,
              children: _moodTags.map((tag) {
                final isSelected = _selectedTags.contains(tag);
                return FilterChip(
                  label: Text(tag),
                  selected: isSelected,
                  onSelected: (selected) {
                    setState(() {
                      if (selected) {
                        _selectedTags.add(tag);
                      } else {
                        _selectedTags.remove(tag);
                      }
                    });
                  },
                  backgroundColor: Colors.white,
                  selectedColor: AppColors.navy,
                  labelStyle: TextStyle(
                    fontSize: 13,
                    fontWeight: isSelected ? FontWeight.bold : FontWeight.w500,
                    color: isSelected ? Colors.white : AppColors.navy,
                  ),
                  shape: RoundedRectangleBorder(
                    borderRadius: BorderRadius.circular(20),
                    side: BorderSide(
                      color: isSelected ? AppColors.navy : AppColors.border,
                    ),
                  ),
                );
              }).toList(),
            ),
          ],
        );

      case 2:
        // Step 2: Energy & Physiological state
        return Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: [
            const Text(
              'How is your energy\nand physical tension?',
              style: TextStyle(
                fontSize: 26,
                fontWeight: FontWeight.bold,
                color: AppColors.navy,
                height: 1.25,
              ),
            ),
            const SizedBox(height: 8),
            const Text(
              'Your physical body directly influences cognitive resilience.',
              style: TextStyle(fontSize: 13, color: AppColors.textSecondary),
            ),
            const SizedBox(height: 32),

            Container(
              padding: const EdgeInsets.all(20),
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
                      const Text(
                        'Energy Level',
                        style: TextStyle(
                          fontSize: 16,
                          fontWeight: FontWeight.bold,
                          color: AppColors.navy,
                        ),
                      ),
                      Text(
                        '$_energyLevel / 5',
                        style: const TextStyle(
                          fontSize: 16,
                          fontWeight: FontWeight.bold,
                          color: AppColors.teal,
                        ),
                      ),
                    ],
                  ),
                  const SizedBox(height: 12),
                  Slider(
                    value: _energyLevel.toDouble(),
                    min: 1,
                    max: 5,
                    divisions: 4,
                    activeColor: AppColors.teal,
                    inactiveColor: AppColors.border,
                    onChanged: (val) => setState(() => _energyLevel = val.toInt()),
                  ),
                  const Row(
                    mainAxisAlignment: MainAxisAlignment.spaceBetween,
                    children: [
                      Text('Exhausted (1)', style: TextStyle(fontSize: 11, color: AppColors.textHint)),
                      Text('Balanced (3)', style: TextStyle(fontSize: 11, color: AppColors.textHint)),
                      Text('Energized (5)', style: TextStyle(fontSize: 11, color: AppColors.textHint)),
                    ],
                  ),
                ],
              ),
            ),
          ],
        );

      case 3:
      default:
        // Step 3: Journal Note (matching Screen 09 & 11)
        return Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: [
            const Text(
              'Add a personal note\nfor your psychologist',
              style: TextStyle(
                fontSize: 26,
                fontWeight: FontWeight.bold,
                color: AppColors.navy,
                height: 1.25,
              ),
            ),
            const SizedBox(height: 8),
            const Text(
              'What events or thoughts shaped your day? Your psychologist reviews these notes prior to sessions.',
              style: TextStyle(fontSize: 13, color: AppColors.textSecondary),
            ),
            const SizedBox(height: 24),

            TextField(
              controller: _noteController,
              maxLines: 6,
              style: const TextStyle(fontSize: 14, color: AppColors.textPrimary),
              decoration: InputDecoration(
                hintText: 'Type your reflection here...',
                filled: true,
                fillColor: Colors.white,
                contentPadding: const EdgeInsets.all(18),
                border: OutlineInputBorder(
                  borderRadius: BorderRadius.circular(18),
                  borderSide: const BorderSide(color: AppColors.border),
                ),
                enabledBorder: OutlineInputBorder(
                  borderRadius: BorderRadius.circular(18),
                  borderSide: const BorderSide(color: AppColors.border),
                ),
                focusedBorder: OutlineInputBorder(
                  borderRadius: BorderRadius.circular(18),
                  borderSide: const BorderSide(color: AppColors.navy, width: 1.5),
                ),
              ),
            ),
          ],
        );
    }
  }
}
