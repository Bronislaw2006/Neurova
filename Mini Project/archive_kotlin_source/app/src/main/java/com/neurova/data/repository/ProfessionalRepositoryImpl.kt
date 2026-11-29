package com.neurova.data.repository

import com.neurova.data.local.dao.UserDao
import com.neurova.domain.model.User
import com.neurova.domain.repository.PatientSummary
import com.neurova.domain.repository.ProfessionalRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map

class ProfessionalRepositoryImpl(
    private val userDao: UserDao
) : ProfessionalRepository {

    private val staticPatientList = listOf(
        PatientSummary("user_sneha", "Sneha Kapoor", 19, "Female", "Anxiety, Stress", "Active", "12 Jun 2025", "SK"),
        PatientSummary("user_rohan_d", "Rohan Desai", 25, "Male", "Low mood", "Active", "10 Jun 2025", "RD"),
        PatientSummary("user_ananya_s", "Ananya Shah", 21, "Female", "Insomnia", "Follow-up", "08 Jun 2025", "AM"),
        PatientSummary("user_pooja", "Pooja Kulkarni", 28, "Female", "OCD", "Active", "05 Jun 2025", "PK"),
        PatientSummary("user_vihaan", "Vihaan Shah", 17, "Male", "Academic stress", "New", "02 Jun 2025", "VS"),
        PatientSummary("user_neha_t", "Neha Thomas", 24, "Female", "Anxiety", "Follow-up", "28 May 2025", "NT"),
        PatientSummary("user_karan", "Karan Joshi", 26, "Male", "Life transitions", "Active", "25 May 2025", "KJ"),
        PatientSummary("user_aarav", "Aarav Mehta", 21, "Male", "Academic Stress", "Active", "12 Jun 2025", "AM"),
        PatientSummary("user_tania", "Tania D'Souza", 19, "Female", "Anxiety", "Active", "11 Jun 2025", "TD")
    )

    override fun getPsychologists(): Flow<List<User>> {
        return userDao.getUsersByRole("PSYCHOLOGIST").map { list ->
            list.map { it.toDomain() }
        }
    }

    override fun getPatientsForProfessional(professionalId: String): Flow<List<PatientSummary>> {
        return userDao.getUsersByRole("PATIENT").map { list ->
            if (list.isNotEmpty()) {
                staticPatientList
            } else {
                staticPatientList
            }
        }
    }

    override suspend fun getProfessionalById(id: String): User? {
        return userDao.getUserById(id)?.toDomain()
    }

    override suspend fun getPatientById(id: String): PatientSummary? {
        return staticPatientList.firstOrNull { it.id == id }
            ?: staticPatientList.firstOrNull()
    }
}
