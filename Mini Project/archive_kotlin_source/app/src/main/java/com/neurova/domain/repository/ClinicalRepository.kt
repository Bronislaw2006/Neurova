package com.neurova.domain.repository

import com.neurova.domain.model.ClinicalReport
import com.neurova.domain.model.InAppNotification
import com.neurova.domain.model.ResourceCategory
import com.neurova.domain.model.ResourceItem
import com.neurova.domain.model.SessionNote
import com.neurova.domain.model.SupportPlan
import kotlinx.coroutines.flow.Flow

interface ClinicalRepository {
    fun getSessionNotesForPatient(patientId: String): Flow<List<SessionNote>>
    suspend fun saveSessionNote(note: SessionNote)
    fun getSupportPlanForPatient(patientId: String): Flow<SupportPlan?>
    suspend fun updateSupportPlan(plan: SupportPlan)
    fun getReportsForPatient(patientId: String): Flow<List<ClinicalReport>>
    fun getResources(category: ResourceCategory? = null): List<ResourceItem>
    fun getNotificationsForUser(userId: String): Flow<List<InAppNotification>>
    suspend fun markNotificationAsRead(id: String)
}
