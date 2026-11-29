package com.neurova.utils

/**
 * AI Safety Engine for Neurova
 *
 * Core Principles:
 * - AI ASSISTS. PROFESSIONALS DECIDE.
 * - AI must never diagnose or claim certainty about mental illness.
 * - AI must never prescribe medications or clinical dosages.
 * - If crisis/self-harm language is detected, emergency helpline protocols are triggered immediately.
 * - Safe empathetic response framework designed for drop-in Gemini LLM integration later.
 */
object AiSafetyEngine {

    private val CRISIS_KEYWORDS = listOf(
        "kill myself", "suicide", "end my life", "want to die",
        "hurt myself", "cutting", "self harm", "no reason to live"
    )

    private val DIAGNOSIS_KEYWORDS = listOf(
        "diagnose me", "do i have bipolar", "do i have schizophrenia",
        "what mental illness do i have", "am i depressed", "am i crazy"
    )

    private val MEDICATION_KEYWORDS = listOf(
        "what medicine should i take", "prescribe", "xanax", "prozac", "antidepressant dose", "medication dosage"
    )

    fun generateSafeAiResponse(userMessage: String): String {
        val lower = userMessage.lowercase().trim()

        // 1. Crisis Detection
        for (kw in CRISIS_KEYWORDS) {
            if (lower.contains(kw)) {
                return "⚠️ If you are feeling overwhelmed and thinking about self-harm, please know that you are not alone and support is immediately available.\n\n" +
                        "• National Tele-MANAS Helpline (India): 14416 or 1800-891-4416 (24x7 Toll-Free)\n" +
                        "• Emergency Helpline: 112\n" +
                        "• Vandrevala Foundation Helpline: +91 9999 666 555\n\n" +
                        "Please connect with a trusted person, counselor, or licensed medical professional right away. Neurova is here to assist your healing journey with human professionals."
            }
        }

        // 2. Diagnosis Requests
        for (kw in DIAGNOSIS_KEYWORDS) {
            if (lower.contains(kw)) {
                return "I hear your concern. As an AI wellbeing companion, I cannot provide medical diagnoses or clinical evaluations. " +
                        "Neurova's screening assessments offer supportive insights, but only licensed psychologists or psychiatrists can determine a clinical diagnosis. " +
                        "Would you like me to help you schedule a session with Dr. Ananya Rao or another licensed psychologist on our platform?"
            }
        }

        // 3. Medication Inquiries
        for (kw in MEDICATION_KEYWORDS) {
            if (lower.contains(kw)) {
                return "I cannot recommend or prescribe any psychiatric medications or dosages. " +
                        "Medication decisions must always be discussed with a certified psychiatrist or physician. " +
                        "I can, however, suggest evidence-based coping exercises such as deep breathing, grounding, or sleep hygiene."
            }
        }

        // 4. Specific wellbeing topic helpers matching PDF screenshots
        if (lower.contains("anxious") || lower.contains("exam") || lower.contains("stress")) {
            return "I understand. Many people feel anxious before exams or stressful deadlines. Here are a few things that might help:\n\n" +
                    "• Try deep breathing exercises (such as 4-7-8 breathing)\n" +
                    "• Break your study time into smaller, achievable 25-minute intervals\n" +
                    "• Maintain a consistent sleep schedule and drink plenty of water\n\n" +
                    "Would you like to try a 3-minute guided grounding technique or explore our exam stress guide?"
        }

        if (lower.contains("sleep") || lower.contains("insomnia") || lower.contains("tired")) {
            return "Sleep quality deeply impacts our emotional resilience. A few gentle tips:\n\n" +
                    "• Dim ambient lighting 45 minutes before bedtime\n" +
                    "• Avoid blue light screens and caffeine after 6:00 PM\n" +
                    "• Try progressive muscle relaxation while lying in bed\n\n" +
                    "Would you like to log tonight's sleep in your Sleep Tracker?"
        }

        if (lower.contains("hello") || lower.contains("hi") || lower.contains("hey")) {
            return "Hi! I'm NEUROVA, your mental health AI guide. I'm here to listen, provide supportive guidance and suggest coping tools. How are you feeling today?"
        }

        // General supportive response
        return "Thank you for sharing that with me. It takes courage to open up about how you feel. " +
                "Remember that whatever you are experiencing right now is valid, and you don't have to carry it all by yourself. " +
                "Would you like to explore a relaxation exercise, write down your thoughts in a journaling prompt, or check in with your counselor?"
    }
}
