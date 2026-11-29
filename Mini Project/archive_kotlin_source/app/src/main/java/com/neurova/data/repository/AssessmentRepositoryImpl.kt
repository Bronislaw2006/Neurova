package com.neurova.data.repository

import com.neurova.data.local.QuestionBank
import com.neurova.data.local.dao.AssessmentDao
import com.neurova.data.local.entity.AssessmentResultEntity
import com.neurova.domain.model.AssessmentCategory
import com.neurova.domain.model.AssessmentQuestion
import com.neurova.domain.model.AssessmentResult
import com.neurova.domain.model.AssessmentType
import com.neurova.domain.repository.AssessmentRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

class AssessmentRepositoryImpl(
    private val assessmentDao: AssessmentDao
) : AssessmentRepository {

    override fun getAssessmentsByCategory(category: AssessmentCategory): List<AssessmentType> {
        val all = AssessmentType.values().toList()
        return if (category == AssessmentCategory.ALL) {
            all
        } else {
            all.filter { it.category == category }
        }
    }

    override fun getQuestions(type: AssessmentType): List<AssessmentQuestion> {
        return QuestionBank.getQuestions(type)
    }

    override suspend fun submitAssessment(
        userId: String,
        type: AssessmentType,
        answers: Map<Int, Int>
    ): AssessmentResult {
        val totalScore = answers.values.sum()
        val (severity, interpretation) = QuestionBank.calculateInterpretation(type, totalScore)
        val previousResult = assessmentDao.getLatestResult(userId, type.code)
        val scoreDiff = if (previousResult != null) totalScore - previousResult.score else null

        val dateFormat = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
        val dateDisplay = dateFormat.format(Date())

        val entity = AssessmentResultEntity(
            id = "res_" + UUID.randomUUID().toString().take(8),
            userId = userId,
            assessmentCode = type.code,
            score = totalScore,
            severityLevel = severity,
            interpretation = interpretation,
            previousScoreDifference = scoreDiff,
            completedAt = System.currentTimeMillis(),
            dateDisplay = dateDisplay
        )
        assessmentDao.insertResult(entity)
        return entity.toDomain()
    }

    override fun getResultsForUser(userId: String): Flow<List<AssessmentResult>> {
        return assessmentDao.getResultsForUser(userId).map { list ->
            list.map { it.toDomain() }
        }
    }

    override suspend fun getLatestResult(userId: String, type: AssessmentType): AssessmentResult? {
        return assessmentDao.getLatestResult(userId, type.code)?.toDomain()
    }

    override suspend fun getAllResults(userId: String): List<AssessmentResult> {
        // Simple synchronous helper if needed
        return emptyList()
    }
}

fun AssessmentResultEntity.toDomain(): AssessmentResult {
    val assessmentType = AssessmentType.values().firstOrNull { it.code == assessmentCode }
        ?: AssessmentType.PHQ_9
    return AssessmentResult(
        id = id,
        userId = userId,
        assessmentType = assessmentType,
        score = score,
        severityLevel = severityLevel,
        interpretation = interpretation,
        previousScoreDifference = previousScoreDifference,
        completedAt = completedAt,
        dateDisplay = dateDisplay
    )
}
