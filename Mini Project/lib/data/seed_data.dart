import 'models/user_model.dart';
import 'models/assessment_model.dart';
import 'models/mood_model.dart';
import 'models/sleep_model.dart';
import 'models/appointment_model.dart';
import 'models/message_model.dart';
import 'models/clinical_model.dart';
import 'models/notification_model.dart';

class SeedData {
  // Demo User (Patient)
  static const UserModel demoUser = UserModel(
    id: 'user_sarah',
    fullName: 'Sarah Mehta',
    email: 'user@neurova.demo',
    phone: '+91 98201 43210',
    role: UserRole.patient,
    age: 24,
    gender: 'Female',
    occupation: 'Graduate Student',
    location: 'Mumbai, India',
    bio: 'Navigating academic deadlines and emotional wellbeing.',
    isActive: true,
  );

  // Demo Psychologist
  static const UserModel demoPsychologist = UserModel(
    id: 'prof_ananya_rao',
    fullName: 'Dr. Ananya Rao',
    email: 'professional@neurova.demo',
    phone: '+91 98200 11223',
    role: UserRole.psychologist,
    age: 36,
    gender: 'Female',
    occupation: 'Clinical Psychologist',
    location: 'Mumbai, Maharashtra • Online & In-person',
    qualification: 'MSc Clinical Psychology, PhD',
    specialization: 'Cognitive Behavioral Therapy (CBT), Anxiety, Depression, Burnout',
    experienceYears: 8,
    registrationNumber: 'RCI-CR-2017-0982',
    bio: 'Compassionate, evidence-based therapy helping clients develop resilience and overcome emotional hurdles.',
    rating: 4.9,
    reviewCount: 128,
    consultationFee: '₹1,800 / session',
    verificationStatus: 'VERIFIED',
    isOnline: true,
  );

  // Demo Counsellor
  static const UserModel demoCounsellor = UserModel(
    id: 'prof_priya_sharma',
    fullName: 'Priya Sharma',
    email: 'counsellor@neurova.demo',
    phone: '+91 98200 44556',
    role: UserRole.counsellor,
    age: 31,
    gender: 'Female',
    occupation: 'Counselling Psychologist',
    location: 'Pune, Maharashtra • Online',
    qualification: 'M.A. Counselling Psychology',
    specialization: 'Academic Stress, Career Clarity, Self-Esteem',
    experienceYears: 4,
    registrationNumber: 'BPA-2020-4102',
    bio: 'Dedicated counsellor fostering safe spaces for students and young adults.',
    rating: 4.9,
    reviewCount: 98,
    consultationFee: '₹1,200 / session',
    verificationStatus: 'VERIFIED',
    isOnline: true,
  );

  // Other Psychologists & Counsellors for Discovery
  static const List<UserModel> demoOtherProfessionals = [
    demoPsychologist,
    demoCounsellor,
    UserModel(
      id: 'prof_neha_sharma',
      fullName: 'Dr. Neha Sharma',
      email: 'neha.sharma@neurova.demo',
      phone: '+91 98200 77889',
      role: UserRole.psychologist,
      qualification: 'M.Phil Clinical Psychology',
      specialization: 'Mindfulness, Depression, Stress Reduction',
      experienceYears: 5,
      registrationNumber: 'RCI-2019-3312',
      bio: 'Specialist in mindfulness-based cognitive therapies.',
      rating: 4.8,
      reviewCount: 42,
      consultationFee: '₹1,600 / session',
      verificationStatus: 'VERIFIED',
      isOnline: true,
    ),
    UserModel(
      id: 'prof_rohan_mehta',
      fullName: 'Dr. Rohan Mehta',
      email: 'rohan.mehta@neurova.demo',
      phone: '+91 98200 99001',
      role: UserRole.psychologist,
      gender: 'Male',
      qualification: 'PhD Clinical Psychology',
      specialization: 'Anxiety, Trauma, Performance Stress',
      experienceYears: 7,
      registrationNumber: 'RCI-2018-7714',
      bio: 'Evidence-driven behavioural techniques for emotional resilience.',
      rating: 4.7,
      reviewCount: 65,
      consultationFee: '₹2,000 / session',
      verificationStatus: 'VERIFIED',
      isOnline: false,
    ),
    UserModel(
      id: 'prof_aastha_rao',
      fullName: 'Dr. Aastha Rao',
      email: 'aastha.rao@neurova.demo',
      phone: '+91 98200 55667',
      role: UserRole.psychologist,
      qualification: 'MSc, PhD Clinical Psychology',
      specialization: 'Young Adult Wellbeing, Relationship Stress',
      experienceYears: 6,
      registrationNumber: 'RCI-2018-9122',
      bio: 'Helping individuals navigate major life transitions with confidence.',
      rating: 4.9,
      reviewCount: 110,
      consultationFee: '₹1,900 / session',
      verificationStatus: 'VERIFIED',
      isOnline: true,
    ),
    UserModel(
      id: 'prof_pending_vikram',
      fullName: 'Vikram Sengupta',
      email: 'vikram.s@neurova.demo',
      phone: '+91 98200 12345',
      role: UserRole.counsellor,
      gender: 'Male',
      qualification: 'M.Sc Counselling Psychology',
      specialization: 'Workplace Stress & Burnout',
      experienceYears: 3,
      registrationNumber: 'AP-2023-8891',
      bio: 'Applying cognitive reframing tools for career longevity.',
      rating: 4.6,
      reviewCount: 14,
      consultationFee: '₹1,100 / session',
      verificationStatus: 'PENDING',
      isOnline: false,
    ),
  ];

  // Demo Admin
  static const UserModel demoAdmin = UserModel(
    id: 'admin_root',
    fullName: 'Platform Director',
    email: 'admin@neurova.demo',
    phone: '+91 99999 00000',
    role: UserRole.admin,
    occupation: 'Lead System Operations',
    location: 'System Operations Center',
    isActive: true,
  );

  // Demo Patients Roster (for Doctor/Counsellor views)
  static const List<UserModel> demoPatients = [
    UserModel(
      id: 'user_sarah',
      fullName: 'Sarah Mehta',
      email: 'sarah.m@example.com',
      phone: '+91 98201 43210',
      role: UserRole.patient,
      age: 28,
      gender: 'Female',
      occupation: 'Product Manager',
      location: 'Mumbai',
      bio: 'Seeking guidance for workplace anxiety and sleep quality.',
    ),
    UserModel(
      id: 'user_sneha',
      fullName: 'Sneha Kapoor',
      email: 'sneha@neurova.demo',
      phone: '+91 98111 00001',
      role: UserRole.patient,
      age: 19,
      gender: 'Female',
      occupation: 'Student',
      location: 'Mumbai',
    ),
    UserModel(
      id: 'user_aarav',
      fullName: 'Aarav Mehta',
      email: 'aarav@neurova.demo',
      phone: '+91 98111 00002',
      role: UserRole.patient,
      age: 21,
      gender: 'Male',
      occupation: 'Engineering Student',
      location: 'Pune',
    ),
    UserModel(
      id: 'user_rohan_d',
      fullName: 'Rohan Desai',
      email: 'rohan.d@neurova.demo',
      phone: '+91 98111 00003',
      role: UserRole.patient,
      age: 25,
      gender: 'Male',
      occupation: 'Software Engineer',
      location: 'Bengaluru',
    ),
    UserModel(
      id: 'user_ananya_s',
      fullName: 'Ananya Shah',
      email: 'ananya.s@neurova.demo',
      phone: '+91 98111 00004',
      role: UserRole.patient,
      age: 21,
      gender: 'Female',
      occupation: 'Design Student',
      location: 'Mumbai',
    ),
  ];

  // Initial Assessment Results for Sarah
  static List<AssessmentResult> demoAssessmentResults = [
    AssessmentResult(
      id: 'res_1',
      userId: 'user_sarah',
      assessmentType: AssessmentType.phq9,
      score: 9,
      maxScore: 27,
      severityLevel: 'Mild',
      interpretation:
          'Your score suggests mild depressive symptoms. Mild disruptions in routine and energy are present. Sustaining healthy habits and talking with a professional is encouraged.',
      previousScoreDifference: -3,
      completedAt: DateTime.now().subtract(const Duration(days: 2)),
      dateDisplay: 'Oct 10, 2026',
    ),
    AssessmentResult(
      id: 'res_2',
      userId: 'user_sarah',
      assessmentType: AssessmentType.gad7,
      score: 12,
      maxScore: 21,
      severityLevel: 'Moderate',
      interpretation:
          'Your score indicates moderate anxiety symptoms. Elevated tension, worry, and difficulty relaxing noted specifically post-work hours.',
      previousScoreDifference: 3,
      completedAt: DateTime.now().subtract(const Duration(days: 2)),
      dateDisplay: 'Oct 10, 2026',
    ),
    AssessmentResult(
      id: 'res_3',
      userId: 'user_sarah',
      assessmentType: AssessmentType.pcl5,
      score: 16,
      maxScore: 40,
      severityLevel: 'Moderate',
      interpretation:
          'Moderate perceived stress. Practicing deep breathing and boundary-setting can help regulate tension.',
      previousScoreDifference: 0,
      completedAt: DateTime.now().subtract(const Duration(days: 4)),
      dateDisplay: 'Oct 08, 2026',
    ),
    AssessmentResult(
      id: 'res_4',
      userId: 'user_sarah',
      assessmentType: AssessmentType.isi,
      score: 12,
      maxScore: 28,
      severityLevel: 'Moderate',
      interpretation:
          'Subthreshold insomnia. Slight sleep difficulties noted; optimizing sleep hygiene and reducing screen time is encouraged.',
      previousScoreDifference: -1,
      completedAt: DateTime.now().subtract(const Duration(days: 5)),
      dateDisplay: 'Oct 07, 2026',
    ),
  ];

  // Demo Mood Entries (7 Days)
  static List<MoodEntry> demoMoods = [
    MoodEntry(
      id: 'm1',
      userId: 'user_sarah',
      date: DateTime.now(),
      dateString: 'Today',
      mood: MoodType.good,
      tags: ['Calm', 'Focused'],
      note: 'Feeling slightly better after morning meditation, but dreading the work week.',
      energyLevel: 4,
    ),
    MoodEntry(
      id: 'm2',
      userId: 'user_sarah',
      date: DateTime.now().subtract(const Duration(days: 1)),
      dateString: 'Yesterday',
      mood: MoodType.okay,
      tags: ['Exhausted'],
      note: 'Long team meetings, high mental fatigue.',
      energyLevel: 3,
    ),
    MoodEntry(
      id: 'm3',
      userId: 'user_sarah',
      date: DateTime.now().subtract(const Duration(days: 2)),
      dateString: '2 days ago',
      mood: MoodType.low,
      tags: ['Anxious', 'Overwhelmed'],
      note: 'Deadline pressure kept me up late.',
      energyLevel: 2,
    ),
    MoodEntry(
      id: 'm4',
      userId: 'user_sarah',
      date: DateTime.now().subtract(const Duration(days: 3)),
      dateString: '3 days ago',
      mood: MoodType.good,
      tags: ['Calm'],
      note: 'Evening stroll in the park helped clear my thoughts.',
      energyLevel: 4,
    ),
    MoodEntry(
      id: 'm5',
      userId: 'user_sarah',
      date: DateTime.now().subtract(const Duration(days: 4)),
      dateString: '4 days ago',
      mood: MoodType.great,
      tags: ['Joyful', 'Calm'],
      note: 'Had a rejuvenating lunch with old friends.',
      energyLevel: 5,
    ),
    MoodEntry(
      id: 'm6',
      userId: 'user_sarah',
      date: DateTime.now().subtract(const Duration(days: 5)),
      dateString: '5 days ago',
      mood: MoodType.okay,
      tags: ['Focused'],
      note: 'Focused study session at the library.',
      energyLevel: 3,
    ),
    MoodEntry(
      id: 'm7',
      userId: 'user_sarah',
      date: DateTime.now().subtract(const Duration(days: 6)),
      dateString: '6 days ago',
      mood: MoodType.good,
      tags: ['Calm'],
      note: 'Started morning breathing exercises.',
      energyLevel: 4,
    ),
  ];

  // Demo Sleep Entries (7 Days)
  static List<SleepEntry> demoSleep = [
    SleepEntry(
      id: 's1',
      userId: 'user_sarah',
      dateString: 'Today',
      dayOfWeek: 'Today',
      hours: 6.75,
      bedTime: '11:15 PM',
      wakeTime: '06:00 AM',
      quality: 'Good',
      efficiencyPercentage: 86,
    ),
    SleepEntry(
      id: 's2',
      userId: 'user_sarah',
      dateString: 'Yesterday',
      dayOfWeek: 'Fri',
      hours: 6.2,
      bedTime: '11:45 PM',
      wakeTime: '06:00 AM',
      quality: 'Light',
      efficiencyPercentage: 78,
    ),
    SleepEntry(
      id: 's3',
      userId: 'user_sarah',
      dateString: '2 days ago',
      dayOfWeek: 'Thu',
      hours: 5.5,
      bedTime: '12:30 AM',
      wakeTime: '06:00 AM',
      quality: 'Restless',
      efficiencyPercentage: 72,
    ),
    SleepEntry(
      id: 's4',
      userId: 'user_sarah',
      dateString: '3 days ago',
      dayOfWeek: 'Wed',
      hours: 7.2,
      bedTime: '11:00 PM',
      wakeTime: '06:15 AM',
      quality: 'Restful',
      efficiencyPercentage: 88,
    ),
    SleepEntry(
      id: 's5',
      userId: 'user_sarah',
      dateString: '4 days ago',
      dayOfWeek: 'Tue',
      hours: 5.8,
      bedTime: '12:15 AM',
      wakeTime: '06:00 AM',
      quality: 'Light',
      efficiencyPercentage: 75,
    ),
    SleepEntry(
      id: 's6',
      userId: 'user_sarah',
      dateString: '5 days ago',
      dayOfWeek: 'Mon',
      hours: 8.0,
      bedTime: '10:30 PM',
      wakeTime: '06:30 AM',
      quality: 'Deep',
      efficiencyPercentage: 92,
    ),
    SleepEntry(
      id: 's7',
      userId: 'user_sarah',
      dateString: '6 days ago',
      dayOfWeek: 'Sun',
      hours: 7.5,
      bedTime: '11:00 PM',
      wakeTime: '06:30 AM',
      quality: 'Good',
      efficiencyPercentage: 87,
    ),
  ];

  // Demo Appointments
  static List<AppointmentModel> demoAppointments = [
    const AppointmentModel(
      id: 'apt_1',
      userId: 'user_sarah',
      userName: 'Sarah Mehta',
      professionalId: 'prof_ananya_rao',
      professionalName: 'Dr. Ananya Rao',
      professionalTitle: 'Clinical Psychologist',
      dateString: 'Oct 12, 2026',
      timeSlot: '10:00 AM - 10:50 AM',
      type: AppointmentType.online,
      status: AppointmentStatus.upcoming,
      notes: 'Initial Consultation • Assessment review & grounding strategies.',
      meetLink: 'https://meet.neurova.app/session-842',
      shareAssessments: true,
    ),
    const AppointmentModel(
      id: 'apt_doc_1',
      userId: 'user_sneha',
      userName: 'Sneha Kapoor',
      professionalId: 'prof_ananya_rao',
      professionalName: 'Dr. Ananya Rao',
      professionalTitle: 'Clinical Psychologist',
      dateString: 'Today',
      timeSlot: '11:30 AM - 12:20 PM',
      type: AppointmentType.online,
      status: AppointmentStatus.upcoming,
      notes: 'Follow-up • Exam anxiety management.',
      meetLink: 'https://meet.neurova.app/session-sneha',
      shareAssessments: true,
    ),
    const AppointmentModel(
      id: 'apt_doc_2',
      userId: 'user_rohan_d',
      userName: 'Rohan Desai',
      professionalId: 'prof_ananya_rao',
      professionalName: 'Dr. Ananya Rao',
      professionalTitle: 'Clinical Psychologist',
      dateString: 'Tomorrow',
      timeSlot: '02:00 PM - 02:50 PM',
      type: AppointmentType.inPerson,
      status: AppointmentStatus.upcoming,
      notes: 'Initial Assessment • Work-life balance review.',
      meetLink: '',
      shareAssessments: true,
    ),
  ];

  // Demo Messages for Live Chat
  static List<ChatMessage> demoMessages = [
    ChatMessage(
      id: 'msg_1',
      conversationId: 'conv_sarah_ananya',
      senderId: 'prof_ananya_rao',
      senderName: 'Dr. Ananya Rao',
      text: 'Good morning Sarah! How have you been feeling since reviewing your check-in results? Is there anything specific you\'d like to explore in our upcoming session?',
      timestamp: DateTime.now().subtract(const Duration(minutes: 30)),
      timeFormatted: '10:02 AM',
      isFromMe: false,
    ),
    ChatMessage(
      id: 'msg_2',
      conversationId: 'conv_sarah_ananya',
      senderId: 'user_sarah',
      senderName: 'Sarah Mehta',
      text: 'Hi Dr. Rao! I\'ve felt quite anxious this week with work deliverables. I tried the 4-7-8 breathing exercise from the AI guide and it helped me fall asleep faster.',
      timestamp: DateTime.now().subtract(const Duration(minutes: 25)),
      timeFormatted: '10:05 AM',
      isFromMe: true,
    ),
    ChatMessage(
      id: 'msg_3',
      conversationId: 'conv_sarah_ananya',
      senderId: 'prof_ananya_rao',
      senderName: 'Dr. Ananya Rao',
      text: 'That is wonderful progress! I see your GAD-7 score and sleep logs have been securely shared with me. We will delve into targeted cognitive reframing on Tuesday at 10:00 AM. 😊',
      timestamp: DateTime.now().subtract(const Duration(minutes: 15)),
      timeFormatted: '10:08 AM',
      isFromMe: false,
    ),
  ];

  // Demo Clinical SOAP Notes
  static List<SessionNote> demoSessionNotes = [
    const SessionNote(
      id: 'note_sarah_1',
      patientId: 'user_sarah',
      patientName: 'Sarah Mehta',
      patientAge: 28,
      professionalId: 'prof_ananya_rao',
      dateDisplay: 'Oct 12, 2026',
      timeDisplay: '10:00 AM - 10:50 AM',
      type: 'Video Consultation',
      subjective:
          'Patient reports persistent anxiety symptoms specifically escalating after work hours. Difficulty falling asleep (averaging 5.5h on midweek nights). Expresses dread regarding impending sprint deliverables.',
      objective:
          'Well-groomed, cooperative, articulate. Mood: Anxious. Affect: Congruent with reported stressors. Speech: Normal rate, insightful. Latest PHQ-9: 9 (Mild), Latest GAD-7: 12 (Moderate).',
      assessment:
          'Generalized Anxiety Indicators with Work-related Stressors (F41.1). Subthreshold insomnia linked to cognitive pre-sleep arousal.',
      plan:
          '1. Introduce 10-minute daily cognitive thought records.\n2. Continue 4-7-8 breathing technique before sleep.\n3. Establish structured 30-minute transition ritual post-work.\n4. Follow-up video consultation in 14 days.',
      keyThemes: ['Workplace Stress', 'Sleep Hygiene', 'Cognitive Reframing', 'Overthinking'],
      isDraft: false,
    ),
  ];

  // Demo Support Plans
  static List<SupportPlan> demoSupportPlans = [
    const SupportPlan(
      id: 'plan_sarah',
      patientId: 'user_sarah',
      patientName: 'Sarah Mehta',
      goals: [
        PlanItem(id: 'g1', title: 'Manage post-work acute anxiety', isCompleted: true),
        PlanItem(id: 'g2', title: 'Achieve 7+ hours restorative sleep', isCompleted: false),
        PlanItem(id: 'g3', title: 'Practice daily 4-7-8 breathing exercise', isCompleted: true),
        PlanItem(id: 'g4', title: 'Establish clear boundaries around work email', isCompleted: false),
      ],
      interventions: [
        PlanItem(id: 'i1', title: 'Cognitive reframing thought records', isCompleted: true),
        PlanItem(id: 'i2', title: 'Grounding & sensory relaxation drills', isCompleted: true),
        PlanItem(id: 'i3', title: 'Sleep hygiene stimulus control protocol', isCompleted: false),
      ],
      nextReviewDate: 'Oct 26, 2026',
      additionalNotes: 'Patient demonstrates high self-awareness and active commitment to breathing exercises.',
    ),
  ];

  // Demo Clinical Reports
  static List<ClinicalReport> demoReports = [
    const ClinicalReport(
      id: 'rep_1',
      patientId: 'user_sarah',
      patientName: 'Sarah Mehta',
      title: 'Clinical Summary Report',
      dateDisplay: 'Oct 12, 2026',
      summary:
          'Patient presents with moderate anxiety symptoms (GAD-7: 12) primarily related to workplace stressors. Sleep patterns show positive responsiveness to AI guide breathing protocols.',
      tags: ['Validated', 'Confidential', 'SOAP Note'],
    ),
    const ClinicalReport(
      id: 'rep_2',
      patientId: 'user_sarah',
      patientName: 'Sarah Mehta',
      title: 'Standardized Screening Intake',
      dateDisplay: 'Oct 10, 2026',
      summary:
          'Baseline mental health indicators: PHQ-9: 9 (Mild), GAD-7: 12 (Moderate), PCL-5: 16 (Moderate), ISI: 12 (Moderate).',
      tags: ['Intake', 'Baseline'],
    ),
  ];

  // Demo Notifications
  static List<NotificationModel> demoNotifications = [
    const NotificationModel(
      id: 'n1',
      userId: 'user_sarah',
      title: 'Assessment Results Ready',
      message: 'Your PHQ-9 and GAD-7 screening report has been compiled. Tap to view your profile.',
      timeFormatted: '10m ago',
      isRead: false,
    ),
    const NotificationModel(
      id: 'n2',
      userId: 'user_sarah',
      title: 'Appointment Confirmed',
      message: 'Video Consultation with Dr. Ananya Rao is confirmed for Oct 12 at 10:00 AM.',
      timeFormatted: '2h ago',
      isRead: false,
    ),
    const NotificationModel(
      id: 'n3',
      userId: 'user_sarah',
      title: 'New Message from Dr. Rao',
      message: 'Dr. Ananya Rao sent you a secure clinical message.',
      timeFormatted: '1d ago',
      isRead: true,
    ),
    const NotificationModel(
      id: 'n4',
      userId: 'user_sarah',
      title: 'Daily Wellbeing Check-in',
      message: 'Take 30 seconds to log your mood and sleep today.',
      timeFormatted: 'Yesterday',
      isRead: true,
    ),
  ];

  // Demo Psychoeducation Resources
  static const List<ResourceItem> demoResources = [
    ResourceItem(
      id: 'r1',
      title: '4-7-8 Deep Breathing Technique',
      category: 'Anxiety',
      format: 'Interactive Tool',
      duration: '3 mins',
      description: 'Activate your parasympathetic nervous system to reduce acute physiological tension.',
    ),
    ResourceItem(
      id: 'r2',
      title: 'Managing Workplace Deadlines & Stress',
      category: 'Stress',
      format: 'PDF Guide',
      duration: '5 min read',
      description: 'Evidence-based cognitive coping strategies for workplace burnout and perfectionism.',
    ),
    ResourceItem(
      id: 'r3',
      title: 'Stimulus Control Sleep Hygiene',
      category: 'Sleep',
      format: 'Worksheet',
      duration: '4 min read',
      description: 'Principles for decoupling bedroom anxiety and restoring restorative circadian sleep.',
    ),
    ResourceItem(
      id: 'r4',
      title: 'Cognitive Reframing Thought Record',
      category: 'CBT',
      format: 'Worksheet',
      duration: 'Interactive',
      description: 'Identify automatic negative thoughts (ANTs) and replace them with balanced perspectives.',
    ),
  ];

  // Question Banks
  static const List<QuestionOption> standardFourOptions = [
    QuestionOption(0, 'Not at all'),
    QuestionOption(1, 'Several days'),
    QuestionOption(2, 'More than half the days'),
    QuestionOption(3, 'Nearly every day'),
  ];

  static const List<AssessmentQuestion> phq9Questions = [
    AssessmentQuestion(
      id: 1,
      assessmentType: AssessmentType.phq9,
      questionNumber: 1,
      text: 'Little interest or pleasure in doing things?',
      instruction: 'Over the last 2 weeks, how often have you been bothered by this?',
      options: standardFourOptions,
    ),
    AssessmentQuestion(
      id: 2,
      assessmentType: AssessmentType.phq9,
      questionNumber: 2,
      text: 'Feeling down, depressed, or hopeless?',
      instruction: 'Over the last 2 weeks, how often have you been bothered by this?',
      options: standardFourOptions,
    ),
    AssessmentQuestion(
      id: 3,
      assessmentType: AssessmentType.phq9,
      questionNumber: 3,
      text: 'Trouble falling or staying asleep, or sleeping too much?',
      instruction: 'Over the last 2 weeks, how often have you been bothered by this?',
      options: standardFourOptions,
    ),
    AssessmentQuestion(
      id: 4,
      assessmentType: AssessmentType.phq9,
      questionNumber: 4,
      text: 'Feeling tired or having little energy?',
      instruction: 'Over the last 2 weeks, how often have you been bothered by this?',
      options: standardFourOptions,
    ),
    AssessmentQuestion(
      id: 5,
      assessmentType: AssessmentType.phq9,
      questionNumber: 5,
      text: 'Poor appetite or overeating?',
      instruction: 'Over the last 2 weeks, how often have you been bothered by this?',
      options: standardFourOptions,
    ),
    AssessmentQuestion(
      id: 6,
      assessmentType: AssessmentType.phq9,
      questionNumber: 6,
      text: 'Feeling bad about yourself — or that you are a failure or have let yourself or your family down?',
      instruction: 'Over the last 2 weeks, how often have you been bothered by this?',
      options: standardFourOptions,
    ),
    AssessmentQuestion(
      id: 7,
      assessmentType: AssessmentType.phq9,
      questionNumber: 7,
      text: 'Trouble concentrating on things, such as reading or watching television?',
      instruction: 'Over the last 2 weeks, how often have you been bothered by this?',
      options: standardFourOptions,
    ),
    AssessmentQuestion(
      id: 8,
      assessmentType: AssessmentType.phq9,
      questionNumber: 8,
      text: 'Moving or speaking slowly, or being fidgety and restless?',
      instruction: 'Over the last 2 weeks, how often have you been bothered by this?',
      options: standardFourOptions,
    ),
    AssessmentQuestion(
      id: 9,
      assessmentType: AssessmentType.phq9,
      questionNumber: 9,
      text: 'Thoughts that you would be better off dead, or of hurting yourself?',
      instruction: 'Over the last 2 weeks, how often have you been bothered by this?',
      options: standardFourOptions,
    ),
  ];

  static const List<AssessmentQuestion> gad7Questions = [
    AssessmentQuestion(
      id: 101,
      assessmentType: AssessmentType.gad7,
      questionNumber: 1,
      text: 'Feeling nervous, anxious or on edge?',
      instruction: 'Over the last 2 weeks, how often have you been bothered by this?',
      options: standardFourOptions,
    ),
    AssessmentQuestion(
      id: 102,
      assessmentType: AssessmentType.gad7,
      questionNumber: 2,
      text: 'Not being able to stop or control worrying?',
      instruction: 'Over the last 2 weeks, how often have you been bothered by this?',
      options: standardFourOptions,
    ),
    AssessmentQuestion(
      id: 103,
      assessmentType: AssessmentType.gad7,
      questionNumber: 3,
      text: 'Worrying too much about different things?',
      instruction: 'Over the last 2 weeks, how often have you been bothered by this?',
      options: standardFourOptions,
    ),
    AssessmentQuestion(
      id: 104,
      assessmentType: AssessmentType.gad7,
      questionNumber: 4,
      text: 'Trouble relaxing?',
      instruction: 'Over the last 2 weeks, how often have you been bothered by this?',
      options: standardFourOptions,
    ),
    AssessmentQuestion(
      id: 105,
      assessmentType: AssessmentType.gad7,
      questionNumber: 5,
      text: 'Being so restless that it is hard to sit still?',
      instruction: 'Over the last 2 weeks, how often have you been bothered by this?',
      options: standardFourOptions,
    ),
    AssessmentQuestion(
      id: 106,
      assessmentType: AssessmentType.gad7,
      questionNumber: 6,
      text: 'Becoming easily annoyed or irritable?',
      instruction: 'Over the last 2 weeks, how often have you been bothered by this?',
      options: standardFourOptions,
    ),
    AssessmentQuestion(
      id: 107,
      assessmentType: AssessmentType.gad7,
      questionNumber: 7,
      text: 'Feeling afraid as if something awful might happen?',
      instruction: 'Over the last 2 weeks, how often have you been bothered by this?',
      options: standardFourOptions,
    ),
  ];

  static List<AssessmentQuestion> getQuestionsFor(AssessmentType type) {
    switch (type) {
      case AssessmentType.phq9:
        return phq9Questions;
      case AssessmentType.gad7:
        return gad7Questions;
      case AssessmentType.pcl5:
        return List.generate(
          10,
          (i) => AssessmentQuestion(
            id: 200 + i,
            assessmentType: AssessmentType.pcl5,
            questionNumber: i + 1,
            text: [
              'Feeling upset because of stressful events?',
              'Feeling unable to control important things in your life?',
              'Feeling nervous and stressed during work hours?',
              'Feeling confident in handling personal problems?',
              'Feeling things are going your way?',
              'Finding that you could not cope with all the things to do?',
              'Being able to control irritations in your daily routine?',
              'Feeling that you were on top of things?',
              'Being angered because of things outside your control?',
              'Feeling difficulties were piling up too high to overcome?',
            ][i],
            instruction: 'In the past month, how often have you experienced this?',
            options: const [
              QuestionOption(0, 'Never'),
              QuestionOption(1, 'Almost never'),
              QuestionOption(2, 'Sometimes'),
              QuestionOption(3, 'Fairly often'),
              QuestionOption(4, 'Very often'),
            ],
          ),
        );
      case AssessmentType.isi:
        return List.generate(
          7,
          (i) => AssessmentQuestion(
            id: 300 + i,
            assessmentType: AssessmentType.isi,
            questionNumber: i + 1,
            text: [
              'Difficulty falling asleep?',
              'Difficulty staying asleep through the night?',
              'Problems waking up too early in the morning?',
              'How satisfied are you with your current sleep pattern?',
              'How noticeable to others is your sleep problem?',
              'How worried/distressed are you about your sleep problems?',
              'How much does sleep interfere with your daily functioning?',
            ][i],
            instruction: 'Rate your sleep difficulties during the past 2 weeks.',
            options: const [
              QuestionOption(0, 'None'),
              QuestionOption(1, 'Mild'),
              QuestionOption(2, 'Moderate'),
              QuestionOption(3, 'Severe'),
              QuestionOption(4, 'Very severe'),
            ],
          ),
        );
      case AssessmentType.personality:
        return List.generate(
          10,
          (i) => AssessmentQuestion(
            id: 400 + i,
            assessmentType: AssessmentType.personality,
            questionNumber: i + 1,
            text: [
              'I see myself as someone who is calm and emotionally steady under pressure.',
              'I tend to bounce back quickly after setbacks or difficult days.',
              'I actively make time to recharge my mind when feeling stressed.',
              'I find it easy to open up to trusted professionals or peers.',
              'I am organized and keep up with healthy sleep and daily routines.',
              'I am compassionate and patient with my own emotional vulnerabilities.',
              'I enjoy exploring reflective journaling and mindful exercises.',
              'I feel comfortable seeking professional psychological support when needed.',
              'I handle changes and unexpected schedule disruptions gracefully.',
              'I feel optimistic about building long-term emotional resilience.',
            ][i],
            instruction: 'Select how much you agree with each statement.',
            options: const [
              QuestionOption(1, 'Strongly Disagree'),
              QuestionOption(2, 'Disagree'),
              QuestionOption(3, 'Neutral'),
              QuestionOption(4, 'Agree'),
              QuestionOption(5, 'Strongly Agree'),
            ],
          ),
        );
    }
  }
}
