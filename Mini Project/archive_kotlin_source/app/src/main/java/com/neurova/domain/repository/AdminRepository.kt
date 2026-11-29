package com.neurova.domain.repository

import com.neurova.domain.model.User
import com.neurova.domain.model.VerificationStatus
import kotlinx.coroutines.flow.Flow

data class AdminDashboardStats(
    val totalUsers: Int,
    val activeUsers: Int,
    val totalProfessionals: Int,
    val pendingVerifications: Int,
    val totalAssessmentsTaken: Int,
    val totalAppointments: Int
)

interface AdminRepository {
    fun getAdminStats(): Flow<AdminDashboardStats>
    fun getAllUsers(): Flow<List<User>>
    fun getAllProfessionals(): Flow<List<User>>
    suspend fun updateProfessionalStatus(professionalId: String, status: VerificationStatus)
    suspend fun toggleUserActive(userId: String, isActive: Boolean)
}
