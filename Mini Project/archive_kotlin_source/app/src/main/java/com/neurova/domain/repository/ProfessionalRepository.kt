package com.neurova.domain.repository

import com.neurova.domain.model.User
import kotlinx.coroutines.flow.Flow

data class PatientSummary(
    val id: String,
    val name: String,
    val age: Int,
    val gender: String,
    val primaryConcern: String,
    val status: String, // "Active", "Follow-up", "New"
    val lastActivity: String,
    val initials: String,
    val avatarUrl: String = ""
)

interface ProfessionalRepository {
    fun getPsychologists(): Flow<List<User>>
    fun getPatientsForProfessional(professionalId: String): Flow<List<PatientSummary>>
    suspend fun getProfessionalById(id: String): User?
    suspend fun getPatientById(id: String): PatientSummary?
}
