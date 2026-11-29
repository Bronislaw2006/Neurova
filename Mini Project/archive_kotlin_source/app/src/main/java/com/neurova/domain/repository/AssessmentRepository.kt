package com.neurova.domain.repository

import com.neurova.domain.model.AssessmentCategory
import com.neurova.domain.model.AssessmentQuestion
import com.neurova.domain.model.AssessmentResult
import com.neurova.domain.model.AssessmentType
import kotlinx.coroutines.flow.Flow

interface AssessmentRepository {
    fun getAssessmentsByCategory(category: AssessmentCategory): List<AssessmentType>
    fun getQuestions(type: AssessmentType): List<AssessmentQuestion>
    suspend fun submitAssessment(
        userId: String,
        type: AssessmentType,
        answers: Map<Int, Int> // questionId -> optionScore
    ): AssessmentResult
    fun getResultsForUser(userId: String): Flow<List<AssessmentResult>>
    suspend fun getLatestResult(userId: String, type: AssessmentType): AssessmentResult?
    suspend fun getAllResults(userId: String): List<AssessmentResult>
}
