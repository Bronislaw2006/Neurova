package com.neurova.domain.model

enum class AssessmentType(
    val code: String,
    val title: String,
    val subtitle: String,
    val description: String,
    val questionCount: Int,
    val estimatedMinutes: Int,
    val maxScore: Int,
    val category: AssessmentCategory
) {
    PHQ_9(
        code = "PHQ-9",
        title = "Depression (PHQ-9)",
        subtitle = "Screen for symptoms of depression in the last 2 weeks.",
        description = "Helps understand your mood, emotional wellbeing and everyday experiences through 9 questions in a structured format.",
        questionCount = 9,
        estimatedMinutes = 5,
        maxScore = 27,
        category = AssessmentCategory.MOOD
    ),
    GAD_7(
        code = "GAD-7",
        title = "Anxiety (GAD-7)",
        subtitle = "Screen for symptoms of anxiety in the last 2 weeks.",
        description = "A standard 7-item screening tool for general anxiety symptoms and frequency over the past two weeks.",
        questionCount = 7,
        estimatedMinutes = 3,
        maxScore = 21,
        category = AssessmentCategory.ANXIETY
    ),
    PCL_5(
        code = "PCL-5",
        title = "Perceived Stress Scale (PCL-5)",
        subtitle = "Measure your perceived stress levels in everyday life.",
        description = "Assesses subjective experience of life situations being unpredictable, uncontrollable, or overwhelming.",
        questionCount = 10,
        estimatedMinutes = 5,
        maxScore = 40,
        category = AssessmentCategory.STRESS
    ),
    ISI(
        code = "ISI",
        title = "Insomnia Severity Index (ISI)",
        subtitle = "Assess the severity of your sleep problems.",
        description = "A validated brief instrument evaluating nature, severity, and impact of insomnia symptoms.",
        questionCount = 7,
        estimatedMinutes = 5,
        maxScore = 28,
        category = AssessmentCategory.SLEEP
    ),
    PERSONALITY(
        code = "PERSONALITY",
        title = "Personality & Self-Definition",
        subtitle = "Explore your personality and self-perception.",
        description = "Explore personality traits, strengths, self-concept, and cognitive tendencies for self-awareness.",
        questionCount = 10,
        estimatedMinutes = 10,
        maxScore = 50,
        category = AssessmentCategory.ALL
    )
}

enum class AssessmentCategory(val displayName: String) {
    ALL("All Tests"),
    ANXIETY("Anxiety"),
    MOOD("Mood"),
    STRESS("Stress"),
    SLEEP("Sleep")
}

data class QuestionOption(
    val score: Int,
    val label: String
)

data class AssessmentQuestion(
    val id: Int,
    val assessmentType: AssessmentType,
    val questionNumber: Int,
    val text: String,
    val instruction: String = "Think about how you've felt over the last two weeks, including today.",
    val options: List<QuestionOption>
)

data class AssessmentResult(
    val id: String,
    val userId: String,
    val assessmentType: AssessmentType,
    val score: Int,
    val severityLevel: String, // e.g. "Mild", "Moderate", "Severe"
    val interpretation: String,
    val previousScoreDifference: Int? = null,
    val completedAt: Long = System.currentTimeMillis(),
    val dateDisplay: String = "12 Feb 2025"
)
