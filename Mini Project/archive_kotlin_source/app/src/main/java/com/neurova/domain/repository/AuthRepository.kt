package com.neurova.domain.repository

import com.neurova.domain.model.User
import com.neurova.domain.model.UserRole
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    val currentUserFlow: Flow<User?>
    suspend fun getCurrentUser(): User?
    suspend fun login(email: String, password: String):Result<User>
    suspend fun registerUser(
        fullName: String,
        email: String,
        phone: String,
        password: String,
        role: UserRole,
        regNumber: String = "",
        qualification: String = "",
        specialization: String = ""
    ): Result<User>
    suspend fun verifyOtp(phoneOrEmail: String, code: String): Result<Boolean>
    suspend fun savePrivacyConsent(consented: Boolean)
    suspend fun isPrivacyConsented(): Boolean
    suspend fun logout()
    suspend fun switchDemoRole(role: UserRole): User
}
