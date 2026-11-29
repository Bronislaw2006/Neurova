package com.neurova.data.repository

import com.neurova.data.local.SeedData
import com.neurova.data.local.dao.ClinicalDao
import com.neurova.data.local.entity.NotificationEntity
import com.neurova.data.local.entity.ReportEntity
import com.neurova.data.local.entity.SessionNoteEntity
import com.neurova.data.local.entity.SupportPlanEntity
import com.neurova.domain.model.*
import com.neurova.domain.repository.ClinicalRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

class ClinicalRepositoryImpl(
    private val clinicalDao: ClinicalDao
) : ClinicalRepository {

    override fun getSessionNotesForPatient(patientId: String): Flow<List<SessionNote>> {
        return clinicalDao.getSessionNotes(patientId).map { list ->
            list.map { it.toDomain() }
        }
    }

    override suspend fun saveSessionNote(note: SessionNote) {
        val themesArray = JSONArray()
        note.keyThemes.forEach { themesArray.put(it) }

        val entity = SessionNoteEntity(
            id = if (note.id.isEmpty()) "note_" + UUID.randomUUID().toString().take(8) else note.id,
            patientId = note.patientId,
            patientName = note.patientName,
            patientAge = note.patientAge,
            professionalId = note.professionalId,
            dateDisplay = note.dateDisplay,
            timeDisplay = note.timeDisplay,
            type = note.type,
            subjective = note.subjective,
            objective = note.objective,
            assessment = note.assessment,
            plan = note.plan,
            keyThemesJson = themesArray.toString(),
            isDraft = note.isDraft
        )
        clinicalDao.insertSessionNote(entity)
    }

    override fun getSupportPlanForPatient(patientId: String): Flow<SupportPlan?> {
        return clinicalDao.getSupportPlan(patientId).map { entity ->
            entity?.toDomain()
        }
    }

    override suspend fun updateSupportPlan(plan: SupportPlan) {
        val goalsArray = JSONArray()
        plan.goals.forEach { g ->
            val obj = JSONObject()
            obj.put("id", g.id)
            obj.put("title", g.title)
            obj.put("isCompleted", g.isCompleted)
            goalsArray.put(obj)
        }

        val interventionsArray = JSONArray()
        plan.interventions.forEach { i ->
            val obj = JSONObject()
            obj.put("id", i.id)
            obj.put("title", i.title)
            obj.put("isCompleted", i.isCompleted)
            interventionsArray.put(obj)
        }

        val entity = SupportPlanEntity(
            id = plan.id,
            patientId = plan.patientId,
            patientName = plan.patientName,
            goalsJson = goalsArray.toString(),
            interventionsJson = interventionsArray.toString(),
            nextReviewDate = plan.nextReviewDate,
            additionalNotes = plan.additionalNotes
        )
        clinicalDao.insertSupportPlan(entity)
    }

    override fun getReportsForPatient(patientId: String): Flow<List<ClinicalReport>> {
        return clinicalDao.getReports(patientId).map { list ->
            list.map { it.toDomain() }
        }
    }

    override fun getResources(category: ResourceCategory?): List<ResourceItem> {
        val all = SeedData.demoResources
        return if (category == null) all else all.filter { it.category == category }
    }

    override fun getNotificationsForUser(userId: String): Flow<List<InAppNotification>> {
        return clinicalDao.getNotifications(userId).map { list ->
            list.map { it.toDomain() }
        }
    }

    override suspend fun markNotificationAsRead(id: String) {
        clinicalDao.markNotificationRead(id)
    }
}

fun SessionNoteEntity.toDomain(): SessionNote {
    val themes = mutableListOf<String>()
    try {
        val arr = JSONArray(keyThemesJson)
        for (i in 0 until arr.length()) {
            themes.add(arr.getString(i))
        }
    } catch (_: Exception) {}

    return SessionNote(
        id = id,
        patientId = patientId,
        patientName = patientName,
        patientAge = patientAge,
        professionalId = professionalId,
        dateDisplay = dateDisplay,
        timeDisplay = timeDisplay,
        type = type,
        subjective = subjective,
        objective = objective,
        assessment = assessment,
        plan = plan,
        keyThemes = themes,
        isDraft = isDraft
    )
}

fun SupportPlanEntity.toDomain(): SupportPlan {
    val goalsList = mutableListOf<GoalItem>()
    try {
        val gArr = JSONArray(goalsJson)
        for (i in 0 until gArr.length()) {
            val obj = gArr.getJSONObject(i)
            goalsList.add(GoalItem(obj.getString("id"), obj.getString("title"), obj.optBoolean("isCompleted", false)))
        }
    } catch (_: Exception) {}

    val interventionsList = mutableListOf<InterventionItem>()
    try {
        val iArr = JSONArray(interventionsJson)
        for (i in 0 until iArr.length()) {
            val obj = iArr.getJSONObject(i)
            interventionsList.add(InterventionItem(obj.getString("id"), obj.getString("title"), obj.optBoolean("isCompleted", false)))
        }
    } catch (_: Exception) {}

    return SupportPlan(
        id = id,
        patientId = patientId,
        patientName = patientName,
        goals = goalsList,
        interventions = interventionsList,
        nextReviewDate = nextReviewDate,
        additionalNotes = additionalNotes
    )
}

fun ReportEntity.toDomain(): ClinicalReport {
    val tags = mutableListOf<String>()
    try {
        val arr = JSONArray(tagsJson)
        for (i in 0 until arr.length()) {
            tags.add(arr.getString(i))
        }
    } catch (_: Exception) {}

    return ClinicalReport(
        id = id,
        patientId = patientId,
        patientName = patientName,
        title = title,
        dateDisplay = dateDisplay,
        summary = summary,
        tags = tags
    )
}

fun NotificationEntity.toDomain(): InAppNotification {
    return InAppNotification(
        id = id,
        userId = userId,
        title = title,
        message = message,
        timeFormatted = timeFormatted,
        isRead = isRead
    )
}
