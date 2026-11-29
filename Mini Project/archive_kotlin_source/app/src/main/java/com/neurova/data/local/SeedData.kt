package com.neurova.data.local

import com.neurova.data.local.entity.*
import com.neurova.domain.model.*

object SeedData {

    val demoUser = UserEntity(
        id = "user_sarah",
        fullName = "Sarah",
        email = "user@neurova.demo",
        phone = "+91 98201 43210",
        role = "PATIENT",
        age = 24,
        gender = "Female",
        occupation = "Graduate Student",
        location = "Mumbai, India",
        avatarUrl = "",
        isActive = true
    )

    val demoPsychologist = UserEntity(
        id = "prof_ananya_rao",
        fullName = "Dr. Ananya Rao",
        email = "professional@neurova.demo",
        phone = "+91 98200 11223",
        role = "PSYCHOLOGIST",
        age = 36,
        gender = "Female",
        occupation = "Clinical Psychologist",
        location = "Mumbai, Maharashtra • Online & In-person",
        qualification = "MSc Clinical Psychology, PhD",
        specialization = "Anxiety, Depression, Trauma, Stress Management",
        experienceYears = 8,
        registrationNumber = "RCI-CR-2017-0982",
        bio = "Compassionate and evidence-based therapy to help you overcome challenges and build a healthier, happier life.",
        rating = 4.9f,
        reviewCount = 120,
        consultationFee = "₹1,800 / session",
        verificationStatus = "VERIFIED",
        isOnline = true
    )

    val demoCounsellor = UserEntity(
        id = "prof_priya_sharma",
        fullName = "Priya Sharma",
        email = "counsellor@neurova.demo",
        phone = "+91 98200 44556",
        role = "COUNSELLOR",
        age = 31,
        gender = "Female",
        occupation = "Counselling Psychologist",
        location = "Pune, Maharashtra • Online",
        qualification = "M.A. Counselling Psychology",
        specialization = "Academic Stress, Career Guidance, Self-Esteem",
        experienceYears = 4,
        registrationNumber = "BPA-2020-4102",
        bio = "Dedicated counsellor fostering safe spaces for young adults to find clarity, confidence and emotional balance.",
        rating = 4.9f,
        reviewCount = 98,
        consultationFee = "₹1,200 / session",
        verificationStatus = "VERIFIED",
        isOnline = true
    )

    val demoOtherPsychologists = listOf(
        UserEntity(
            id = "prof_neha_sharma",
            fullName = "Dr. Neha Sharma",
            email = "neha.sharma@neurova.demo",
            phone = "+91 98200 77889",
            role = "PSYCHOLOGIST",
            qualification = "M.Phil Clinical Psychology",
            specialization = "Counselling, Depression, Stress",
            experienceYears = 5,
            registrationNumber = "RCI-2019-3312",
            bio = "Mindfulness-based cognitive therapy and holistic stress reduction strategies.",
            rating = 4.8f,
            reviewCount = 38,
            verificationStatus = "VERIFIED",
            isOnline = true
        ),
        UserEntity(
            id = "prof_rohan_mehta",
            fullName = "Dr. Rohan Mehta",
            email = "rohan.mehta@neurova.demo",
            phone = "+91 98200 99001",
            role = "PSYCHOLOGIST",
            qualification = "PhD Clinical Psychology",
            specialization = "Anxiety, Depression, Trauma",
            experienceYears = 6,
            registrationNumber = "RCI-2018-7714",
            bio = "Evidence-driven behavioural techniques for emotional resilience.",
            rating = 4.7f,
            reviewCount = 55,
            verificationStatus = "VERIFIED",
            isOnline = false
        ),
        UserEntity(
            id = "prof_aastha_rao",
            fullName = "Dr. Aastha Rao",
            email = "aastha.rao@neurova.demo",
            phone = "+91 98200 55667",
            role = "PSYCHOLOGIST",
            qualification = "MSc, PhD Clinical Psychology",
            specialization = "Anxiety, Stress Management, Relationships",
            experienceYears = 6,
            registrationNumber = "RCI-2018-9122",
            bio = "Specializing in young adult wellbeing and life adjustment transitions.",
            rating = 4.9f,
            reviewCount = 120,
            verificationStatus = "VERIFIED",
            isOnline = true
        ),
        UserEntity(
            id = "prof_pending_vikram",
            fullName = "Vikram Sengupta",
            email = "vikram.s@neurova.demo",
            phone = "+91 98200 12345",
            role = "COUNSELLOR",
            qualification = "M.Sc Counselling Psychology",
            specialization = "Workplace Stress, Burnout",
            experienceYears = 3,
            registrationNumber = "AP-2023-8891",
            bio = "Applying cognitive tools for professional work-life integration.",
            rating = 4.6f,
            reviewCount = 14,
            verificationStatus = "PENDING",
            isOnline = false
        )
    )

    val demoAdmin = UserEntity(
        id = "admin_root",
        fullName = "Neurova Administrator",
        email = "admin@neurova.demo",
        phone = "+91 99999 00000",
        role = "ADMIN",
        age = 35,
        gender = "Other",
        occupation = "Platform Director",
        location = "System Operations",
        isActive = true
    )

    val demoPatients = listOf(
        UserEntity("user_sneha", "Sneha Kapoor", "sneha@neurova.demo", "+91 98111 00001", "PATIENT", 19, "Female", "Student", "Mumbai", isActive = true),
        UserEntity("user_aarav", "Aarav Mehta", "aarav@neurova.demo", "+91 98111 00002", "PATIENT", 21, "Male", "Engineering Student", "Pune", isActive = true),
        UserEntity("user_rohan_d", "Rohan Desai", "rohan.d@neurova.demo", "+91 98111 00003", "PATIENT", 25, "Male", "Software Engineer", "Bengaluru", isActive = true),
        UserEntity("user_ananya_s", "Ananya Shah", "ananya.s@neurova.demo", "+91 98111 00004", "PATIENT", 21, "Female", "Design Student", "Mumbai", isActive = true),
        UserEntity("user_pooja", "Pooja Kulkarni", "pooja@neurova.demo", "+91 98111 00005", "PATIENT", 28, "Female", "Marketing Manager", "Mumbai", isActive = true),
        UserEntity("user_vihaan", "Vihaan Shah", "vihaan@neurova.demo", "+91 98111 00006", "PATIENT", 17, "Male", "High School Student", "Ahmedabad", isActive = true),
        UserEntity("user_neha_t", "Neha Thomas", "neha.t@neurova.demo", "+91 98111 00007", "PATIENT", 24, "Female", "Architect", "Kochi", isActive = true),
        UserEntity("user_karan", "Karan Joshi", "karan@neurova.demo", "+91 98111 00008", "PATIENT", 26, "Male", "Data Analyst", "Delhi", isActive = true),
        UserEntity("user_tania", "Tania D'Souza", "tania@neurova.demo", "+91 98111 00009", "PATIENT", 19, "Female", "Student", "Goa", isActive = true)
    )

    val demoAssessmentResults = listOf(
        AssessmentResultEntity(
            id = "res_1",
            userId = "user_sarah",
            assessmentCode = "PHQ-9",
            score = 8,
            severityLevel = "Mild",
            interpretation = "Your score suggests mild depressive symptoms. It's a good time to focus on self-care, healthy routines, and support systems.",
            previousScoreDifference = -3,
            completedAt = System.currentTimeMillis() - 86400000L * 2,
            dateDisplay = "12 Feb 2025"
        ),
        AssessmentResultEntity(
            id = "res_2",
            userId = "user_sarah",
            assessmentCode = "GAD-7",
            score = 11,
            severityLevel = "Moderate",
            interpretation = "Your score suggests moderate anxiety symptoms. Consider relaxation techniques, mindfulness, and seeking support if needed.",
            previousScoreDifference = 2,
            completedAt = System.currentTimeMillis() - 86400000L * 2,
            dateDisplay = "12 Feb 2025"
        ),
        AssessmentResultEntity(
            id = "res_3",
            userId = "user_sarah",
            assessmentCode = "PCL-5",
            score = 16,
            severityLevel = "Moderate",
            interpretation = "Your perceived stress level is moderate. Practicing deep breathing and boundary-setting can help.",
            previousScoreDifference = 0,
            completedAt = System.currentTimeMillis() - 86400000L * 3,
            dateDisplay = "10 Feb 2025"
        ),
        AssessmentResultEntity(
            id = "res_4",
            userId = "user_sarah",
            assessmentCode = "ISI",
            score = 12,
            severityLevel = "Moderate",
            interpretation = "Subthreshold insomnia. Slight sleep difficulties noted; optimizing sleep hygiene is encouraged.",
            previousScoreDifference = -1,
            completedAt = System.currentTimeMillis() - 86400000L * 4,
            dateDisplay = "08 Feb 2025"
        ),
        AssessmentResultEntity(
            id = "res_sneha_phq",
            userId = "user_sneha",
            assessmentCode = "PHQ-9",
            score = 14,
            severityLevel = "Moderate",
            interpretation = "Moderate depressive symptoms reported.",
            previousScoreDifference = -2,
            completedAt = System.currentTimeMillis() - 86400000L * 5,
            dateDisplay = "12 Jun 2025"
        ),
        AssessmentResultEntity(
            id = "res_sneha_gad",
            userId = "user_sneha",
            assessmentCode = "GAD-7",
            score = 8,
            severityLevel = "Mild",
            interpretation = "Mild anxiety symptoms reported.",
            previousScoreDifference = -4,
            completedAt = System.currentTimeMillis() - 86400000L * 5,
            dateDisplay = "12 Jun 2025"
        )
    )

    val demoMoods = listOf(
        MoodEntity("m1", "user_sarah", "2025-02-12", "GOOD", "Feeling productive and calm overall.", System.currentTimeMillis()),
        MoodEntity("m2", "user_sarah", "2025-02-11", "OKAY", "A bit tired from classes.", System.currentTimeMillis() - 86400000L),
        MoodEntity("m3", "user_sarah", "2025-02-10", "LOW", "Felt overwhelmed by upcoming tests.", System.currentTimeMillis() - 86400000L * 2),
        MoodEntity("m4", "user_sarah", "2025-02-09", "GOOD", "Enjoyed evening walk in park.", System.currentTimeMillis() - 86400000L * 3),
        MoodEntity("m5", "user_sarah", "2025-02-08", "GREAT", "Had coffee with close friends.", System.currentTimeMillis() - 86400000L * 4),
        MoodEntity("m6", "user_sarah", "2025-02-07", "OKAY", "Busy day at library.", System.currentTimeMillis() - 86400000L * 5),
        MoodEntity("m7", "user_sarah", "2025-02-06", "GOOD", "Completed project submission.", System.currentTimeMillis() - 86400000L * 6)
    )

    val demoSleep = listOf(
        SleepEntity("s1", "user_sarah", "2025-02-12", "Wed", 7.33f, "11:15 PM", "6:35 AM", "Good end", System.currentTimeMillis()),
        SleepEntity("s2", "user_sarah", "2025-02-11", "Tue", 6.8f, "11:30 PM", "6:20 AM", "Fair", System.currentTimeMillis() - 86400000L),
        SleepEntity("s3", "user_sarah", "2025-02-10", "Mon", 8.0f, "10:45 PM", "6:45 AM", "Restful", System.currentTimeMillis() - 86400000L * 2),
        SleepEntity("s4", "user_sarah", "2025-02-09", "Sun", 7.5f, "11:00 PM", "6:30 AM", "Good", System.currentTimeMillis() - 86400000L * 3),
        SleepEntity("s5", "user_sarah", "2025-02-08", "Sat", 8.2f, "11:45 PM", "8:00 AM", "Deep", System.currentTimeMillis() - 86400000L * 4),
        SleepEntity("s6", "user_sarah", "2025-02-07", "Fri", 6.2f, "12:15 AM", "6:30 AM", "Light", System.currentTimeMillis() - 86400000L * 5),
        SleepEntity("s7", "user_sarah", "2025-02-06", "Thu", 7.0f, "11:30 PM", "6:30 AM", "Good", System.currentTimeMillis() - 86400000L * 6)
    )

    val demoAppointments = listOf(
        AppointmentEntity(
            id = "apt_1",
            userId = "user_sarah",
            userName = "Sarah",
            professionalId = "prof_ananya_rao",
            professionalName = "Dr. Ananya Rao",
            professionalTitle = "Clinical Psychologist",
            dateString = "Fri, 14 Feb 2025",
            timeSlot = "01:00 PM - 01:50 PM",
            type = "ONLINE",
            status = "UPCOMING",
            notes = "Follow-up session to discuss progress and coping strategies.",
            meetLink = "https://meet.neurova.app/session-842"
        ),
        AppointmentEntity(
            id = "apt_doc_1",
            userId = "user_sneha",
            userName = "Sneha Kapoor",
            professionalId = "prof_ananya_rao",
            professionalName = "Dr. Ananya Rao",
            professionalTitle = "Clinical Psychologist",
            dateString = "Today",
            timeSlot = "09:00 AM - 09:50 AM",
            type = "ONLINE",
            status = "UPCOMING",
            notes = "Follow-up • Anxiety and exam pressure management.",
            meetLink = "https://meet.neurova.app/session-sneha"
        ),
        AppointmentEntity(
            id = "apt_doc_2",
            userId = "user_rohan_d",
            userName = "Rohan Desai",
            professionalId = "prof_ananya_rao",
            professionalName = "Dr. Ananya Rao",
            professionalTitle = "Clinical Psychologist",
            dateString = "Today",
            timeSlot = "10:30 AM - 11:20 AM",
            type = "IN_PERSON",
            status = "UPCOMING",
            notes = "Initial Consultation • Assessment review.",
            meetLink = ""
        ),
        AppointmentEntity(
            id = "apt_doc_3",
            userId = "user_ananya_s",
            userName = "Ananya Shah",
            professionalId = "prof_ananya_rao",
            professionalName = "Dr. Ananya Rao",
            professionalTitle = "Clinical Psychologist",
            dateString = "Today",
            timeSlot = "12:00 PM - 12:50 PM",
            type = "ONLINE",
            status = "UPCOMING",
            notes = "Therapy Session • Sleep routine & cognitive restructuring.",
            meetLink = "https://meet.neurova.app/session-ananya"
        ),
        AppointmentEntity(
            id = "apt_counsellor_1",
            userId = "user_aarav",
            userName = "Aarav Mehta",
            professionalId = "prof_priya_sharma",
            professionalName = "Priya Sharma",
            professionalTitle = "Counsellor",
            dateString = "Today",
            timeSlot = "09:00 AM - 09:50 AM",
            type = "ONLINE",
            status = "UPCOMING",
            notes = "Counselling Session • Academic stress & career clarity.",
            meetLink = "https://meet.neurova.app/session-aarav"
        ),
        AppointmentEntity(
            id = "apt_counsellor_2",
            userId = "user_tania",
            userName = "Tania D'Souza",
            professionalId = "prof_priya_sharma",
            professionalName = "Priya Sharma",
            professionalTitle = "Counsellor",
            dateString = "Today",
            timeSlot = "10:00 AM - 10:50 AM",
            type = "IN_PERSON",
            status = "UPCOMING",
            notes = "Follow-up Session • Peer relationship dynamics.",
            meetLink = ""
        )
    )

    val demoConversations = listOf(
        ConversationEntity(
            id = "conv_sarah_ananya",
            userId = "user_sarah",
            userName = "Sarah",
            professionalId = "prof_ananya_rao",
            professionalName = "Dr. Ananya Rao",
            professionalTitle = "Clinical Psychologist",
            lastMessage = "I understand. We can definitely talk about some effective strategies.",
            timestampFormatted = "10:06 AM",
            unreadCount = 1
        ),
        ConversationEntity(
            id = "conv_sneha_ananya",
            userId = "user_sneha",
            userName = "Sneha Kapoor",
            professionalId = "prof_ananya_rao",
            professionalName = "Dr. Ananya Rao",
            professionalTitle = "Clinical Psychologist",
            lastMessage = "Thank you for sharing this. I've reviewed your sleep log.",
            timestampFormatted = "10:37 AM",
            unreadCount = 0
        ),
        ConversationEntity(
            id = "conv_aarav_priya",
            userId = "user_aarav",
            userName = "Aarav Mehta",
            professionalId = "prof_priya_sharma",
            professionalName = "Priya Sharma",
            professionalTitle = "Counsellor",
            lastMessage = "Thank you! That really helps.",
            timestampFormatted = "10:24 AM",
            unreadCount = 1
        ),
        ConversationEntity(
            id = "conv_tania_priya",
            userId = "user_tania",
            userName = "Tania D'Souza",
            professionalId = "prof_priya_sharma",
            professionalName = "Priya Sharma",
            professionalTitle = "Counsellor",
            lastMessage = "Can we reschedule tomorrow's session to 3 PM?",
            timestampFormatted = "Yesterday",
            unreadCount = 0
        )
    )

    val demoMessages = listOf(
        MessageEntity(
            id = "msg_1",
            conversationId = "conv_sarah_ananya",
            senderId = "prof_ananya_rao",
            senderName = "Dr. Ananya Rao",
            text = "Hi! Good morning! How have you been feeling since our last session? Is there anything specific you'd like to discuss today?",
            timestamp = System.currentTimeMillis() - 1000 * 60 * 30,
            timeFormatted = "10:02 AM",
            isFromMe = false
        ),
        MessageEntity(
            id = "msg_2",
            conversationId = "conv_sarah_ananya",
            senderId = "user_sarah",
            senderName = "Sarah",
            text = "I've been a bit anxious lately, especially with exams. I wanted to talk about some techniques to manage it.",
            timestamp = System.currentTimeMillis() - 1000 * 60 * 25,
            timeFormatted = "10:04 AM",
            isFromMe = true
        ),
        MessageEntity(
            id = "msg_3",
            conversationId = "conv_sarah_ananya",
            senderId = "prof_ananya_rao",
            senderName = "Dr. Ananya Rao",
            text = "I understand. We can definitely talk about some effective strategies. Let's start with what's been triggering your anxiety recently. 😊",
            timestamp = System.currentTimeMillis() - 1000 * 60 * 20,
            timeFormatted = "10:06 AM",
            isFromMe = false
        ),
        MessageEntity(
            id = "msg_sneha_1",
            conversationId = "conv_sneha_ananya",
            senderId = "user_sneha",
            senderName = "Sneha Kapoor",
            text = "Hi Doctor! I've been feeling a bit better. Sleep is still irregular but I've started the breathing exercises.",
            timestamp = System.currentTimeMillis() - 1000 * 60 * 45,
            timeFormatted = "10:18 AM",
            isFromMe = false
        ),
        MessageEntity(
            id = "msg_sneha_2",
            conversationId = "conv_sneha_ananya",
            senderId = "prof_ananya_rao",
            senderName = "Dr. Ananya Rao",
            text = "That's great to hear! Keep practicing the breathing exercises. Let me know if you notice any triggers.",
            timestamp = System.currentTimeMillis() - 1000 * 60 * 35,
            timeFormatted = "10:20 AM",
            isFromMe = true
        ),
        MessageEntity(
            id = "msg_sneha_3",
            conversationId = "conv_sneha_ananya",
            senderId = "user_sneha",
            senderName = "Sneha Kapoor",
            text = "Sure. Also, I've been feeling anxious about my upcoming exams. Sharing my sleep log for this week.",
            timestamp = System.currentTimeMillis() - 1000 * 60 * 20,
            timeFormatted = "10:24 AM",
            isFromMe = false,
            attachmentName = "Sleep_Log_June.pdf",
            attachmentSize = "1.2 MB • PDF"
        ),
        MessageEntity(
            id = "msg_sneha_4",
            conversationId = "conv_sneha_ananya",
            senderId = "prof_ananya_rao",
            senderName = "Dr. Ananya Rao",
            text = "Thank you for sharing this. I've reviewed it and we'll discuss it in detail in our next session. Meanwhile, try the relaxation audio I'm sharing below.",
            timestamp = System.currentTimeMillis() - 1000 * 60 * 10,
            timeFormatted = "10:27 AM",
            isFromMe = true
        )
    )

    val demoSessionNotes = listOf(
        SessionNoteEntity(
            id = "note_sneha_1",
            patientId = "user_sneha",
            patientName = "Sneha Kapoor",
            patientAge = 19,
            professionalId = "prof_ananya_rao",
            dateDisplay = "12 Jun 2025",
            timeDisplay = "10:00 AM - 10:50 AM",
            type = "Online",
            subjective = "Reports feeling overwhelmed due to upcoming exams. Sleep has been irregular. Mentions persistent worry and occasional panic episodes. Feels more anxious in social situations.",
            objective = "Well-groomed, cooperative.\nMood: Anxious\nAffect: Congruent\nSpeech: Normal\nBehaviour: Engaged, insightful",
            assessment = "Generalized Anxiety Symptoms (F41.1)\nAcademic stress\nModerate severity",
            plan = "• Continue CBT techniques\n• Breathing exercises\n• Sleep hygiene\n• Review after 2 weeks",
            keyThemesJson = "[\"Academic Stress\", \"Overthinking\", \"Sleep Issues\", \"Self-Confidence\"]",
            isDraft = false
        ),
        SessionNoteEntity(
            id = "note_aarav_1",
            patientId = "user_aarav",
            patientName = "Aarav Mehta",
            patientAge = 21,
            professionalId = "prof_priya_sharma",
            dateDisplay = "12 Jun 2025",
            timeDisplay = "09:00 AM | Online",
            type = "Online",
            subjective = "Feeling overwhelmed with upcoming exams. Difficulty sleeping. Expressed self-doubt about future.",
            objective = "Appeared anxious but cooperative. Good insight into stress triggers. Engaged in discussion. Speech and behaviour normal.",
            assessment = "Situational Academic Anxiety, Mild sleep disruption.",
            plan = "• Introduce stress management techniques\n• Breathing exercises\n• Journaling practice\n• Follow-up in 2 weeks",
            keyThemesJson = "[\"Academic Stress\", \"Overthinking\", \"Sleep Issues\", \"Self-Confidence\"]",
            isDraft = false
        )
    )

    val demoSupportPlans = listOf(
        SupportPlanEntity(
            id = "plan_sneha",
            patientId = "user_sneha",
            patientName = "Sneha Kapoor",
            goalsJson = "[{\"id\":\"g1\",\"title\":\"Manage academic stress\",\"isCompleted\":true},{\"id\":\"g2\",\"title\":\"Reduce anxiety in social situations\",\"isCompleted\":true},{\"id\":\"g3\",\"title\":\"Improve sleep quality\",\"isCompleted\":true},{\"id\":\"g4\",\"title\":\"Build self-confidence\",\"isCompleted\":false}]",
            interventionsJson = "[{\"id\":\"i1\",\"title\":\"CBT (Thought restructuring)\",\"isCompleted\":true},{\"id\":\"i2\",\"title\":\"Mindfulness & relaxation techniques\",\"isCompleted\":true},{\"id\":\"i3\",\"title\":\"Journaling\",\"isCompleted\":true},{\"id\":\"i4\",\"title\":\"Exposure to social situations\",\"isCompleted\":false}]",
            nextReviewDate = "26 Jan 2025",
            additionalNotes = "Patient shows strong responsiveness to cognitive reframing drills."
        ),
        SupportPlanEntity(
            id = "plan_aarav",
            patientId = "user_aarav",
            patientName = "Aarav Mehta",
            goalsJson = "[{\"id\":\"g1\",\"title\":\"Manage academic stress\",\"isCompleted\":true},{\"id\":\"g2\",\"title\":\"Improve sleep quality\",\"isCompleted\":true},{\"id\":\"g3\",\"title\":\"Build self-confidence\",\"isCompleted\":true},{\"id\":\"g4\",\"title\":\"Explore career interests\",\"isCompleted\":false}]",
            interventionsJson = "[{\"id\":\"i1\",\"title\":\"Mindfulness & breathing exercises\",\"isCompleted\":true},{\"id\":\"i2\",\"title\":\"Time management techniques\",\"isCompleted\":true},{\"id\":\"i3\",\"title\":\"Journaling\",\"isCompleted\":true},{\"id\":\"i4\",\"title\":\"Positive self-talk exercises\",\"isCompleted\":false}]",
            nextReviewDate = "26 Jun 2025",
            additionalNotes = "Encouraged setting designated worry-free study hours."
        )
    )

    val demoReports = listOf(
        ReportEntity(
            id = "rep_1",
            patientId = "user_sarah",
            patientName = "Sarah",
            title = "Personality Assessment",
            dateDisplay = "12 Feb 2025",
            summary = "Comprehensive profile indicating balanced conscientiousness, high empathy, and emerging emotional resilience.",
            tagsJson = "[\"Validated\", \"Confidential\"]"
        ),
        ReportEntity(
            id = "rep_2",
            patientId = "user_sarah",
            patientName = "Sarah",
            title = "Emotional Wellbeing",
            dateDisplay = "5 Feb 2025",
            summary = "Summary of monthly check-in patterns, showing mood stabilization and decreased acute worry spikes.",
            tagsJson = "[\"Wellbeing\", \"Monthly\"]"
        ),
        ReportEntity(
            id = "rep_3",
            patientId = "user_sarah",
            patientName = "Sarah",
            title = "Progress Summary",
            dateDisplay = "20 Jan 2025",
            summary = "Initial clinical baseline tracking 8-week improvement across PHQ-9 (-10 pts) and GAD-7 measures.",
            tagsJson = "[\"Progress\", \"Baseline\"]"
        )
    )

    val demoNotifications = listOf(
        NotificationEntity("n1", "user_sarah", "Assessment Results Ready", "Your GAD-7 screening report has been generated. Tap to view.", "10m ago", false),
        NotificationEntity("n2", "user_sarah", "Appointment Confirmed", "Session with Dr. Ananya Rao confirmed for Fri, 14 Feb at 01:00 PM.", "2h ago", false),
        NotificationEntity("n3", "user_sarah", "New Message", "Dr. Ananya Rao: I understand. We can definitely talk about...", "1d ago", true),
        NotificationEntity("n4", "user_sarah", "Daily Wellbeing Check-in", "Take 30 seconds to log how you are feeling today.", "Yesterday", true)
    )

    val demoResources = listOf(
        ResourceItem("r1", "Managing Academic Stress", ResourceCategory.STRESS, "PDF", "5 min read", "Evidence-based strategies for exam anxiety and scheduling."),
        ResourceItem("r2", "Breathing Techniques", ResourceCategory.ANXIETY, "Video", "8 min", "Guided box breathing and 4-7-8 relaxation exercises."),
        ResourceItem("r3", "Journaling for Mental Clarity", ResourceCategory.SELF_CARE, "PDF", "Worksheet", "Prompts to process racing thoughts and emotional triggers."),
        ResourceItem("r4", "Building Self-Confidence", ResourceCategory.SELF_CARE, "Video", "6 min", "Cognitive techniques for overcoming imposter syndrome."),
        ResourceItem("r5", "Healthy Sleep Habits", ResourceCategory.SLEEP, "PDF", "4 min read", "Sleep hygiene rituals and stimulus control principles."),
        ResourceItem("r6", "Positive Mindset Activities", ResourceCategory.MINDFULNESS, "Worksheet", "Worksheet", "Reframing cognitive distortions into balanced perspectives.")
    )
}
