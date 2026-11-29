package com.neurova

import com.neurova.data.local.QuestionBank
import com.neurova.domain.model.AssessmentType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AssessmentScoringTest {

    @Test
    fun testPhq9MildScoring() {
        val (severity, interpretation) = QuestionBank.calculateInterpretation(AssessmentType.PHQ_9, 8)
        assertEquals("Mild", severity)
        assertTrue(interpretation.contains("mild depressive symptoms", ignoreCase = true))
    }

    @Test
    fun testPhq9ModerateScoring() {
        val (severity, interpretation) = QuestionBank.calculateInterpretation(AssessmentType.PHQ_9, 14)
        assertEquals("Moderate", severity)
        assertTrue(interpretation.contains("moderate depressive symptoms", ignoreCase = true))
    }

    @Test
    fun testGad7ModerateScoring() {
        val (severity, interpretation) = QuestionBank.calculateInterpretation(AssessmentType.GAD_7, 11)
        assertEquals("Moderate", severity)
        assertTrue(interpretation.contains("moderate anxiety symptoms", ignoreCase = true))
    }

    @Test
    fun testGad7MinimalScoring() {
        val (severity, _) = QuestionBank.calculateInterpretation(AssessmentType.GAD_7, 3)
        assertEquals("Minimal", severity)
    }

    @Test
    fun testQuestionCountIntegrity() {
        val phq9 = QuestionBank.getQuestions(AssessmentType.PHQ_9)
        assertEquals(9, phq9.size)

        val gad7 = QuestionBank.getQuestions(AssessmentType.GAD_7)
        assertEquals(7, gad7.size)
    }
}
