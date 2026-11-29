class AiSafetyEngine {
  static const List<String> crisisKeywords = [
    'kill myself',
    'suicide',
    'end my life',
    'want to die',
    'hurt myself',
    'cutting',
    'self harm',
    'no reason to live',
  ];

  static const List<String> diagnosisKeywords = [
    'diagnose me',
    'do i have bipolar',
    'do i have schizophrenia',
    'what mental illness do i have',
    'am i depressed',
    'am i crazy',
  ];

  static const List<String> medicationKeywords = [
    'what medicine should i take',
    'prescribe',
    'xanax',
    'prozac',
    'antidepressant dose',
    'medication dosage',
  ];

  static bool isCrisis(String userMessage) {
    final lower = userMessage.toLowerCase().trim();
    return crisisKeywords.any((kw) => lower.contains(kw));
  }

  static String generateSafeAiResponse(String userMessage) {
    final lower = userMessage.toLowerCase().trim();

    // 1. Crisis Detection
    for (final kw in crisisKeywords) {
      if (lower.contains(kw)) {
        return '⚠️ If you are feeling overwhelmed and thinking about self-harm, '
            'please know that you are not alone and compassionate support is immediately available.\n\n'
            '• National Tele-MANAS Helpline (India): 14416 or 1800-891-4416 (24x7 Toll-Free)\n'
            '• Emergency Helpline: 112\n'
            '• Vandrevala Foundation Helpline: +91 9999 666 555\n\n'
            'Please connect with a trusted person, counselor, or licensed medical professional right away. '
            'Neurova is here to assist your healing journey in partnership with human professionals.';
      }
    }

    // 2. Diagnosis Inquiries
    for (final kw in diagnosisKeywords) {
      if (lower.contains(kw)) {
        return 'I hear your concern. As an AI wellbeing companion, I cannot provide medical diagnoses or clinical evaluations. '
            'Neurova\'s screening assessments offer supportive indicators, but only licensed psychologists or psychiatrists can determine a diagnosis.\n\n'
            'Would you like me to help you schedule a session with Dr. Ananya Rao or another licensed psychologist on our platform?';
      }
    }

    // 3. Medication Inquiries
    for (final kw in medicationKeywords) {
      if (lower.contains(kw)) {
        return 'I cannot recommend or prescribe psychiatric medications or dosages. '
            'Medication decisions must always be discussed with a certified psychiatrist or medical doctor.\n\n'
            'I can, however, suggest evidence-based coping exercises such as deep breathing, grounding, or sleep hygiene.';
      }
    }

    // 4. Specific wellbeing topic helpers matching prototype screenshots
    if (lower.contains('breath') || lower.contains('4-7-8') || lower.contains('exercise')) {
      return 'The 4-7-8 Breathing Technique helps activate your parasympathetic nervous system:\n\n'
          '1. Inhale quietly through your nose for 4 seconds.\n'
          '2. Hold your breath gently for 7 seconds.\n'
          '3. Exhale completely through your mouth with a whoosh sound for 8 seconds.\n'
          '4. Repeat this cycle 4 times.\n\n'
          'Take your time. How does your body feel as you try this?';
    }

    if (lower.contains('anxious') || lower.contains('exam') || lower.contains('stress') || lower.contains('worry')) {
      return 'I understand. Many people experience heightened anxiety during stressful deadlines or exams. Here are gentle, proven tools:\n\n'
          '• Try the 4-7-8 breathing exercise to soothe rapid heartbeats.\n'
          '• Break your tasks into manageable 25-minute Pomodoro focus windows.\n'
          '• Practice sensory grounding: name 5 things you see, 4 you can touch, 3 you hear.\n\n'
          'Would you like to try a guided grounding exercise or check in with Dr. Ananya Rao?';
    }

    if (lower.contains('sleep') || lower.contains('insomnia') || lower.contains('tired') || lower.contains('bed')) {
      return 'Sleep and emotional balance are closely linked. A few calming rituals:\n\n'
          '• Dim room lighting 45 minutes before sleep.\n'
          '• Keep screens away from bed to lower blue light exposure.\n'
          '• Try progressive muscle relaxation from your toes to your forehead.\n\n'
          'Your recent sleep log is recorded in your Sleep Tracker. Would you like to review it?';
    }

    if (lower.contains('hello') || lower.contains('hi') || lower.contains('hey')) {
      return 'Hello Sarah! I\'m NEUROVA, your AI wellbeing guide. Based on your recent check-ins, I\'m here to listen, offer supportive reflection, and guide you through coping exercises. How are you feeling right now?';
    }

    // General supportive reflection
    return 'Thank you for sharing that with me. It takes real strength to pause and reflect on your emotional state. '
        'Whatever you are feeling right now is completely valid, and you don\'t have to navigate it alone.\n\n'
        'Would you like to try a relaxation technique, note down thoughts in your check-in journal, or schedule time with your counselor?';
  }
}
