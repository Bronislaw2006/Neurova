package com.neurova.domain.model

enum class UserRole {
    PATIENT,       // User
    PSYCHOLOGIST,  // Professional
    COUNSELLOR,    // Professional
    ADMIN          // System Admin
}

enum class VerificationStatus {
    PENDING,
    VERIFIED,
    REJECTED,
    SUSPENDED
}

data class User(
    val id: String,
    val fullName: String,
    val email: String,
    val phone: String = "",
    val role: UserRole = UserRole.PATIENT,
    val age: Int = 24,
    val gender: String = "Female",
    val occupation: String = "Student",
    val location: String = "Mumbai, India",
    val avatarUrl: String = "",
    val isActive: Boolean = true,
    // Professional specific fields:
    val qualification: String = "",
    val specialization: String = "",
    val experienceYears: Int = 0,
    val registrationNumber: String = "",
    val bio: String = "",
    val rating: Float = 4.9f,
    val reviewCount: Int = 120,
    val consultationFee: String = "₹1,500 / session",
    val verificationStatus: VerificationStatus = VerificationStatus.VERIFIED,
    val isOnline: Boolean = true
)
