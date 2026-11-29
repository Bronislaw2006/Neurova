package com.neurova.data.local

import com.neurova.domain.model.AssessmentQuestion
import com.neurova.domain.model.AssessmentType
import com.neurova.domain.model.QuestionOption

/**
 * Standard Clinical Question Bank & Scoring Engine
 *
 * PHQ-9 (Patient Health Questionnaire-9) - Spitzer, Kroenke, Williams (1999)
 * GAD-7 (Generalised Anxiety Disorder-7) - Spitzer, Kroenke, Williams, Löwe (2006)
 * PCL-5 / Perceived Stress Scale - Cohen, Kamarck, Mermelstein (1983)
 * ISI (Insomnia Severity Index) - Bastien, Vallières, Morin (2001)
 *
 * Note: Assessment results are screening indicators only and NOT clinical diagnoses.
 */
object QuestionBank {

    private val standardFourOptions = listOf(
        QuestionOption(0, "Not at all"),
        QuestionOption(1, "Several days"),
        QuestionOption(2, "More than half the days"),
        QuestionOption(3, "Nearly every day")
    )

    private val stressOptions = listOf(
        QuestionOption(0, "Never"),
        QuestionOption(1, "Almost never"),
        QuestionOption(2, "Sometimes"),
        QuestionOption(3, "Fairly often"),
        QuestionOption(4, "Very often")
    )

    private val sleepOptions = listOf(
        QuestionOption(0, "None"),
        QuestionOption(1, "Mild"),
        QuestionOption(2, "Moderate"),
        QuestionOption(3, "Severe"),
        QuestionOption(4, "Very severe")
    )

    private val personalityOptions = listOf(
        QuestionOption(1, "Strongly Disagree"),
        QuestionOption(2, "Disagree"),
        QuestionOption(3, "Neutral"),
        QuestionOption(4, "Agree"),
        QuestionOption(5, "Strongly Agree")
    )

    val phq9Questions = listOf(
        AssessmentQuestion(
            id = 1,
            assessmentType = AssessmentType.PHQ_9,
            questionNumber = 1,
            text = "Little interest or pleasure in doing things?",
            instruction = "Think about how you've felt over the last two weeks, including today.",
            options = standardFourOptions
        ),
        AssessmentQuestion(
            id = 2,
            assessmentType = AssessmentType.PHQ_9,
            questionNumber = 2,
            text = "Feeling down, depressed, or hopeless?",
            instruction = "Think about how you've felt over the last two weeks, including today.",
            options = standardFourOptions
        ),
        AssessmentQuestion(
            id = 3,
            assessmentType = AssessmentType.PHQ_9,
            questionNumber = 3,
            text = "Trouble falling or staying asleep, or sleeping too much?",
            instruction = "Think about how you've felt over the last two weeks, including today.",
            options = standardFourOptions
        ),
        AssessmentQuestion(
            id = 4,
            assessmentType = AssessmentType.PHQ_9,
            questionNumber = 4,
            text = "Feeling tired or having little energy?",
            instruction = "Think about how you've felt over the last two weeks, including today.",
            options = standardFourOptions
        ),
        AssessmentQuestion(
            id = 5,
            assessmentType = AssessmentType.PHQ_9,
            questionNumber = 5,
            text = "Poor appetite or overeating?",
            instruction = "Think about how you've felt over the last two weeks, including today.",
            options = standardFourOptions
        ),
        AssessmentQuestion(
            id = 6,
            assessmentType = AssessmentType.PHQ_9,
            questionNumber = 6,
            text = "Feeling bad about yourself — or that you are a failure or have let yourself or your family down?",
            instruction = "Think about how you've felt over the last two weeks, including today.",
            options = standardFourOptions
        ),
        AssessmentQuestion(
            id = 7,
            assessmentType = AssessmentType.PHQ_9,
            questionNumber = 7,
            text = "Trouble concentrating on things, such as reading or watching television?",
            instruction = "Think about how you've felt over the last two weeks, including today.",
            options = standardFourOptions
        ),
        AssessmentQuestion(
            id = 8,
            assessmentType = AssessmentType.PHQ_9,
            questionNumber = 8,
            text = "Moving or speaking slowly, or being fidgety and restless?",
            instruction = "Think about how you've felt over the last two weeks, including today.",
            options = standardFourOptions
        ),
        AssessmentQuestion(
            id = 9,
            assessmentType = AssessmentType.PHQ_9,
            questionNumber = 9,
            text = "Thoughts that you would be better off dead, or of hurting yourself?",
            instruction = "Think about how you've felt over the last two weeks, including today.",
            options = standardFourOptions
        )
    )

    val gad7Questions = listOf(
        AssessmentQuestion(
            id = 101,
            assessmentType = AssessmentType.GAD_7,
            questionNumber = 1,
            text = "Feeling nervous, anxious or on edge?",
            instruction = "Think about how you've felt over the last two weeks, including today.",
            options = standardFourOptions
        ),
        AssessmentQuestion(
            id = 102,
            assessmentType = AssessmentType.GAD_7,
            questionNumber = 2,
            text = "Not being able to stop or control worrying?",
            instruction = "Think about how you've felt over the last two weeks, including today.",
            options = standardFourOptions
        ),
        AssessmentQuestion(
            id = 103,
            assessmentType = AssessmentType.GAD_7,
            questionNumber = 3,
            text = "Worrying too much about different things?",
            instruction = "Think about how you've felt over the last two weeks, including today.",
            options = standardFourOptions
        ),
        AssessmentQuestion(
            id = 104,
            assessmentType = AssessmentType.GAD_7,
            questionNumber = 4,
            text = "Trouble relaxing?",
            instruction = "Think about how you've felt over the last two weeks, including today.",
            options = standardFourOptions
        ),
        AssessmentQuestion(
            id = 105,
            assessmentType = AssessmentType.GAD_7,
            questionNumber = 5,
            text = "Being so restless that it is hard to sit still?",
            instruction = "Think about how you've felt over the last two weeks, including today.",
            options = standardFourOptions
        ),
        AssessmentQuestion(
            id = 106,
            assessmentType = AssessmentType.GAD_7,
            questionNumber = 6,
            text = "Becoming easily annoyed or irritable?",
            instruction = "Think about how you've felt over the last two weeks, including today.",
            options = standardFourOptions
        ),
        AssessmentQuestion(
            id = 107,
            assessmentType = AssessmentType.GAD_7,
            questionNumber = 7,
            text = "Feeling afraid as if something awful might happen?",
            instruction = "Think about how you've felt over the last two weeks, including today.",
            options = standardFourOptions
        )
    )

    val pcl5Questions = listOf(
        AssessmentQuestion(201, AssessmentType.PCL_5, 1, "Been upset because of something that happened unexpectedly?", "In the last month...", stressOptions),
        AssessmentQuestion(202, AssessmentType.PCL_5, 2, "Felt unable to control the important things in your life?", "In the last month...", stressOptions),
        AssessmentQuestion(203, AssessmentType.PCL_5, 3, "Felt nervous and stressed?", "In the last month...", stressOptions),
        AssessmentQuestion(204, AssessmentType.PCL_5, 4, "Felt confident about your ability to handle personal problems?", "In the last month...", stressOptions),
        AssessmentQuestion(205, AssessmentType.PCL_5, 5, "Felt that things were going your way?", "In the last month...", stressOptions),
        AssessmentQuestion(206, AssessmentType.PCL_5, 6, "Found that you could not cope with all the things you had to do?", "In the last month...", stressOptions),
        AssessmentQuestion(207, AssessmentType.PCL_5, 7, "Been able to control irritations in your life?", "In the last month...", stressOptions),
        AssessmentQuestion(208, AssessmentType.PCL_5, 8, "Felt that you were on top of things?", "In the last month...", stressOptions),
        AssessmentQuestion(209, AssessmentType.PCL_5, 9, "Been angered because of things outside your control?", "In the last month...", stressOptions),
        AssessmentQuestion(210, AssessmentType.PCL_5, 10, "Felt difficulties were piling up so high you could not overcome them?", "In the last month...", stressOptions)
    )

    val isiQuestions = listOf(
        AssessmentQuestion(301, AssessmentType.ISI, 1, "Difficulty falling asleep?", "Rate current severity of sleep problem:", sleepOptions),
        AssessmentQuestion(302, AssessmentType.ISI, 2, "Difficulty staying asleep?", "Rate current severity of sleep problem:", sleepOptions),
        AssessmentQuestion(303, AssessmentType.ISI, 3, "Problems waking up too early?", "Rate current severity of sleep problem:", sleepOptions),
        AssessmentQuestion(304, AssessmentType.ISI, 4, "How satisfied/dissatisfied are you with your current sleep pattern?", "Rate your satisfaction:", sleepOptions),
        AssessmentQuestion(305, AssessmentType.ISI, 5, "How noticeable to others do you consider your sleep problem?", "Impact on daytime functioning:", sleepOptions),
        AssessmentQuestion(306, AssessmentType.ISI, 6, "How worried/distressed are you about your current sleep problem?", "Rate your distress:", sleepOptions),
        AssessmentQuestion(307, AssessmentType.ISI, 7, "To what extent does your sleep problem interfere with your daily functioning?", "Rate the interference:", sleepOptions)
    )

    val personalityQuestions = listOf(
        AssessmentQuestion(401, AssessmentType.PERSONALITY, 1, "I adapt easily to new situations and changes.", "Self-Reflection & Perception", personalityOptions),
        AssessmentQuestion(402, AssessmentType.PERSONALITY, 2, "I can maintain emotional calm during tense moments.", "Self-Reflection & Perception", personalityOptions),
        AssessmentQuestion(403, AssessmentType.PERSONALITY, 3, "I am open to exploring new perspectives and ideas.", "Self-Reflection & Perception", personalityOptions),
        AssessmentQuestion(404, AssessmentType.PERSONALITY, 4, "I set healthy personal boundaries with peers and work.", "Self-Reflection & Perception", personalityOptions),
        AssessmentQuestion(405, AssessmentType.PERSONALITY, 5, "I am compassionate toward myself when making mistakes.", "Self-Reflection & Perception", personalityOptions),
        AssessmentQuestion(406, AssessmentType.PERSONALITY, 6, "I enjoy working collaboratively in teams.", "Self-Reflection & Perception", personalityOptions),
        AssessmentQuestion(407, AssessmentType.PERSONALITY, 7, "I take proactive steps to solve difficulties.", "Self-Reflection & Perception", personalityOptions),
        AssessmentQuestion(408, AssessmentType.PERSONALITY, 8, "I regularly make time for personal reflection and hobbies.", "Self-Reflection & Perception", personalityOptions),
        AssessmentQuestion(409, AssessmentType.PERSONALITY, 9, "I feel comfortable communicating my emotional needs.", "Self-Reflection & Perception", personalityOptions),
        AssessmentQuestion(410, AssessmentType.PERSONALITY, 10, "I find meaning and purpose in my daily responsibilities.", "Self-Reflection & Perception", personalityOptions)
    )

    fun getQuestions(type: AssessmentType): List<AssessmentQuestion> {
        return when (type) {
            AssessmentType.PHQ_9 -> phq9Questions
            AssessmentType.GAD_7 -> gad7Questions
            AssessmentType.PCL_5 -> pcl5Questions
            AssessmentType.ISI -> isiQuestions
            AssessmentType.PERSONALITY -> personalityQuestions
        }
    }

    fun calculateInterpretation(type: AssessmentType, totalScore: Int): Pair<String, String> {
        return when (type) {
            AssessmentType.PHQ_9 -> {
                when (totalScore) {
                    in 0..4 -> "Minimal" to "Your score suggests minimal depressive symptoms. Continue maintaining healthy lifestyle habits and regular self-care."
                    in 5..9 -> "Mild" to "Your score suggests mild depressive symptoms. It's a good time to focus on self-care, healthy routines, and support systems."
                    in 10..14 -> "Moderate" to "Your score suggests moderate depressive symptoms. A consultation with a mental health professional may be beneficial."
                    in 15..19 -> "Moderately Severe" to "Your score suggests moderately severe depressive symptoms. We recommend connecting with a licensed psychologist for support."
                    else -> "Severe" to "Your score suggests severe depressive symptoms. Please consider reaching out to a mental health professional promptly."
                }
            }
            AssessmentType.GAD_7 -> {
                when (totalScore) {
                    in 0..4 -> "Minimal" to "Your score suggests minimal anxiety symptoms. Your coping strategies appear effective."
                    in 5..9 -> "Mild" to "Your score suggests mild anxiety symptoms. Practice regular relaxation exercises and mindfulness."
                    in 10..14 -> "Moderate" to "Your score suggests moderate anxiety symptoms. Consider relaxation techniques, mindfulness, and seeking support if needed."
                    else -> "Severe" to "Your score suggests severe anxiety symptoms. Professional guidance is recommended to help manage your symptoms."
                }
            }
            AssessmentType.PCL_5 -> {
                when (totalScore) {
                    in 0..13 -> "Low Stress" to "Your perceived stress level is low. You are managing day-to-day challenges effectively."
                    in 14..26 -> "Moderate Stress" to "Your perceived stress level is moderate. Practicing deep breathing and boundary-setting can help."
                    else -> "High Stress" to "Your perceived stress level is elevated. Consider stress reduction techniques and professional counseling."
                }
            }
            AssessmentType.ISI -> {
                when (totalScore) {
                    in 0..7 -> "No Insomnia" to "No clinically significant insomnia detected. Sleep habits appear healthy."
                    in 8..14 -> "Subthreshold" to "Subthreshold insomnia. Slight sleep difficulties noted; optimizing sleep hygiene is encouraged."
                    in 15..21 -> "Moderate" to "Moderate clinical insomnia. A sleep specialist or therapist can assist with targeted routines."
                    else -> "Severe" to "Severe clinical insomnia. Comprehensive consultation is recommended."
                }
            }
            AssessmentType.PERSONALITY -> {
                when (totalScore) {
                    in 0..25 -> "Developing Resilience" to "Reflect on personal strengths and growth areas. Establishing consistent self-care helps."
                    in 26..38 -> "Balanced Awareness" to "Shows good self-awareness, adaptability, and balanced emotional coping."
                    else -> "High Self-Efficacy" to "Demonstrates strong emotional resilience, constructive boundaries, and self-compassion."
                }
            }
        }
    }
}
