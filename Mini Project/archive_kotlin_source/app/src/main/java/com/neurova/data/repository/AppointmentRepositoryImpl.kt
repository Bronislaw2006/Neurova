package com.neurova.data.repository

import com.neurova.data.local.dao.AppointmentDao
import com.neurova.data.local.entity.AppointmentEntity
import com.neurova.domain.model.Appointment
import com.neurova.domain.model.AppointmentStatus
import com.neurova.domain.model.AppointmentType
import com.neurova.domain.repository.AppointmentRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import java.util.UUID

class AppointmentRepositoryImpl(
    private val appointmentDao: AppointmentDao
) : AppointmentRepository {

    private val allTimeSlots = listOf(
        "10:00 AM - 10:50 AM",
        "10:30 AM - 11:20 AM",
        "11:00 AM - 11:50 AM",
        "11:30 AM - 12:20 PM",
        "12:00 PM - 12:50 PM",
        "12:30 PM - 01:20 PM",
        "01:00 PM - 01:50 PM",
        "01:30 PM - 02:20 PM",
        "02:00 PM - 02:50 PM",
        "02:30 PM - 03:20 PM"
    )

    override fun getAppointmentsForUser(userId: String): Flow<List<Appointment>> {
        return appointmentDao.getAppointmentsForUser(userId).map { list ->
            list.map { it.toDomain() }
        }
    }

    override fun getAppointmentsForProfessional(professionalId: String): Flow<List<Appointment>> {
        return appointmentDao.getAppointmentsForProfessional(professionalId).map { list ->
            list.map { it.toDomain() }
        }
    }

    override fun getAllAppointments(): Flow<List<Appointment>> {
        return appointmentDao.getAllAppointments().map { list ->
            list.map { it.toDomain() }
        }
    }

    override suspend fun bookAppointment(
        userId: String,
        userName: String,
        professionalId: String,
        professionalName: String,
        professionalTitle: String,
        dateString: String,
        timeSlot: String,
        type: AppointmentType
    ): Result<Appointment> {
        val existing = appointmentDao.getAppointmentsForProfessional(professionalId).firstOrNull() ?: emptyList()
        val isDoubleBooked = existing.any { it.dateString == dateString && it.timeSlot == timeSlot && it.status != "CANCELLED" }

        if (isDoubleBooked) {
            return Result.failure(IllegalStateException("Selected time slot is already booked. Please pick another slot."))
        }

        val entity = AppointmentEntity(
            id = "apt_" + UUID.randomUUID().toString().take(8),
            userId = userId,
            userName = userName,
            professionalId = professionalId,
            professionalName = professionalName,
            professionalTitle = professionalTitle,
            dateString = dateString,
            timeSlot = timeSlot,
            type = type.name,
            status = AppointmentStatus.UPCOMING.name,
            notes = "Initial screening follow-up and wellbeing discussion.",
            meetLink = if (type == AppointmentType.ONLINE) "https://meet.neurova.app/session-${UUID.randomUUID().toString().take(6)}" else ""
        )
        appointmentDao.insertAppointment(entity)
        return Result.success(entity.toDomain())
    }

    override suspend fun cancelAppointment(appointmentId: String) {
        appointmentDao.updateStatus(appointmentId, AppointmentStatus.CANCELLED.name)
    }

    override suspend fun rescheduleAppointment(appointmentId: String, newDate: String, newSlot: String) {
        appointmentDao.reschedule(appointmentId, newDate, newSlot)
    }

    override suspend fun getAvailableSlots(dateString: String): List<String> {
        return allTimeSlots
    }
}

fun AppointmentEntity.toDomain(): Appointment {
    return Appointment(
        id = id,
        userId = userId,
        userName = userName,
        professionalId = professionalId,
        professionalName = professionalName,
        professionalTitle = professionalTitle,
        dateString = dateString,
        timeSlot = timeSlot,
        type = try { AppointmentType.valueOf(type) } catch (_: Exception) { AppointmentType.ONLINE },
        status = try { AppointmentStatus.valueOf(status) } catch (_: Exception) { AppointmentStatus.UPCOMING },
        notes = notes,
        meetLink = meetLink
    )
}
