package com.neurova

import android.app.Application
import com.neurova.data.datastore.UserSessionDataStore
import com.neurova.data.local.NeurovaDatabase
import com.neurova.data.repository.*
import com.neurova.domain.repository.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob

class NeurovaApplication : Application() {

    val applicationScope = CoroutineScope(SupervisorJob() + Dispatchers.Main)

    val database by lazy { NeurovaDatabase.getDatabase(this, applicationScope) }
    val sessionDataStore by lazy { UserSessionDataStore(this) }

    val authRepository: AuthRepository by lazy {
        AuthRepositoryImpl(database.userDao(), sessionDataStore)
    }

    val assessmentRepository: AssessmentRepository by lazy {
        AssessmentRepositoryImpl(database.assessmentDao())
    }

    val moodRepository: MoodRepository by lazy {
        MoodRepositoryImpl(database.moodDao())
    }

    val sleepRepository: SleepRepository by lazy {
        SleepRepositoryImpl(database.sleepDao())
    }

    val appointmentRepository: AppointmentRepository by lazy {
        AppointmentRepositoryImpl(database.appointmentDao())
    }

    val chatRepository: ChatRepository by lazy {
        ChatRepositoryImpl(database.chatDao())
    }

    val clinicalRepository: ClinicalRepository by lazy {
        ClinicalRepositoryImpl(database.clinicalDao())
    }

    val professionalRepository: ProfessionalRepository by lazy {
        ProfessionalRepositoryImpl(database.userDao())
    }

    val adminRepository: AdminRepository by lazy {
        AdminRepositoryImpl(database.userDao(), database.assessmentDao(), database.appointmentDao())
    }

    override fun onCreate() {
        super.onCreate()
        instance = this
    }

    companion object {
        lateinit var instance: NeurovaApplication
            private set
    }
}
