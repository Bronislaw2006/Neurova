package com.neurova.domain.repository

import com.neurova.domain.model.Appointment
import com.neurova.domain.model.AppointmentStatus
import com.neurova.domain.model.AppointmentType
import kotlinx.coroutines.flow.Flow

interface AppointmentRepository {
    fun getAppointmentsForUser(userId: String): Flow<List<Appointment>>
    fun getAppointmentsForProfessional(professionalId: String): Flow<List<Appointment>>
    fun getAllAppointments(): Flow<List<Appointment>>
    suspend fun bookAppointment(
        userId: String,
        userName: String,
        professionalId: String,
        professionalName: String,
        professionalTitle: String,
        dateString: String,
        timeSlot: String,
        type: AppointmentType
    ): Result<Appointment>
    suspend fun cancelAppointment(appointmentId: String)
    suspend fun rescheduleAppointment(appointmentId: String, newDate: String, newSlot: String)
    suspend fun getAvailableSlots(dateString: String): List<String>
}
