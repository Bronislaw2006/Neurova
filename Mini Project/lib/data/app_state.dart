import 'package:flutter/material.dart';
import '../core/utils/ai_safety_engine.dart';
import '../core/utils/scoring_engine.dart';
import 'models/user_model.dart';
import 'models/assessment_model.dart';
import 'models/mood_model.dart';
import 'models/sleep_model.dart';
import 'models/appointment_model.dart';
import 'models/message_model.dart';
import 'models/clinical_model.dart';
import 'models/notification_model.dart';
import 'seed_data.dart';

class AppState extends ChangeNotifier {
  // Current Authentication & Role
  UserModel? _currentUser = SeedData.demoUser;
  UserRole _selectedRole = UserRole.patient;
  bool _hasConsent = true;

  // Data Collections
  final List<UserModel> _professionals = List.from(SeedData.demoOtherProfessionals);
  final List<UserModel> _patients = List.from(SeedData.demoPatients);
  final List<AssessmentResult> _assessmentResults = List.from(SeedData.demoAssessmentResults);
  final List<MoodEntry> _moods = List.from(SeedData.demoMoods);
  final List<SleepEntry> _sleep = List.from(SeedData.demoSleep);
  final List<AppointmentModel> _appointments = List.from(SeedData.demoAppointments);
  final List<ChatMessage> _userChatMessages = List.from(SeedData.demoMessages);
  final List<ChatMessage> _aiChatMessages = [];
  final List<SessionNote> _sessionNotes = List.from(SeedData.demoSessionNotes);
  final List<SupportPlan> _supportPlans = List.from(SeedData.demoSupportPlans);
  final List<NotificationModel> _notifications = List.from(SeedData.demoNotifications);

  // Active Assessment State
  AssessmentType _activeAssessmentType = AssessmentType.phq9;
  int _activeQuestionIndex = 0;
  final Map<int, int> _activeAnswers = {}; // questionId -> score

  AppState() {
    _initAiChat();
  }

  void _initAiChat() {
    _aiChatMessages.clear();
    _aiChatMessages.addAll([
      ChatMessage(
        id: 'ai_init_1',
        conversationId: 'ai_guide',
        senderId: 'ai_bot',
        senderName: 'NEUROVA AI Guide',
        text: 'Hello Sarah! I notice you logged feeling anxious with sleep disruption this week. Would you like to review the 4-7-8 breathing exercise or explore coping prompts?',
        timestamp: DateTime.now().subtract(const Duration(minutes: 10)),
        timeFormatted: '10:00 AM',
        isFromMe: false,
      ),
    ]);
  }

  // Getters
  UserModel? get currentUser => _currentUser;
  UserRole get currentRole => _currentUser?.role ?? _selectedRole;
  UserRole get selectedRole => _selectedRole;
  bool get hasConsent => _hasConsent;

  List<UserModel> get professionals => _professionals;
  List<UserModel> get patients => _patients;
  List<AssessmentResult> get assessmentResults => _assessmentResults;
  List<MoodEntry> get moods => _moods;
  MoodEntry? get todayMood => _moods.isNotEmpty ? _moods.first : null;
  List<SleepEntry> get sleep => _sleep;
  List<AppointmentModel> get appointments => _appointments;
  AppointmentModel? get upcomingAppointment => _appointments.firstWhere(
        (a) => a.status == AppointmentStatus.upcoming,
        orElse: () => _appointments.first,
      );

  List<ChatMessage> get userChatMessages => _userChatMessages;
  List<ChatMessage> get aiChatMessages => _aiChatMessages;
  List<SessionNote> get sessionNotes => _sessionNotes;
  List<SupportPlan> get supportPlans => _supportPlans;
  List<NotificationModel> get notifications => _notifications;
  int get unreadNotificationsCount => _notifications.where((n) => !n.isRead).length;

  AssessmentType get activeAssessmentType => _activeAssessmentType;
  int get activeQuestionIndex => _activeQuestionIndex;
  Map<int, int> get activeAnswers => _activeAnswers;

  // Role Selection & Auth
  void selectRole(UserRole role) {
    _selectedRole = role;
    notifyListeners();
  }

  void setConsent(bool consent) {
    _hasConsent = consent;
    notifyListeners();
  }

  void login(String email, String password) {
    switch (_selectedRole) {
      case UserRole.patient:
        _currentUser = SeedData.demoUser;
        break;
      case UserRole.psychologist:
        _currentUser = SeedData.demoPsychologist;
        break;
      case UserRole.counsellor:
        _currentUser = SeedData.demoCounsellor;
        break;
      case UserRole.admin:
        _currentUser = SeedData.demoAdmin;
        break;
    }
    notifyListeners();
  }

  void quickSwitchRole(UserRole role) {
    _selectedRole = role;
    switch (role) {
      case UserRole.patient:
        _currentUser = SeedData.demoUser;
        break;
      case UserRole.psychologist:
        _currentUser = SeedData.demoPsychologist;
        break;
      case UserRole.counsellor:
        _currentUser = SeedData.demoCounsellor;
        break;
      case UserRole.admin:
        _currentUser = SeedData.demoAdmin;
        break;
    }
    notifyListeners();
  }

  void logout() {
    _currentUser = null;
    notifyListeners();
  }

  // Mood Logging
  void logMood({
    required MoodType mood,
    List<String> tags = const [],
    String note = '',
    int energyLevel = 3,
  }) {
    final newEntry = MoodEntry(
      id: 'mood_${DateTime.now().millisecondsSinceEpoch}',
      userId: _currentUser?.id ?? 'user_sarah',
      date: DateTime.now(),
      dateString: 'Today',
      mood: mood,
      tags: tags,
      note: note,
      energyLevel: energyLevel,
    );

    _moods.insert(0, newEntry);
    notifyListeners();
  }

  // Assessment Handling
  void startAssessment(AssessmentType type) {
    _activeAssessmentType = type;
    _activeQuestionIndex = 0;
    _activeAnswers.clear();
    notifyListeners();
  }

  void answerCurrentQuestion(int score) {
    final questions = SeedData.getQuestionsFor(_activeAssessmentType);
    if (_activeQuestionIndex < questions.length) {
      final q = questions[_activeQuestionIndex];
      _activeAnswers[q.id] = score;
      notifyListeners();
    }
  }

  bool nextQuestion() {
    final questions = SeedData.getQuestionsFor(_activeAssessmentType);
    if (_activeQuestionIndex < questions.length - 1) {
      _activeQuestionIndex++;
      notifyListeners();
      return true; // Still has more questions
    } else {
      // Completed, calculate and record result
      _finalizeAssessment();
      return false; // Done
    }
  }

  void previousQuestion() {
    if (_activeQuestionIndex > 0) {
      _activeQuestionIndex--;
      notifyListeners();
    }
  }

  void _finalizeAssessment() {
    int totalScore = 0;
    _activeAnswers.forEach((_, score) => totalScore += score);

    String severity = 'Mild';
    String interpretation = 'Assessment completed.';

    switch (_activeAssessmentType) {
      case AssessmentType.phq9:
        final eval = ScoringEngine.evaluatePhq9(totalScore);
        severity = eval.$1;
        interpretation = eval.$2;
        break;
      case AssessmentType.gad7:
        final eval = ScoringEngine.evaluateGad7(totalScore);
        severity = eval.$1;
        interpretation = eval.$2;
        break;
      case AssessmentType.pcl5:
        final eval = ScoringEngine.evaluatePcl5(totalScore);
        severity = eval.$1;
        interpretation = eval.$2;
        break;
      case AssessmentType.isi:
        final eval = ScoringEngine.evaluateIsi(totalScore);
        severity = eval.$1;
        interpretation = eval.$2;
        break;
      case AssessmentType.personality:
        final eval = ScoringEngine.evaluatePersonality(totalScore);
        severity = eval.$1;
        interpretation = eval.$2;
        break;
    }

    final newResult = AssessmentResult(
      id: 'res_${DateTime.now().millisecondsSinceEpoch}',
      userId: _currentUser?.id ?? 'user_sarah',
      assessmentType: _activeAssessmentType,
      score: totalScore,
      maxScore: _activeAssessmentType.maxScore,
      severityLevel: severity,
      interpretation: interpretation,
      previousScoreDifference: -2,
      completedAt: DateTime.now(),
      dateDisplay: 'Today',
    );

    // Replace previous or add to top
    _assessmentResults.removeWhere((r) => r.assessmentType == _activeAssessmentType);
    _assessmentResults.insert(0, newResult);

    // Add notification
    _notifications.insert(
      0,
      NotificationModel(
        id: 'notif_${DateTime.now().millisecondsSinceEpoch}',
        userId: _currentUser?.id ?? 'user_sarah',
        title: '${_activeAssessmentType.code} Results Ready',
        message: 'Your score ($totalScore - $severity) has been processed and compiled.',
        timeFormatted: 'Just now',
      ),
    );

    notifyListeners();
  }

  // Appointment Booking
  void bookAppointment({
    required UserModel professional,
    required String dateString,
    required String timeSlot,
    required AppointmentType type,
    bool shareAssessments = true,
  }) {
    final newApt = AppointmentModel(
      id: 'apt_${DateTime.now().millisecondsSinceEpoch}',
      userId: _currentUser?.id ?? 'user_sarah',
      userName: _currentUser?.fullName ?? 'Sarah Mehta',
      professionalId: professional.id,
      professionalName: professional.fullName,
      professionalTitle: professional.occupation.isNotEmpty ? professional.occupation : 'Clinical Psychologist',
      dateString: dateString,
      timeSlot: timeSlot,
      type: type,
      status: AppointmentStatus.upcoming,
      notes: 'Initial session for anxiety & sleep pattern management.',
      shareAssessments: shareAssessments,
    );

    _appointments.insert(0, newApt);
    _notifications.insert(
      0,
      NotificationModel(
        id: 'notif_apt_${DateTime.now().millisecondsSinceEpoch}',
        userId: _currentUser?.id ?? 'user_sarah',
        title: 'Appointment Booked',
        message: 'Session with ${professional.fullName} confirmed for $dateString at $timeSlot.',
        timeFormatted: 'Just now',
      ),
    );

    notifyListeners();
  }

  // AI Guide Chat
  void sendAiMessage(String text) {
    if (text.trim().isEmpty) return;

    final userMsg = ChatMessage(
      id: 'ai_user_${DateTime.now().millisecondsSinceEpoch}',
      conversationId: 'ai_guide',
      senderId: _currentUser?.id ?? 'user_sarah',
      senderName: _currentUser?.fullName ?? 'Sarah',
      text: text,
      timestamp: DateTime.now(),
      timeFormatted: 'Now',
      isFromMe: true,
    );
    _aiChatMessages.add(userMsg);
    notifyListeners();

    // AI Safety response
    Future.delayed(const Duration(milliseconds: 600), () {
      final replyText = AiSafetyEngine.generateSafeAiResponse(text);
      final aiMsg = ChatMessage(
        id: 'ai_bot_${DateTime.now().millisecondsSinceEpoch}',
        conversationId: 'ai_guide',
        senderId: 'ai_bot',
        senderName: 'NEUROVA AI Guide',
        text: replyText,
        timestamp: DateTime.now(),
        timeFormatted: 'Now',
        isFromMe: false,
      );
      _aiChatMessages.add(aiMsg);
      notifyListeners();
    });
  }

  // Live Chat with Doctor
  void sendDoctorChatMessage(String text) {
    if (text.trim().isEmpty) return;

    final isPatient = currentRole == UserRole.patient;
    final msg = ChatMessage(
      id: 'chat_${DateTime.now().millisecondsSinceEpoch}',
      conversationId: 'conv_sarah_ananya',
      senderId: _currentUser?.id ?? 'user_sarah',
      senderName: _currentUser?.fullName ?? 'Sarah Mehta',
      text: text,
      timestamp: DateTime.now(),
      timeFormatted: 'Now',
      isFromMe: true,
    );
    _userChatMessages.add(msg);
    notifyListeners();

    // Automatic doctor reply simulation if user is patient
    if (isPatient) {
      Future.delayed(const Duration(seconds: 1), () {
        final reply = ChatMessage(
          id: 'chat_rep_${DateTime.now().millisecondsSinceEpoch}',
          conversationId: 'conv_sarah_ananya',
          senderId: 'prof_ananya_rao',
          senderName: 'Dr. Ananya Rao',
          text: 'Thank you for sharing, Sarah. I have noted this down and will discuss it during our scheduled call.',
          timestamp: DateTime.now(),
          timeFormatted: 'Now',
          isFromMe: false,
        );
        _userChatMessages.add(reply);
        notifyListeners();
      });
    }
  }

  // Clinical SOAP Notes
  void saveSessionNote(SessionNote note) {
    final index = _sessionNotes.indexWhere((n) => n.id == note.id);
    if (index >= 0) {
      _sessionNotes[index] = note;
    } else {
      _sessionNotes.insert(0, note);
    }
    notifyListeners();
  }

  // Therapy Plan Goal Toggle
  void togglePlanGoal(String planId, String goalId) {
    final pIndex = _supportPlans.indexWhere((p) => p.id == planId);
    if (pIndex >= 0) {
      final plan = _supportPlans[pIndex];
      final newGoals = plan.goals.map((g) {
        if (g.id == goalId) return g.copyWith(isCompleted: !g.isCompleted);
        return g;
      }).toList();
      _supportPlans[pIndex] = plan.copyWith(goals: newGoals);
      notifyListeners();
    }
  }

  // Admin: Doctor Verification Approval/Rejection
  void updateDoctorVerification(String doctorId, String newStatus) {
    final index = _professionals.indexWhere((p) => p.id == doctorId);
    if (index >= 0) {
      _professionals[index] = _professionals[index].copyWith(verificationStatus: newStatus);
      notifyListeners();
    }
  }

  // Mark all notifications read
  void markNotificationsRead() {
    for (int i = 0; i < _notifications.length; i++) {
      _notifications[i] = _notifications[i].copyWith(isRead: true);
    }
    notifyListeners();
  }
}
