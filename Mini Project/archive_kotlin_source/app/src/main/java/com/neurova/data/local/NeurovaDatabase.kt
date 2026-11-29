package com.neurova.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.neurova.data.local.dao.*
import com.neurova.data.local.entity.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [
        UserEntity::class,
        MoodEntity::class,
        SleepEntity::class,
        AssessmentResultEntity::class,
        AppointmentEntity::class,
        ConversationEntity::class,
        MessageEntity::class,
        SessionNoteEntity::class,
        SupportPlanEntity::class,
        NotificationEntity::class,
        ReportEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class NeurovaDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun moodDao(): MoodDao
    abstract fun sleepDao(): SleepDao
    abstract fun assessmentDao(): AssessmentDao
    abstract fun appointmentDao(): AppointmentDao
    abstract fun chatDao(): ChatDao
    abstract fun clinicalDao(): ClinicalDao

    companion object {
        @Volatile
        private var INSTANCE: NeurovaDatabase? = null

        fun getDatabase(context: Context, scope: CoroutineScope): NeurovaDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    NeurovaDatabase::class.java,
                    "neurova_database"
                )
                    .addCallback(NeurovaDatabaseCallback(scope))
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }

    private class NeurovaDatabaseCallback(
        private val scope: CoroutineScope
    ) : RoomDatabase.Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            INSTANCE?.let { database ->
                scope.launch(Dispatchers.IO) {
                    populateDatabase(database)
                }
            }
        }

        private suspend fun populateDatabase(database: NeurovaDatabase) {
            val userDao = database.userDao()
            val allUsers = mutableListOf<UserEntity>()
            allUsers.add(SeedData.demoUser)
            allUsers.add(SeedData.demoPsychologist)
            allUsers.add(SeedData.demoCounsellor)
            allUsers.addAll(SeedData.demoOtherPsychologists)
            allUsers.add(SeedData.demoAdmin)
            allUsers.addAll(SeedData.demoPatients)
            userDao.insertUsers(allUsers)

            database.assessmentDao().insertResults(SeedData.demoAssessmentResults)
            database.moodDao().insertMoods(SeedData.demoMoods)
            database.sleepDao().insertSleepList(SeedData.demoSleep)
            database.appointmentDao().insertAppointments(SeedData.demoAppointments)
            database.chatDao().insertConversations(SeedData.demoConversations)
            database.chatDao().insertMessages(SeedData.demoMessages)
            database.clinicalDao().insertSessionNotes(SeedData.demoSessionNotes)
            database.clinicalDao().insertSupportPlan(SeedData.demoSupportPlans[0])
            database.clinicalDao().insertSupportPlan(SeedData.demoSupportPlans[1])
            database.clinicalDao().insertReports(SeedData.demoReports)
            database.clinicalDao().insertNotifications(SeedData.demoNotifications)
        }
    }
}
