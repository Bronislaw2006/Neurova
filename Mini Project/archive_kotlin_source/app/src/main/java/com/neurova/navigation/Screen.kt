package com.neurova.navigation

sealed class Screen(val route: String) {
    // Onboarding & Auth
    object Splash : Screen("splash")
    object Welcome : Screen("welcome")
    object RoleSelection : Screen("role_selection")
    object SignIn : Screen("sign_in")
    object CreateAccount : Screen("create_account")
    object OtpVerification : Screen("otp_verification")
    object PrivacyConsent : Screen("privacy_consent")
    object HowItWorks : Screen("how_it_works")

    // User Flow
    object UserHome : Screen("user_home")
    object DailyCheckIn : Screen("daily_checkin")
    object CheckInCompleted : Screen("checkin_completed")
    object MoodCalendar : Screen("mood_calendar")
    object MoodTrends : Screen("mood_trends")
    object SleepTracking : Screen("sleep_tracking")
    object ScreeningHub : Screen("screening_hub")
    object AssessmentIntro : Screen("assessment_intro")
    object AssessmentQuestion : Screen("assessment_question")
    object AssessmentCompleted : Screen("assessment_completed")
    object ResultsOverview : Screen("results_overview")
    object AssessmentDetail : Screen("assessment_detail")
    object PersonalWellbeingProfile : Screen("personal_wellbeing_profile")
    object HistoricalTrends : Screen("historical_trends")
    object AiSummary : Screen("ai_summary")
    object AiGuide : Screen("ai_guide")
    object AiChat : Screen("ai_chat")
    object AiGuidance : Screen("ai_guidance")
    object ProfessionalHandoff : Screen("professional_handoff")
    object ProfessionalDiscovery : Screen("professional_discovery")
    object ProfessionalProfile : Screen("professional_profile")
    object SelectDateTime : Screen("select_datetime")
    object AppointmentConfirmed : Screen("appointment_confirmed")
    object AppointmentDetails : Screen("appointment_details")
    object UserChat : Screen("user_chat")
    object VideoConsultation : Screen("video_consultation")
    object SessionSummary : Screen("session_summary")
    object Reports : Screen("reports")
    object UserProfile : Screen("user_profile")

    // Professional Flow
    object ProfHome : Screen("prof_home")
    object ProfPatients : Screen("prof_patients")
    object ProfPatientOverview : Screen("prof_patient_overview")
    object ProfPatientInsights : Screen("prof_patient_insights")
    object ProfSessionVideo : Screen("prof_session_video")
    object ProfSessionNotes : Screen("prof_session_notes")
    object ProfTherapyPlan : Screen("prof_therapy_plan")
    object ProfAppointments : Screen("prof_appointments")
    object ProfResources : Screen("prof_resources")
    object ProfProfile : Screen("prof_profile")

    // Admin Flow
    object AdminHome : Screen("admin_home")
    object AdminUsers : Screen("admin_users")
    object AdminProfessionals : Screen("admin_professionals")
    object AdminAssessments : Screen("admin_assessments")
    object AdminSettings : Screen("admin_settings")

    // Common
    object Notifications : Screen("notifications")
}
