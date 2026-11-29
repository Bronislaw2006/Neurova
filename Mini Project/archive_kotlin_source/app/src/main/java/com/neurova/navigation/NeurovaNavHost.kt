package com.neurova.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import com.neurova.NeurovaApplication
import com.neurova.data.local.SeedData
import com.neurova.data.repository.*
import com.neurova.domain.model.*
import com.neurova.ui.admin.*
import com.neurova.ui.auth.*
import com.neurova.ui.components.NeurovaBottomBar
import com.neurova.ui.notifications.NotificationsScreen
import com.neurova.ui.onboarding.*
import com.neurova.ui.professional.*
import com.neurova.ui.user.ai.*
import com.neurova.ui.user.assessments.*
import com.neurova.ui.user.consultation.*
import com.neurova.ui.user.home.UserHomeScreen
import com.neurova.ui.user.professionals.*
import com.neurova.ui.user.profile.UserProfileScreen
import com.neurova.ui.user.results.*
import com.neurova.ui.user.wellbeing.*
import com.neurova.viewmodel.*

@Composable
fun NeurovaNavHost(
    navController: NavHostController = rememberNavController(),
    authViewModel: AuthViewModel,
    userHomeViewModel: UserHomeViewModel,
    assessmentViewModel: AssessmentViewModel,
    appointmentViewModel: AppointmentViewModel,
    chatViewModel: ChatViewModel,
    professionalViewModel: ProfessionalViewModel,
    adminViewModel: AdminViewModel
) {
    val currentUser by authViewModel.currentUser.collectAsState()
    val selectedRole by authViewModel.selectedRole.collectAsState()

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: Screen.Splash.route

    // Check if bottom bar should be visible for current route
    val isBottomBarVisible = currentRoute in listOf(
        Screen.UserHome.route, Screen.DailyCheckIn.route, Screen.ScreeningHub.route,
        Screen.AiGuide.route, Screen.SelectDateTime.route, Screen.UserProfile.route,
        Screen.ProfHome.route, Screen.ProfPatients.route, Screen.ProfAppointments.route,
        Screen.ProfResources.route, Screen.ProfProfile.route,
        Screen.AdminHome.route, Screen.AdminUsers.route, Screen.AdminProfessionals.route,
        Screen.AdminAssessments.route, Screen.AdminSettings.route
    )

    // Current effective role
    val effectiveRole = currentUser?.role ?: selectedRole

    Scaffold(
        bottomBar = {
            if (isBottomBarVisible && currentUser != null) {
                NeurovaBottomBar(
                    currentRoute = currentRoute,
                    role = effectiveRole,
                    onNavigate = { targetRoute ->
                        navController.navigate(targetRoute) {
                            popUpTo(navController.graph.startDestinationId) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Splash.route,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // ==================== ONBOARDING & AUTH ====================
            composable(Screen.Splash.route) {
                BrandSplashScreen(
                    onGetStarted = { navController.navigate(Screen.Welcome.route) }
                )
            }

            composable(Screen.Welcome.route) {
                WelcomeScreen(
                    onContinue = { navController.navigate(Screen.RoleSelection.route) },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.RoleSelection.route) {
                RoleSelectionScreen(
                    selectedRole = selectedRole,
                    onRoleSelected = { role -> authViewModel.selectRole(role) },
                    onContinue = { navController.navigate(Screen.PrivacyConsent.route) },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.PrivacyConsent.route) {
                PrivacyConsentScreen(
                    onConsentApproved = {
                        authViewModel.saveConsent(true)
                        navController.navigate(Screen.HowItWorks.route)
                    },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.HowItWorks.route) {
                HowItWorksScreen(
                    onContinue = { navController.navigate(Screen.SignIn.route) },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.SignIn.route) {
                SignInScreen(
                    onSignInSuccess = {
                        authViewModel.login(
                            email = "user@neurova.demo",
                            password = "password123",
                            onSuccess = { user ->
                                routeToDashboard(user, navController)
                            },
                            onError = {}
                        )
                    },
                    onCreateAccountClick = { navController.navigate(Screen.CreateAccount.route) },
                    onBack = { navController.popBackStack() },
                    onQuickDemoLogin = { role ->
                        authViewModel.quickSwitchRole(role) { user ->
                            routeToDashboard(user, navController)
                        }
                    }
                )
            }

            composable(Screen.CreateAccount.route) {
                CreateAccountScreen(
                    role = selectedRole,
                    onCreateSuccess = { navController.navigate(Screen.OtpVerification.route) },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.OtpVerification.route) {
                OtpVerificationScreen(
                    phoneNumber = "+91 98201 43210",
                    onVerifySuccess = {
                        authViewModel.login("user@neurova.demo", "password123", { user ->
                            routeToDashboard(user, navController)
                        }, {})
                    },
                    onBack = { navController.popBackStack() }
                )
            }

            // ==================== USER FLOW ====================
            composable(Screen.UserHome.route) {
                val user = currentUser ?: SeedData.demoUser.toDomain()
                LaunchedEffect(user.id) {
                    userHomeViewModel.loadData(user.id)
                }
                val todayMood by userHomeViewModel.todayMood.collectAsState()
                val upcomingAppointment by userHomeViewModel.upcomingAppointment.collectAsState()

                UserHomeScreen(
                    user = user,
                    todayMood = todayMood,
                    upcomingAppointment = upcomingAppointment,
                    onMoodSelected = { mood ->
                        userHomeViewModel.logMood(user.id, mood)
                    },
                    onNavigateToCheckIn = { navController.navigate(Screen.DailyCheckIn.route) },
                    onNavigateToAssessments = { navController.navigate(Screen.ScreeningHub.route) },
                    onNavigateToAiGuide = { navController.navigate(Screen.AiGuide.route) },
                    onNavigateToAppointments = { navController.navigate(Screen.SelectDateTime.route) },
                    onNavigateToMoodCalendar = { navController.navigate(Screen.MoodCalendar.route) },
                    onNavigateToTrends = { navController.navigate(Screen.MoodTrends.route) },
                    onNavigateToNotifications = { navController.navigate(Screen.Notifications.route) }
                )
            }

            composable(Screen.DailyCheckIn.route) {
                val user = currentUser ?: SeedData.demoUser.toDomain()
                DailyCheckInScreen(
                    onCheckInSubmit = { mood, note ->
                        userHomeViewModel.logMood(user.id, mood, note)
                        navController.navigate(Screen.CheckInCompleted.route)
                    },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.CheckInCompleted.route) {
                CheckInCompletedScreen(
                    onViewInsights = { navController.navigate(Screen.MoodTrends.route) },
                    onBackToHome = { navController.navigate(Screen.UserHome.route) }
                )
            }

            composable(Screen.MoodCalendar.route) {
                MoodCalendarScreen(onBack = { navController.popBackStack() })
            }

            composable(Screen.MoodTrends.route) {
                MoodStressTrendsScreen(onBack = { navController.popBackStack() })
            }

            composable(Screen.SleepTracking.route) {
                SleepTrackingScreen(onBack = { navController.popBackStack() })
            }

            composable(Screen.ScreeningHub.route) {
                ScreeningHubScreen(
                    onSelectAssessment = { assessment ->
                        assessmentViewModel.startAssessment(assessment)
                        navController.navigate(Screen.AssessmentIntro.route)
                    },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.AssessmentIntro.route) {
                val assessment by assessmentViewModel.currentAssessment.collectAsState()
                AssessmentIntroScreen(
                    assessment = assessment,
                    onStartAssessment = { navController.navigate(Screen.AssessmentQuestion.route) },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.AssessmentQuestion.route) {
                val assessment by assessmentViewModel.currentAssessment.collectAsState()
                val questions by assessmentViewModel.questions.collectAsState()
                val currentIndex by assessmentViewModel.currentIndex.collectAsState()
                val answers by assessmentViewModel.answers.collectAsState()
                val currentQ = questions.getOrNull(currentIndex)
                val selectedScore = currentQ?.let { answers[it.id] }

                AssessmentQuestionScreen(
                    assessmentType = assessment,
                    questions = questions,
                    currentIndex = currentIndex,
                    selectedScore = selectedScore,
                    onOptionSelected = { score -> assessmentViewModel.selectOption(score) },
                    onNextClicked = {
                        val userId = currentUser?.id ?: "user_sarah"
                        assessmentViewModel.nextQuestion(userId) {
                            navController.navigate(Screen.AssessmentCompleted.route)
                        }
                    },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.AssessmentCompleted.route) {
                AssessmentCompletedScreen(
                    onViewResults = { navController.navigate(Screen.ResultsOverview.route) },
                    onBackToHome = { navController.navigate(Screen.UserHome.route) }
                )
            }

            composable(Screen.ResultsOverview.route) {
                val results by assessmentViewModel.allResults.collectAsState()
                ResultsOverviewScreen(
                    results = results,
                    onViewDetail = { type ->
                        navController.navigate(Screen.AssessmentDetail.route)
                    },
                    onViewAllDetailed = { navController.navigate(Screen.AssessmentDetail.route) },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.AssessmentDetail.route) {
                val result by assessmentViewModel.currentResult.collectAsState()
                val type = result?.assessmentType ?: AssessmentType.PHQ_9
                val score = result?.score ?: 8
                val severity = result?.severityLevel ?: "Mild"

                AssessmentDetailScreen(
                    assessmentType = type,
                    score = score,
                    severity = severity,
                    differenceLastMonth = -3,
                    onViewBreakdown = { navController.navigate(Screen.HistoricalTrends.route) },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.PersonalWellbeingProfile.route) {
                PersonalWellbeingProfileScreen(
                    onNavigateToDetail = { topic ->
                        when (topic) {
                            "Mood" -> navController.navigate(Screen.MoodTrends.route)
                            "Sleep" -> navController.navigate(Screen.SleepTracking.route)
                            else -> navController.navigate(Screen.AiSummary.route)
                        }
                    },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.HistoricalTrends.route) {
                HistoricalTrendsScreen(onBack = { navController.popBackStack() })
            }

            composable(Screen.AiSummary.route) {
                AiSummaryScreen(onBack = { navController.popBackStack() })
            }

            composable(Screen.AiGuide.route) {
                AiGuideLandingScreen(
                    onStartChat = { navController.navigate(Screen.AiChat.route) },
                    onExploreTopic = { topic -> navController.navigate(Screen.AiChat.route) },
                    onOpenGuidance = { navController.navigate(Screen.AiGuidance.route) },
                    onOpenHandoff = { navController.navigate(Screen.ProfessionalHandoff.route) },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.AiChat.route) {
                LaunchedEffect(Unit) {
                    chatViewModel.loadAiChat()
                }
                val messages by chatViewModel.aiMessages.collectAsState()

                AiChatScreen(
                    messages = messages,
                    onSendMessage = { text -> chatViewModel.sendAiMessage(text) },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.AiGuidance.route) {
                AiGuidanceScreen(onBack = { navController.popBackStack() })
            }

            composable(Screen.ProfessionalHandoff.route) {
                ProfessionalHandoffScreen(
                    onFindPsychologist = { navController.navigate(Screen.ProfessionalDiscovery.route) },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.ProfessionalDiscovery.route) {
                val psychologists = listOf(SeedData.demoPsychologist) + SeedData.demoOtherPsychologists
                ProfessionalDiscoveryScreen(
                    professionals = psychologists.map { it.toDomain() },
                    onSelectProfessional = { prof ->
                        navController.navigate(Screen.ProfessionalProfile.route)
                    },
                    onOpenFilters = {},
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.ProfessionalProfile.route) {
                val prof = SeedData.demoPsychologist.toDomain()
                ProfessionalProfileScreen(
                    professional = prof,
                    onBookAppointment = { navController.navigate(Screen.SelectDateTime.route) },
                    onSendMessage = { navController.navigate(Screen.UserChat.route) },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.SelectDateTime.route) {
                val prof = SeedData.demoPsychologist.toDomain()
                val user = currentUser ?: SeedData.demoUser.toDomain()
                SelectDateTimeScreen(
                    professional = prof,
                    onConfirmBooking = { date, slot, type ->
                        appointmentViewModel.bookAppointment(
                            userId = user.id,
                            userName = user.fullName,
                            professional = prof,
                            dateString = date,
                            timeSlot = slot,
                            type = type,
                            onSuccess = { apt ->
                                navController.navigate(Screen.AppointmentConfirmed.route)
                            },
                            onError = {}
                        )
                    },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.AppointmentConfirmed.route) {
                val apt = appointmentViewModel.lastBooked.collectAsState().value ?: SeedData.demoAppointments[0].toDomain()
                AppointmentConfirmedScreen(
                    appointment = apt,
                    onViewAppointment = { navController.navigate(Screen.AppointmentDetails.route) },
                    onBackToHome = { navController.navigate(Screen.UserHome.route) }
                )
            }

            composable(Screen.AppointmentDetails.route) {
                val apt = appointmentViewModel.lastBooked.collectAsState().value ?: SeedData.demoAppointments[0].toDomain()
                AppointmentDetailsScreen(
                    appointment = apt,
                    onJoinConsultation = { navController.navigate(Screen.VideoConsultation.route) },
                    onReschedule = { navController.navigate(Screen.SelectDateTime.route) },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.UserChat.route) {
                LaunchedEffect(Unit) {
                    chatViewModel.loadConversation("conv_sarah_ananya")
                }
                val msgs by chatViewModel.messages.collectAsState()
                UserChatScreen(
                    doctorName = "Dr. Ananya Rao",
                    messages = msgs,
                    onSendMessage = { text ->
                        chatViewModel.sendMessage("conv_sarah_ananya", "user_sarah", "Sarah", text)
                    },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.VideoConsultation.route) {
                VideoConsultationScreen(
                    title = "Session with Dr. Ananya Rao",
                    onEndSession = { navController.navigate(Screen.SessionSummary.route) }
                )
            }

            composable(Screen.SessionSummary.route) {
                SessionSummaryScreen(
                    onViewFullSummary = { navController.navigate(Screen.Reports.route) },
                    onBack = { navController.navigate(Screen.UserHome.route) }
                )
            }

            composable(Screen.Reports.route) {
                val reports = SeedData.demoReports.map { it.toDomain() }
                ReportsScreen(
                    reports = reports,
                    onViewReport = { rep -> },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.UserProfile.route) {
                val user = currentUser ?: SeedData.demoUser.toDomain()
                UserProfileScreen(
                    user = user,
                    onLogout = {
                        authViewModel.logout {
                            navController.navigate(Screen.SignIn.route) {
                                popUpTo(0) { inclusive = true }
                            }
                        }
                    },
                    onBack = { navController.popBackStack() }
                )
            }

            // ==================== PROFESSIONAL FLOW ====================
            composable(Screen.ProfHome.route) {
                val user = currentUser ?: SeedData.demoPsychologist.toDomain()
                LaunchedEffect(user.id) {
                    professionalViewModel.loadDashboard(user.id)
                }
                val apts by professionalViewModel.appointments.collectAsState()

                ProfessionalDashboardScreen(
                    user = user,
                    appointments = apts,
                    onSelectPatient = { patientId ->
                        navController.navigate(Screen.ProfPatientOverview.route)
                    },
                    onStartSession = { apt ->
                        navController.navigate(Screen.ProfSessionVideo.route)
                    },
                    onNavigateToAppointments = { navController.navigate(Screen.ProfAppointments.route) },
                    onNavigateToPatients = { navController.navigate(Screen.ProfPatients.route) }
                )
            }

            composable(Screen.ProfPatients.route) {
                val isCounsellor = currentUser?.role == UserRole.COUNSELLOR
                val patients by professionalViewModel.patients.collectAsState()

                PatientListScreen(
                    title = if (isCounsellor) "My Clients" else "My Patients",
                    patients = patients,
                    onSelectPatient = { id ->
                        navController.navigate(Screen.ProfPatientOverview.route)
                    },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.ProfPatientOverview.route) {
                val isCounsellor = currentUser?.role == UserRole.COUNSELLOR
                PatientOverviewScreen(
                    patientName = if (isCounsellor) "Aarav Mehta" else "Sneha Kapoor",
                    patientAge = if (isCounsellor) 21 else 19,
                    patientGender = if (isCounsellor) "Male" else "Female",
                    clientId = if (isCounsellor) "NV-C-1024" else "NV-2025-0187",
                    onNavigateToAssessments = { navController.navigate(Screen.ProfPatientInsights.route) },
                    onNavigateToSessionNotes = { navController.navigate(Screen.ProfSessionNotes.route) },
                    onNavigateToTherapyPlan = { navController.navigate(Screen.ProfTherapyPlan.route) },
                    onNavigateToChat = { navController.navigate(Screen.UserChat.route) },
                    onScheduleSession = { navController.navigate(Screen.ProfAppointments.route) },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.ProfPatientInsights.route) {
                PatientInsightsScreen(
                    patientName = if (currentUser?.role == UserRole.COUNSELLOR) "Aarav Mehta" else "Sneha Kapoor",
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.ProfSessionVideo.route) {
                VideoConsultationScreen(
                    title = if (currentUser?.role == UserRole.COUNSELLOR) "Session with Aarav Mehta" else "Session with Sneha Kapoor",
                    onEndSession = { navController.navigate(Screen.ProfSessionNotes.route) }
                )
            }

            composable(Screen.ProfSessionNotes.route) {
                val note = SeedData.demoSessionNotes[0].toDomain()
                SessionNotesScreen(
                    note = note,
                    onSaveDraft = { n -> navController.popBackStack() },
                    onSaveSession = { n ->
                        professionalViewModel.saveSessionNote(n)
                        navController.navigate(Screen.ProfHome.route)
                    },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.ProfTherapyPlan.route) {
                val plan = SeedData.demoSupportPlans[0].toDomain()
                TherapyPlanScreen(
                    plan = plan,
                    onUpdatePlan = { p ->
                        professionalViewModel.updateSupportPlan(p)
                        navController.popBackStack()
                    },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.ProfAppointments.route) {
                val apts by professionalViewModel.appointments.collectAsState()
                SelectDateTimeScreen(
                    professional = currentUser ?: SeedData.demoPsychologist.toDomain(),
                    onConfirmBooking = { _, _, _ -> navController.popBackStack() },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.ProfResources.route) {
                ResourcesLibraryScreen(
                    resources = SeedData.demoResources,
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.ProfProfile.route) {
                val prof = currentUser ?: SeedData.demoPsychologist.toDomain()
                ProfessionalProfileScreen(
                    user = prof,
                    onLogout = {
                        authViewModel.logout {
                            navController.navigate(Screen.SignIn.route) {
                                popUpTo(0) { inclusive = true }
                            }
                        }
                    },
                    onBack = { navController.popBackStack() }
                )
            }

            // ==================== ADMIN FLOW ====================
            composable(Screen.AdminHome.route) {
                val stats by adminViewModel.stats.collectAsState()
                AdminDashboardScreen(
                    stats = stats,
                    onNavigateToUsers = { navController.navigate(Screen.AdminUsers.route) },
                    onNavigateToProfessionals = { navController.navigate(Screen.AdminProfessionals.route) },
                    onNavigateToAssessments = { navController.navigate(Screen.AdminAssessments.route) },
                    onLogout = {
                        authViewModel.logout {
                            navController.navigate(Screen.SignIn.route) {
                                popUpTo(0) { inclusive = true }
                            }
                        }
                    }
                )
            }

            composable(Screen.AdminUsers.route) {
                val users by adminViewModel.users.collectAsState()
                AdminUsersScreen(
                    users = users,
                    onToggleActive = { id, active -> adminViewModel.toggleUserActive(id, active) },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.AdminProfessionals.route) {
                val professionals by adminViewModel.professionals.collectAsState()
                AdminProfessionalsScreen(
                    professionals = professionals,
                    onUpdateStatus = { id, status -> adminViewModel.updateProfessionalStatus(id, status) },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.AdminAssessments.route) {
                AdminAssessmentsScreen(onBack = { navController.popBackStack() })
            }

            composable(Screen.AdminSettings.route) {
                AdminAssessmentsScreen(onBack = { navController.popBackStack() })
            }

            // ==================== NOTIFICATIONS ====================
            composable(Screen.Notifications.route) {
                val notifications = SeedData.demoNotifications.map { it.toDomain() }
                NotificationsScreen(
                    notifications = notifications,
                    onNotificationClick = {},
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}

fun routeToDashboard(user: User, navController: NavHostController) {
    val destination = when (user.role) {
        UserRole.PATIENT -> Screen.UserHome.route
        UserRole.PSYCHOLOGIST, UserRole.COUNSELLOR -> Screen.ProfHome.route
        UserRole.ADMIN -> Screen.AdminHome.route
    }
    navController.navigate(destination) {
        popUpTo(Screen.SignIn.route) { inclusive = true }
    }
}
