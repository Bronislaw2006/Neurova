import 'package:flutter/material.dart';
import 'core/theme/app_theme.dart';
import 'data/app_state.dart';
import 'data/models/user_model.dart';
import 'data/models/assessment_model.dart';
import 'data/seed_data.dart';
import 'shared/widgets/neurova_bottom_bar.dart';

// Screens
import 'features/onboarding_auth/splash_screen.dart';
import 'features/onboarding_auth/welcome_screen.dart';
import 'features/onboarding_auth/role_selection_screen.dart';
import 'features/onboarding_auth/privacy_consent_screen.dart';
import 'features/onboarding_auth/how_it_works_screen.dart';
import 'features/onboarding_auth/sign_in_screen.dart';
import 'features/onboarding_auth/create_account_screen.dart';
import 'features/onboarding_auth/otp_verification_screen.dart';

import 'features/user/home/user_home_screen.dart';
import 'features/user/wellbeing/daily_checkin_screen.dart';
import 'features/user/wellbeing/checkin_completed_screen.dart';
import 'features/user/wellbeing/mood_calendar_screen.dart';
import 'features/user/wellbeing/mood_trends_screen.dart';
import 'features/user/wellbeing/sleep_tracking_screen.dart';

import 'features/user/assessments/screening_hub_screen.dart';
import 'features/user/assessments/assessment_intro_screen.dart';
import 'features/user/assessments/assessment_question_screen.dart';
import 'features/user/assessments/assessment_completed_screen.dart';
import 'features/user/assessments/results_overview_screen.dart';
import 'features/user/assessments/assessment_detail_screen.dart';

import 'features/user/ai_guide/ai_guide_landing_screen.dart';
import 'features/user/ai_guide/ai_chat_screen.dart';
import 'features/user/ai_guide/ai_guidance_screen.dart';
import 'features/user/ai_guide/professional_handoff_screen.dart';

import 'features/user/professionals/professional_discovery_screen.dart';
import 'features/user/professionals/professional_profile_screen.dart';
import 'features/user/professionals/select_datetime_screen.dart';
import 'features/user/professionals/appointment_confirmed_screen.dart';

import 'features/user/consultation/video_consultation_screen.dart';
import 'features/user/consultation/user_chat_screen.dart';
import 'features/user/consultation/reports_screen.dart';

import 'features/user/profile/user_profile_screen.dart';

import 'features/professional/prof_home_screen.dart';
import 'features/professional/prof_patients_screen.dart';
import 'features/professional/prof_patient_overview_screen.dart';
import 'features/professional/prof_resources_screen.dart';
import 'features/professional/prof_profile_screen.dart';

import 'features/admin/admin_home_screen.dart';
import 'features/admin/admin_users_screen.dart';
import 'features/admin/admin_professionals_screen.dart';
import 'features/admin/admin_assessments_screen.dart';
import 'features/admin/admin_settings_screen.dart';

import 'features/notifications/notifications_screen.dart';

void main() {
  WidgetsFlutterBinding.ensureInitialized();
  runApp(const NeurovaApp());
}

class NeurovaApp extends StatefulWidget {
  const NeurovaApp({super.key});

  @override
  State<NeurovaApp> createState() => _NeurovaAppState();
}

class _NeurovaAppState extends State<NeurovaApp> {
  final AppState _appState = AppState();
  final GlobalKey<NavigatorState> _navigatorKey = GlobalKey<NavigatorState>();

  @override
  Widget build(BuildContext context) {
    return ListenableBuilder(
      listenable: _appState,
      builder: (context, _) {
        return MaterialApp(
          title: 'NEUROVA',
          debugShowCheckedModeBanner: false,
          theme: AppTheme.lightTheme,
          navigatorKey: _navigatorKey,
          home: _buildRootFlow(),
        );
      },
    );
  }

  Widget _buildRootFlow() {
    // If user is not logged in, show Auth / Onboarding flow
    if (_appState.currentUser == null) {
      return SplashScreen(
        onGetStarted: () {
          _navigatorKey.currentState?.push(
            MaterialPageRoute(
              builder: (ctx) => WelcomeScreen(
                onContinue: () {
                  _navigatorKey.currentState?.push(
                    MaterialPageRoute(
                      builder: (c) => RoleSelectionScreen(
                        selectedRole: _appState.selectedRole,
                        onRoleSelected: (r) => _appState.selectRole(r),
                        onContinue: () {
                          _navigatorKey.currentState?.push(
                            MaterialPageRoute(
                              builder: (cp) => PrivacyConsentScreen(
                                onConsentApproved: () {
                                  _appState.setConsent(true);
                                  _navigatorKey.currentState?.push(
                                    MaterialPageRoute(
                                      builder: (ch) => HowItWorksScreen(
                                        onContinue: () {
                                          _navigatorKey.currentState?.push(
                                            MaterialPageRoute(
                                              builder: (cs) => SignInScreen(
                                                onSignInSuccess: () {
                                                  _appState.login('user@neurova.demo', 'password123');
                                                  _navigatorKey.currentState?.popUntil((r) => r.isFirst);
                                                },
                                                onCreateAccountClick: () {
                                                  _navigatorKey.currentState?.push(
                                                    MaterialPageRoute(
                                                      builder: (ca) => CreateAccountScreen(
                                                        role: _appState.selectedRole,
                                                        onCreateSuccess: () {
                                                          _navigatorKey.currentState?.push(
                                                            MaterialPageRoute(
                                                              builder: (co) => OtpVerificationScreen(
                                                                onVerifySuccess: () {
                                                                  _appState.login('user@neurova.demo', 'password123');
                                                                  _navigatorKey.currentState?.popUntil((r) => r.isFirst);
                                                                },
                                                                onBack: () => _navigatorKey.currentState?.pop(),
                                                              ),
                                                            ),
                                                          );
                                                        },
                                                        onBack: () => _navigatorKey.currentState?.pop(),
                                                      ),
                                                    ),
                                                  );
                                                },
                                                onQuickDemoLogin: (role) {
                                                  _appState.quickSwitchRole(role);
                                                  _navigatorKey.currentState?.popUntil((r) => r.isFirst);
                                                },
                                                onBack: () => _navigatorKey.currentState?.pop(),
                                              ),
                                            ),
                                          );
                                        },
                                        onBack: () => _navigatorKey.currentState?.pop(),
                                      ),
                                    ),
                                  );
                                },
                                onBack: () => _navigatorKey.currentState?.pop(),
                              ),
                            ),
                          );
                        },
                        onBack: () => _navigatorKey.currentState?.pop(),
                      ),
                    ),
                  );
                },
                onBack: () => _navigatorKey.currentState?.pop(),
              ),
            ),
          );
        },
      );
    }

    // When logged in, present Role-based Main Scaffold
    return MainScaffold(appState: _appState);
  }
}

class MainScaffold extends StatefulWidget {
  final AppState appState;

  const MainScaffold({super.key, required this.appState});

  @override
  State<MainScaffold> createState() => _MainScaffoldState();
}

class _MainScaffoldState extends State<MainScaffold> {
  int _currentTabIndex = 0;

  @override
  void didUpdateWidget(covariant MainScaffold oldWidget) {
    super.didUpdateWidget(oldWidget);
    if (oldWidget.appState.currentRole != widget.appState.currentRole) {
      _currentTabIndex = 0;
    }
  }

  @override
  Widget build(BuildContext context) {
    final state = widget.appState;
    final role = state.currentRole;

    return Scaffold(
      body: _buildCurrentTabContent(context, role, state),
      bottomNavigationBar: NeurovaBottomBar(
        currentIndex: _currentTabIndex,
        role: role,
        onTabSelected: (index) {
          setState(() => _currentTabIndex = index);
        },
      ),
    );
  }

  Widget _buildCurrentTabContent(BuildContext context, UserRole role, AppState state) {
    switch (role) {
      case UserRole.patient:
        switch (_currentTabIndex) {
          case 0:
            return UserHomeScreen(
              user: state.currentUser ?? SeedData.demoUser,
              todayMood: state.todayMood,
              upcomingAppointment: state.upcomingAppointment,
              onMoodSelected: (mood) => state.logMood(mood: mood),
              onNavigateToCheckIn: () => _openDailyCheckIn(context),
              onNavigateToAssessments: () => setState(() => _currentTabIndex = 2),
              onNavigateToAiGuide: () => setState(() => _currentTabIndex = 3),
              onNavigateToAppointments: () => setState(() => _currentTabIndex = 4),
              onNavigateToMoodCalendar: () => _push(context, MoodCalendarScreen(moods: state.moods, onBack: () => Navigator.pop(context))),
              onNavigateToTrends: () => _push(context, MoodTrendsScreen(onBack: () => Navigator.pop(context))),
              onNavigateToSleep: () => _push(context, SleepTrackingScreen(sleepData: state.sleep, onBack: () => Navigator.pop(context))),
              onNavigateToNotifications: () => _openNotifications(context),
            );
          case 1:
            return DailyCheckInScreen(
              onCheckInSubmit: (mood, tags, note, energy) {
                state.logMood(mood: mood, tags: tags, note: note, energyLevel: energy);
                _push(
                  context,
                  CheckInCompletedScreen(
                    onViewInsights: () {
                      Navigator.pop(context);
                      _push(context, MoodTrendsScreen(onBack: () => Navigator.pop(context)));
                    },
                    onBackToHome: () {
                      Navigator.pop(context);
                      setState(() => _currentTabIndex = 0);
                    },
                  ),
                );
              },
              onBack: () => setState(() => _currentTabIndex = 0),
            );
          case 2:
            return ScreeningHubScreen(
              onSelectAssessment: (assessment) => _startAssessmentFlow(context, assessment),
              onBack: () => setState(() => _currentTabIndex = 0),
            );
          case 3:
            return AiGuideLandingScreen(
              onStartChat: () => _openAiChat(context),
              onExploreBreathing: () => _push(context, AiGuidanceScreen(onBack: () => Navigator.pop(context))),
              onOpenHandoff: () => _openHandoff(context),
              onBack: () => setState(() => _currentTabIndex = 0),
            );
          case 4:
            return ProfessionalDiscoveryScreen(
              professionals: state.professionals,
              onSelectProfessional: (prof) => _openDoctorProfile(context, prof),
              onBack: () => setState(() => _currentTabIndex = 0),
            );
          case 5:
          default:
            return UserProfileScreen(
              user: state.currentUser ?? SeedData.demoUser,
              onQuickSwitchRole: (r) => state.quickSwitchRole(r),
              onLogout: () => state.logout(),
              onBack: () => setState(() => _currentTabIndex = 0),
            );
        }

      case UserRole.psychologist:
      case UserRole.counsellor:
        switch (_currentTabIndex) {
          case 0:
            return ProfHomeScreen(
              professional: state.currentUser ?? SeedData.demoPsychologist,
              todayAppointments: state.appointments,
              onOpenPatientProfile: (p) => _openPatientOverview(context, p),
              onStartVideo: () => _openVideoConsultation(context, 'Sarah Mehta'),
              onOpenSessionNotes: () => _openSessionNotes(context),
            );
          case 1:
            return ProfPatientsScreen(
              patients: state.patients,
              onSelectPatient: (p) => _openPatientOverview(context, p),
              onBack: () => setState(() => _currentTabIndex = 0),
            );
          case 2:
            return Scaffold(
              appBar: AppBar(title: const Text('Appointments Schedule')),
              body: ListView.builder(
                padding: const EdgeInsets.all(16),
                itemCount: state.appointments.length,
                itemBuilder: (ctx, i) {
                  final apt = state.appointments[i];
                  return Card(
                    margin: const EdgeInsets.only(bottom: 12),
                    child: ListTile(
                      leading: const CircleAvatar(child: Text('👩')),
                      title: Text(apt.userName, style: const TextStyle(fontWeight: FontWeight.bold)),
                      subtitle: Text('${apt.dateString} • ${apt.timeSlot} • ${apt.type.displayName}'),
                      trailing: ElevatedButton(
                        onPressed: () => _openVideoConsultation(context, apt.userName),
                        child: const Text('Join'),
                      ),
                    ),
                  );
                },
              ),
            );
          case 3:
            return role == UserRole.counsellor
                ? ProfResourcesScreen(onBack: () => setState(() => _currentTabIndex = 0))
                : ReportsScreen(reports: SeedData.demoReports, onBack: () => setState(() => _currentTabIndex = 0));
          case 4:
          default:
            return ProfProfileScreen(
              professional: state.currentUser ?? SeedData.demoPsychologist,
              onQuickSwitchRole: (r) => state.quickSwitchRole(r),
              onLogout: () => state.logout(),
              onBack: () => setState(() => _currentTabIndex = 0),
            );
        }

      case UserRole.admin:
        switch (_currentTabIndex) {
          case 0:
            return AdminHomeScreen(
              admin: state.currentUser ?? SeedData.demoAdmin,
              onOpenDoctors: () => setState(() => _currentTabIndex = 2),
              onOpenUsers: () => setState(() => _currentTabIndex = 1),
              onOpenAssessments: () => setState(() => _currentTabIndex = 3),
              onOpenSettings: () => setState(() => _currentTabIndex = 4),
            );
          case 1:
            return AdminUsersScreen(
              users: state.patients,
              onBack: () => setState(() => _currentTabIndex = 0),
            );
          case 2:
            return AdminProfessionalsScreen(
              professionals: state.professionals,
              onUpdateStatus: (id, status) => state.updateDoctorVerification(id, status),
              onBack: () => setState(() => _currentTabIndex = 0),
            );
          case 3:
            return AdminAssessmentsScreen(
              onBack: () => setState(() => _currentTabIndex = 0),
            );
          case 4:
          default:
            return AdminSettingsScreen(
              onQuickSwitchRole: (r) => state.quickSwitchRole(r),
              onLogout: () => state.logout(),
              onBack: () => setState(() => _currentTabIndex = 0),
            );
        }
    }
  }

  void _push(BuildContext context, Widget screen) {
    Navigator.of(context).push(MaterialPageRoute(builder: (_) => screen));
  }

  void _openDailyCheckIn(BuildContext context) {
    _push(
      context,
      DailyCheckInScreen(
        onCheckInSubmit: (mood, tags, note, energy) {
          widget.appState.logMood(mood: mood, tags: tags, note: note, energyLevel: energy);
          _push(
            context,
            CheckInCompletedScreen(
              onViewInsights: () {
                Navigator.pop(context);
                _push(context, MoodTrendsScreen(onBack: () => Navigator.pop(context)));
              },
              onBackToHome: () {
                Navigator.pop(context);
                Navigator.pop(context);
              },
            ),
          );
        },
        onBack: () => Navigator.pop(context),
      ),
    );
  }

  void _startAssessmentFlow(BuildContext context, AssessmentType type) {
    widget.appState.startAssessment(type);
    _push(
      context,
      AssessmentIntroScreen(
        assessment: type,
        onStartAssessment: () => _openAssessmentQuestions(context, type),
        onBack: () => Navigator.pop(context),
      ),
    );
  }

  void _openAssessmentQuestions(BuildContext context, AssessmentType type) {
    final questions = SeedData.getQuestionsFor(type);
    Navigator.push(
      context,
      MaterialPageRoute(
        builder: (ctx) {
          return ListenableBuilder(
            listenable: widget.appState,
            builder: (c, _) {
              final activeIdx = widget.appState.activeQuestionIndex;
              final q = activeIdx < questions.length ? questions[activeIdx] : null;
              final selectedScore = q != null ? widget.appState.activeAnswers[q.id] : null;

              return AssessmentQuestionScreen(
                assessmentType: type,
                questions: questions,
                currentIndex: activeIdx,
                selectedScore: selectedScore,
                onOptionSelected: (score) => widget.appState.answerCurrentQuestion(score),
                onNext: () {
                  final hasMore = widget.appState.nextQuestion();
                  if (!hasMore) {
                    Navigator.pushReplacement(
                      context,
                      MaterialPageRoute(
                        builder: (_) => AssessmentCompletedScreen(
                          assessmentType: type,
                          onViewResults: () {
                            Navigator.pushReplacement(
                              context,
                              MaterialPageRoute(
                                builder: (_) => ResultsOverviewScreen(
                                  results: widget.appState.assessmentResults,
                                  onViewDetail: (t) => _openAssessmentDetail(context, t),
                                  onShareWithDoctor: () => _openHandoff(context),
                                  onBack: () => Navigator.pop(context),
                                ),
                              ),
                            );
                          },
                          onBackToHome: () => Navigator.pop(context),
                        ),
                      ),
                    );
                  }
                },
                onPrevious: () => widget.appState.previousQuestion(),
                onClose: () => Navigator.pop(context),
              );
            },
          );
        },
      ),
    );
  }

  void _openAssessmentDetail(BuildContext context, AssessmentType type) {
    final res = widget.appState.assessmentResults.firstWhere(
      (r) => r.assessmentType == type,
      orElse: () => widget.appState.assessmentResults.first,
    );
    _push(
      context,
      AssessmentDetailScreen(
        result: res,
        onRetake: () => _startAssessmentFlow(context, type),
        onConsultDoctor: () => _openDoctorProfile(context, SeedData.demoPsychologist),
        onBack: () => Navigator.pop(context),
      ),
    );
  }

  void _openAiChat(BuildContext context) {
    _push(
      context,
      ListenableBuilder(
        listenable: widget.appState,
        builder: (ctx, _) {
          return AiChatScreen(
            messages: widget.appState.aiChatMessages,
            onSendMessage: (txt) => widget.appState.sendAiMessage(txt),
            onOpenBreathing: () => _push(context, AiGuidanceScreen(onBack: () => Navigator.pop(context))),
            onOpenHandoff: () => _openHandoff(context),
            onBack: () => Navigator.pop(context),
          );
        },
      ),
    );
  }

  void _openHandoff(BuildContext context) {
    _push(
      context,
      ProfessionalHandoffScreen(
        onFindPsychologist: () {
          Navigator.pop(context);
          setState(() => _currentTabIndex = 4);
        },
        onBack: () => Navigator.pop(context),
      ),
    );
  }

  void _openDoctorProfile(BuildContext context, UserModel prof) {
    _push(
      context,
      ProfessionalProfileScreen(
        professional: prof,
        onBookAppointment: () => _openSelectDateTime(context, prof),
        onChatClick: () => _openChatWithDoctor(context, prof.fullName),
        onBack: () => Navigator.pop(context),
      ),
    );
  }

  void _openSelectDateTime(BuildContext context, UserModel prof) {
    _push(
      context,
      SelectDateTimeScreen(
        professional: prof,
        onConfirmBooking: (date, slot, type) {
          widget.appState.bookAppointment(
            professional: prof,
            dateString: date,
            timeSlot: slot,
            type: type,
          );
          final booked = widget.appState.appointments.first;
          Navigator.pushReplacement(
            context,
            MaterialPageRoute(
              builder: (_) => AppointmentConfirmedScreen(
                appointment: booked,
                onJoinVideo: () => _openVideoConsultation(context, prof.fullName),
                onBackToHome: () {
                  Navigator.pop(context);
                  setState(() => _currentTabIndex = 0);
                },
              ),
            ),
          );
        },
        onBack: () => Navigator.pop(context),
      ),
    );
  }

  void _openChatWithDoctor(BuildContext context, String docName) {
    _push(
      context,
      ListenableBuilder(
        listenable: widget.appState,
        builder: (ctx, _) {
          return UserChatScreen(
            professionalName: docName,
            messages: widget.appState.userChatMessages,
            onSendMessage: (msg) => widget.appState.sendDoctorChatMessage(msg),
            onStartVideoCall: () => _openVideoConsultation(context, docName),
            onBack: () => Navigator.pop(context),
          );
        },
      ),
    );
  }

  void _openVideoConsultation(BuildContext context, String participantName) {
    _push(
      context,
      VideoConsultationScreen(
        doctorName: participantName,
        onEndCall: () => Navigator.pop(context),
      ),
    );
  }

  void _openPatientOverview(BuildContext context, UserModel patient) {
    _push(
      context,
      ProfPatientOverviewScreen(
        patient: patient,
        onStartVideo: () => _openVideoConsultation(context, patient.fullName),
        onMessage: () => _openChatWithDoctor(context, patient.fullName),
        onSaveSessionNote: (note) => widget.appState.saveSessionNote(note),
        onBack: () => Navigator.pop(context),
      ),
    );
  }

  void _openSessionNotes(BuildContext context) {
    final note = widget.appState.sessionNotes.first;
    _openPatientOverview(
      context,
      UserModel(
        id: note.patientId,
        fullName: note.patientName,
        email: '${note.patientId}@example.com',
        phone: '+91 98201 43210',
        role: UserRole.patient,
        age: note.patientAge,
        occupation: 'Product Manager',
      ),
    );
  }

  void _openNotifications(BuildContext context) {
    _push(
      context,
      ListenableBuilder(
        listenable: widget.appState,
        builder: (ctx, _) {
          return NotificationsScreen(
            notifications: widget.appState.notifications,
            onMarkAllRead: () => widget.appState.markNotificationsRead(),
            onBack: () => Navigator.pop(context),
          );
        },
      ),
    );
  }
}
