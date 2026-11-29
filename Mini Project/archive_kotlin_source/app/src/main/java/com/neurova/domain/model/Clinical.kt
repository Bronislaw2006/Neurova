package com.neurova.domain.model

data class SessionNote(
    val id: String,
    val patientId: String,
    val patientName: String,
    val patientAge: Int = 19,
    val professionalId: String,
    val dateDisplay: String = "12 Jun 2025",
    val timeDisplay: String = "10:00 AM - 10:50 AM",
    val type: String = "Online",
    val subjective: String = "Reports feeling overwhelmed due to upcoming exams. Sleep has been irregular. Mentions persistent worry and occasional panic episodes. Feels more anxious in social situations.",
    val objective: String = "Well-groomed, cooperative. Mood: Anxious. Affect: Congruent. Speech: Normal. Behaviour: Engaged, insightful.",
    val assessment: String = "Generalized Anxiety Symptoms (F41.1). Academic stress. Moderate severity.",
    val plan: String = "• Continue CBT techniques\n• Breathing exercises\n• Sleep hygiene\n• Review after 2 weeks",
    val keyThemes: List<String> = listOf("Academic Stress", "Overthinking", "Sleep Issues", "Self-Confidence"),
    val isDraft: Boolean = false
)

data class GoalItem(
    val id: String,
    val title: String,
    val isCompleted: Boolean = false
)

data class InterventionItem(
    val id: String,
    val title: String,
    val isCompleted: Boolean = false
)

data class SupportPlan(
    val id: String,
    val patientId: String,
    val patientName: String,
    val goals: List<GoalItem>,
    val interventions: List<InterventionItem>,
    val nextReviewDate: String = "26 Jun 2025",
    val additionalNotes: String = "Patient shows good engagement with breathing and sleep routine."
)

enum class ResourceCategory(val label: String) {
    STRESS("Stress"),
    ANXIETY("Anxiety"),
    SELF_CARE("Self-Care"),
    SLEEP("Sleep"),
    MINDFULNESS("Mindfulness")
}

data class ResourceItem(
    val id: String,
    val title: String,
    val category: ResourceCategory,
    val type: String, // "PDF", "Video", "Worksheet", "Article"
    val durationText: String, // "5 min read", "8 min", "Worksheet"
    val description: String = "Evidence-based wellness resource for mindfulness and calm.",
    val isForClients: Boolean = true
)

data class ClinicalReport(
    val id: String,
    val patientId: String,
    val patientName: String,
    val title: String,
    val dateDisplay: String,
    val summary: String,
    val tags: List<String> = listOf("Validated", "Confidential")
)

data class InAppNotification(
    val id: String,
    val userId: String,
    val title: String,
    val message: String,
    val timeFormatted: String,
    val isRead: Boolean = false
)
