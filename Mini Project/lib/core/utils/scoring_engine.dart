class ScoringEngine {
  static (String severity, String interpretation) evaluatePhq9(int score) {
    if (score <= 4) {
      return (
        'Minimal',
        'Your score indicates minimal or absent depressive symptoms. Keep sustaining your positive habits and support networks.'
      );
    } else if (score <= 9) {
      return (
        'Mild',
        'Your score suggests mild depressive symptoms. It\'s a good time to focus on self-care, daily routines, and talking through thoughts with a supportive person.'
      );
    } else if (score <= 14) {
      return (
        'Moderate',
        'Your score suggests moderate depressive symptoms. Engaging in structured cognitive activities and scheduling a consultation with a licensed psychologist is recommended.'
      );
    } else if (score <= 19) {
      return (
        'Moderately Severe',
        'Your score indicates moderately severe symptoms. Professional psychological evaluation and active therapeutic interventions are strongly advised.'
      );
    } else {
      return (
        'Severe',
        'Your score indicates severe symptoms. We encourage reaching out to a mental health professional or emergency helpline for comprehensive clinical evaluation.'
      );
    }
  }

  static (String severity, String interpretation) evaluateGad7(int score) {
    if (score <= 4) {
      return (
        'Minimal',
        'Your score indicates minimal anxiety. Your current coping strategies appear effective for daily stress.'
      );
    } else if (score <= 9) {
      return (
        'Mild',
        'Your score indicates mild anxiety symptoms. Mindfulness, relaxation techniques, and structured work-life balance can help regulate tension.'
      );
    } else if (score <= 14) {
      return (
        'Moderate',
        'Your score indicates moderate anxiety. Discussing targeted coping techniques and cognitive reframing with a psychologist can provide meaningful relief.'
      );
    } else {
      return (
        'Severe',
        'Your score indicates severe anxiety symptoms. Seeking professional psychological support and regular therapeutic guidance is strongly recommended.'
      );
    }
  }

  static (String severity, String interpretation) evaluatePcl5(int score) {
    if (score <= 13) {
      return (
        'Low',
        'Low perceived stress. You are managing daily stressors effectively.'
      );
    } else if (score <= 26) {
      return (
        'Moderate',
        'Moderate perceived stress. Practicing boundary setting, breathing exercises, and taking regular breaks will help protect your energy.'
      );
    } else {
      return (
        'High',
        'High stress indicators noted. Prioritizing structured recovery time and consulting a counselor is encouraged.'
      );
    }
  }

  static (String severity, String interpretation) evaluateIsi(int score) {
    if (score <= 7) {
      return (
        'No Insomnia',
        'Your sleep patterns appear healthy and restorative.'
      );
    } else if (score <= 14) {
      return (
        'Subthreshold',
        'Subthreshold insomnia symptoms. Slight sleep difficulties noted; optimizing sleep hygiene and reducing screen time can help.'
      );
    } else if (score <= 21) {
      return (
        'Moderate',
        'Moderate clinical insomnia symptoms. Discussing sleep schedules with a healthcare provider or psychologist is recommended.'
      );
    } else {
      return (
        'Severe',
        'Severe insomnia indicators. Clinical evaluation of sleep disturbances and therapeutic support are advised.'
      );
    }
  }

  static (String severity, String interpretation) evaluatePersonality(int score) {
    return (
      'Balanced',
      'Balanced profile reflecting high empathy, conscientious problem solving, and emerging emotional resilience under pressure.'
    );
  }
}
