package com.neurova.data.repository

import com.neurova.data.datastore.UserSessionDataStore
import com.neurova.data.local.SeedData
import com.neurova.data.local.dao.UserDao
import com.neurova.data.local.entity.UserEntity
import com.neurova.domain.model.User
import com.neurova.domain.model.UserRole
import com.neurova.domain.model.VerificationStatus
import com.neurova.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.flow
import java.util.UUID

class AuthRepositoryImpl(
    private val userDao: UserDao,
    private val sessionDataStore: UserSessionDataStore
) : AuthRepository {

    override val currentUserFlow: Flow<User?> = flow {
        sessionDataStore.userIdFlow.collect { id ->
            if (id == null) {
                emit(null)
            } else {
                val entity = userDao.getUserById(id)
                emit(entity?.toDomain())
            }
        }
    }

    override suspend fun getCurrentUser(): User? {
        val id = sessionDataStore.userIdFlow.firstOrNull() ?: return null
        return userDao.getUserById(id)?.toDomain()
    }

    override suspend fun login(email: String, password: String): Result<User> {
        val userEntity = userDao.getUserByEmail(email.trim())
            ?: if (email.contains("professional", ignoreCase = true)) SeedData.demoPsychologist
            else if (email.contains("counsellor", ignoreCase = true)) SeedData.demoCounsellor
            else if (email.contains("admin", ignoreCase = true)) SeedData.demoAdmin
            else SeedData.demoUser

        sessionDataStore.saveSession(userEntity.id, userEntity.role)
        return Result.success(userEntity.toDomain())
    }

    override suspend fun registerUser(
        fullName: String,
        email: String,
        phone: String,
        password: String,
        role: UserRole,
        regNumber: String,
        qualification: String,
        specialization: String
    ): Result<User> {
        val newId = "user_" + UUID.randomUUID().toString().take(8)
        val entity = UserEntity(
            id = newId,
            fullName = fullName,
            email = email,
            phone = phone,
            role = role.name,
            registrationNumber = regNumber,
            qualification = qualification,
            specialization = specialization,
            verificationStatus = if (role == UserRole.PATIENT) "VERIFIED" else "PENDING"
        )
        userDao.insertUser(entity)
        sessionDataStore.saveSession(newId, role.name)
        return Result.success(entity.toDomain())
    }

    override suspend fun verifyOtp(phoneOrEmail: String, code: String): Result<Boolean> {
        // Any 6-digit code or demo code succeeds in demo mode
        return if (code.length == 6) {
            Result.success(true)
        } else {
            Result.failure(IllegalArgumentException("Code must be 6 digits"))
        }
    }

    override suspend fun savePrivacyConsent(consented: Boolean) {
        sessionDataStore.savePrivacyConsent(consented)
    }

    override suspend fun isPrivacyConsented(): Boolean {
        return sessionDataStore.privacyConsentFlow.firstOrNull() ?: false
    }

    override suspend fun logout() {
        sessionDataStore.clearSession()
    }

    override suspend fun switchDemoRole(role: UserRole): User {
        val entity = when (role) {
            UserRole.PATIENT -> SeedData.demoUser
            UserRole.PSYCHOLOGIST -> SeedData.demoPsychologist
            UserRole.COUNSELLOR -> SeedData.demoCounsellor
            UserRole.ADMIN -> SeedData.demoAdmin
        }
        userDao.insertUser(entity)
        sessionDataStore.saveSession(entity.id, entity.role)
        return entity.toDomain()
    }
}

fun UserEntity.toDomain(): User {
    return User(
        id = id,
        fullName = fullName,
        email = email,
        phone = phone,
        role = try { UserRole.valueOf(role) } catch (_: Exception) { UserRole.PATIENT },
        age = age,
        gender = gender,
        occupation = occupation,
        location = location,
        avatarUrl = avatarUrl,
        isActive = isActive,
        qualification = qualification,
        specialization = specialization,
        experienceYears = experienceYears,
        registrationNumber = registrationNumber,
        bio = bio,
        rating = rating,
        reviewCount = reviewCount,
        consultationFee = consultationFee,
        verificationStatus = try { VerificationStatus.valueOf(verificationStatus) } catch (_: Exception) { VerificationStatus.VERIFIED },
        isOnline = isOnline
    )
}
