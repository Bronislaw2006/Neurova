import 'dart:async';
import 'package:flutter/material.dart';
import '../../../core/theme/app_colors.dart';
import '../../../shared/widgets/neurova_button.dart';

class AiGuidanceScreen extends StatefulWidget {
  final VoidCallback onBack;

  const AiGuidanceScreen({super.key, required this.onBack});

  @override
  State<AiGuidanceScreen> createState() => _AiGuidanceScreenState();
}

class _AiGuidanceScreenState extends State<AiGuidanceScreen> {
  bool _isBreathingActive = false;
  String _currentPhase = 'Inhale';
  int _secondsLeft = 4;
  int _cycleCount = 0;
  Timer? _timer;

  @override
  void dispose() {
    _timer?.cancel();
    super.dispose();
  }

  void _toggleBreathing() {
    if (_isBreathingActive) {
      _timer?.cancel();
      setState(() {
        _isBreathingActive = false;
        _currentPhase = 'Ready';
        _secondsLeft = 4;
      });
    } else {
      setState(() {
        _isBreathingActive = true;
        _currentPhase = 'Inhale';
        _secondsLeft = 4;
        _cycleCount = 0;
      });
      _startBreathingCycle();
    }
  }

  void _startBreathingCycle() {
    _timer = Timer.periodic(const Duration(seconds: 1), (timer) {
      if (!mounted) return;

      setState(() {
        if (_secondsLeft > 1) {
          _secondsLeft--;
        } else {
          // Switch phase: Inhale (4s) -> Hold (7s) -> Exhale (8s)
          if (_currentPhase == 'Inhale') {
            _currentPhase = 'Hold';
            _secondsLeft = 7;
          } else if (_currentPhase == 'Hold') {
            _currentPhase = 'Exhale';
            _secondsLeft = 8;
          } else {
            // Completed 1 cycle
            _cycleCount++;
            if (_cycleCount >= 4) {
              _timer?.cancel();
              _isBreathingActive = false;
              _currentPhase = 'Well Done! 🌿';
              _secondsLeft = 0;
              return;
            }
            _currentPhase = 'Inhale';
            _secondsLeft = 4;
          }
        }
      });
    });
  }

  double get _circleSize {
    if (!_isBreathingActive) return 160;
    if (_currentPhase == 'Inhale') return 220;
    if (_currentPhase == 'Hold') return 220;
    return 140; // Exhale shrink
  }

  Color get _phaseColor {
    if (_currentPhase == 'Inhale') return AppColors.teal;
    if (_currentPhase == 'Hold') return AppColors.navy;
    if (_currentPhase == 'Exhale') return AppColors.sage;
    return AppColors.teal;
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      backgroundColor: AppColors.cream,
      appBar: AppBar(
        leading: IconButton(
          icon: const Icon(Icons.arrow_back_rounded, color: AppColors.navy),
          onPressed: widget.onBack,
        ),
        title: const Text('Grounding & Coping'),
      ),
      body: SafeArea(
        child: SingleChildScrollView(
          padding: const EdgeInsets.symmetric(horizontal: 24, vertical: 16),
          child: Column(
            crossAxisAlignment: CrossAxisAlignment.center,
            children: [
              const Text(
                '4-7-8 Breathing Technique',
                textAlign: TextAlign.center,
                style: TextStyle(
                  fontSize: 24,
                  fontWeight: FontWeight.bold,
                  color: AppColors.navy,
                ),
              ),
              const SizedBox(height: 6),
              const Text(
                'Inhale for 4s, hold for 7s, exhale for 8s to calm the nervous system.',
                textAlign: TextAlign.center,
                style: TextStyle(fontSize: 13, color: AppColors.textSecondary),
              ),
              const SizedBox(height: 40),

              // Animated Breathing Visualizer
              Center(
                child: AnimatedContainer(
                  duration: Duration(seconds: _currentPhase == 'Exhale' ? 8 : (_currentPhase == 'Inhale' ? 4 : 1)),
                  curve: Curves.easeInOut,
                  width: _circleSize,
                  height: _circleSize,
                  decoration: BoxDecoration(
                    color: _phaseColor.withValues(alpha: 0.15),
                    shape: BoxShape.circle,
                    border: Border.all(color: _phaseColor, width: 3),
                    boxShadow: [
                      BoxShadow(
                        color: _phaseColor.withValues(alpha: 0.2),
                        blurRadius: 30,
                        spreadRadius: 6,
                      ),
                    ],
                  ),
                  alignment: Alignment.center,
                  child: Column(
                    mainAxisAlignment: MainAxisAlignment.center,
                    children: [
                      Text(
                        _currentPhase,
                        style: TextStyle(
                          fontSize: 22,
                          fontWeight: FontWeight.bold,
                          color: _phaseColor,
                        ),
                      ),
                      if (_isBreathingActive && _secondsLeft > 0) ...[
                        const SizedBox(height: 6),
                        Text(
                          '$_secondsLeft s',
                          style: TextStyle(
                            fontSize: 32,
                            fontWeight: FontWeight.bold,
                            color: _phaseColor,
                          ),
                        ),
                      ],
                    ],
                  ),
                ),
              ),
              const SizedBox(height: 36),

              Text(
                _isBreathingActive ? 'Cycle ${_cycleCount + 1} of 4' : 'Ready to begin',
                style: const TextStyle(fontSize: 14, fontWeight: FontWeight.w600, color: AppColors.navy),
              ),
              const SizedBox(height: 24),

              NeurovaButton(
                text: _isBreathingActive ? 'Pause Exercise' : 'Start 4-7-8 Breathing',
                onClick: _toggleBreathing,
                backgroundColor: _isBreathingActive ? AppColors.peachDark : AppColors.navy,
              ),
              const SizedBox(height: 32),

              // Sensory Grounding Technique Card (5-4-3-2-1)
              Container(
                padding: const EdgeInsets.all(20),
                decoration: BoxDecoration(
                  color: Colors.white,
                  borderRadius: BorderRadius.circular(22),
                  border: Border.all(color: AppColors.border),
                ),
                child: const Column(
                  crossAxisAlignment: CrossAxisAlignment.start,
                  children: [
                    Row(
                      children: [
                        Text('👁️', style: TextStyle(fontSize: 22)),
                        SizedBox(width: 10),
                        Text(
                          '5-4-3-2-1 Sensory Grounding',
                          style: TextStyle(fontSize: 16, fontWeight: FontWeight.bold, color: AppColors.navy),
                        ),
                      ],
                    ),
                    SizedBox(height: 12),
                    Text(
                      '• 5 things you can SEE around you\n'
                      '• 4 things you can physically TOUCH\n'
                      '• 3 things you can HEAR in the room\n'
                      '• 2 things you can SMELL right now\n'
                      '• 1 positive thing you can SAY to yourself',
                      style: TextStyle(fontSize: 13, color: AppColors.textPrimary, height: 1.6),
                    ),
                  ],
                ),
              ),
              const SizedBox(height: 20),
            ],
          ),
        ),
      ),
    );
  }
}
