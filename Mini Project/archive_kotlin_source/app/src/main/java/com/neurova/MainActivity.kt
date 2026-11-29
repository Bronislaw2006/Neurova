package com.neurova

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.neurova.navigation.NeurovaNavHost
import com.neurova.ui.theme.NeurovaCream
import com.neurova.ui.theme.NeurovaTheme
import com.neurova.viewmodel.*

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val app = application as NeurovaApplication

        val authViewModel = ViewModelProvider(
            this,
            GenericViewModelFactory { AuthViewModel(app.authRepository) }
        )[AuthViewModel::class.java]

        val userHomeViewModel = ViewModelProvider(
            this,
            GenericViewModelFactory {
                UserHomeViewModel(
                    app.authRepository,
                    app.moodRepository,
                    app.appointmentRepository,
                    app.clinicalRepository
                )
            }
        )[UserHomeViewModel::class.java]

        val assessmentViewModel = ViewModelProvider(
            this,
            GenericViewModelFactory { AssessmentViewModel(app.assessmentRepository) }
        )[AssessmentViewModel::class.java]

        val appointmentViewModel = ViewModelProvider(
            this,
            GenericViewModelFactory { AppointmentViewModel(app.appointmentRepository) }
        )[AppointmentViewModel::class.java]

        val chatViewModel = ViewModelProvider(
            this,
            GenericViewModelFactory { ChatViewModel(app.chatRepository) }
        )[ChatViewModel::class.java]

        val professionalViewModel = ViewModelProvider(
            this,
            GenericViewModelFactory {
                ProfessionalViewModel(
                    app.professionalRepository,
                    app.clinicalRepository,
                    app.appointmentRepository
                )
            }
        )[ProfessionalViewModel::class.java]

        val adminViewModel = ViewModelProvider(
            this,
            GenericViewModelFactory { AdminViewModel(app.adminRepository) }
        )[AdminViewModel::class.java]

        setContent {
            NeurovaTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = NeurovaCream
                ) {
                    NeurovaNavHost(
                        authViewModel = authViewModel,
                        userHomeViewModel = userHomeViewModel,
                        assessmentViewModel = assessmentViewModel,
                        appointmentViewModel = appointmentViewModel,
                        chatViewModel = chatViewModel,
                        professionalViewModel = professionalViewModel,
                        adminViewModel = adminViewModel
                    )
                }
            }
        }
    }
}

class GenericViewModelFactory<T : ViewModel>(
    private val creator: () -> T
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <VM : ViewModel> create(modelClass: Class<VM>): VM {
        return creator() as VM
    }
}
