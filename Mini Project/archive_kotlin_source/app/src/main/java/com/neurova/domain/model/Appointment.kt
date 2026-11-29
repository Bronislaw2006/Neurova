package com.neurova.domain.model

enum class AppointmentType(val displayName: String) {
    ONLINE("Video Consultation"),
    IN_PERSON("In-person")
}

enum class AppointmentStatus(val label: String) {
    UPCOMING("Upcoming"),
    COMPLETED("Completed"),
    CANCELLED("Cancelled"),
    RESCHEDULED("Rescheduled")
}

data class Appointment(
    val id: String,
    val userId: String,
    val userName: String,
    val professionalId: String,
    val professionalName: String,
    val professionalTitle: String,
    val dateString: String,      // e.g. "Fri, 14 Feb 2025"
    val timeSlot: String,        // e.g. "01:00 PM - 01:50 PM"
    val type: AppointmentType,
    val status: AppointmentStatus = AppointmentStatus.UPCOMING,
    val notes: String = "Follow-up session to discuss progress and coping strategies.",
    val meetLink: String = "https://meet.neurova.app/session-842"
)
