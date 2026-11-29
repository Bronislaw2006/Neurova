package com.neurova.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.neurova.domain.model.*
import com.neurova.domain.repository.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class AuthViewModel(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser = _currentUser.asStateFlow()

    private val _selectedRole = MutableStateFlow(UserRole.PATIENT)
    val selectedRole = _selectedRole.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    private val _isConsented = MutableStateFlow(false)
    val isConsented = _isConsented.asStateFlow()

    init {
        viewModelScope.launch {
            authRepository.currentUserFlow.collect { user ->
                _currentUser.value = user
            }
        }
        viewModelScope.launch {
            _isConsented.value = authRepository.isPrivacyConsented()
        }
    }

    fun selectRole(role: UserRole) {
        _selectedRole.value = role
    }

    fun login(email: String, password: String, onSuccess: (User) -> Unit, onError: (String) -> Unit) {
        viewModelScope.launch {
            _isLoading.value = true
            val res = authRepository.login(email, password)
            _isLoading.value = false
            res.onSuccess { user ->
                _currentUser.value = user
                onSuccess(user)
            }.onFailure { err ->
                onError(err.message ?: "Authentication failed")
            }
        }
    }

    fun register(
        fullName: String,
        email: String,
        phone: String,
        role: UserRole,
        regNumber: String,
        onSuccess: (User) -> Unit,
        onError: (String) -> Unit
    ) {
        viewModelScope.launch {
            _isLoading.value = true
            val res = authRepository.registerUser(
                fullName = fullName,
                email = email,
                phone = phone,
                password = "password123",
                role = role,
                regNumber = regNumber
            )
            _isLoading.value = false
            res.onSuccess { user ->
                _currentUser.value = user
                onSuccess(user)
            }.onFailure { err ->
                onError(err.message ?: "Registration failed")
            }
        }
    }

    fun saveConsent(consented: Boolean) {
        viewModelScope.launch {
            authRepository.savePrivacyConsent(consented)
            _isConsented.value = consented
        }
    }

    fun quickSwitchRole(role: UserRole, onSwitched: (User) -> Unit) {
        viewModelScope.launch {
            val user = authRepository.switchDemoRole(role)
            _currentUser.value = user
            _selectedRole.value = role
            onSwitched(user)
        }
    }

    fun logout(onLoggedOut: () -> Unit) {
        viewModelScope.launch {
            authRepository.logout()
            _currentUser.value = null
            onLoggedOut()
        }
    }
}

class UserHomeViewModel(
    private val authRepository: AuthRepository,
    private val moodRepository: MoodRepository,
    private val appointmentRepository: AppointmentRepository,
    private val clinicalRepository: ClinicalRepository
) : ViewModel() {

    private val _todayMood = MutableStateFlow<MoodEntry?>(null)
    val todayMood = _todayMood.asStateFlow()

    private val _upcomingAppointment = MutableStateFlow<Appointment?>(null)
    val upcomingAppointment = _upcomingAppointment.asStateFlow()

    private val _notifications = MutableStateFlow<List<InAppNotification>>(emptyList())
    val notifications = _notifications.asStateFlow()

    fun loadData(userId: String) {
        viewModelScope.launch {
            _todayMood.value = moodRepository.getTodayMood(userId)
        }
        viewModelScope.launch {
            appointmentRepository.getAppointmentsForUser(userId).collect { list ->
                _upcomingAppointment.value = list.firstOrNull { it.status == AppointmentStatus.UPCOMING }
            }
        }
        viewModelScope.launch {
            clinicalRepository.getNotificationsForUser(userId).collect { list ->
                _notifications.value = list
            }
        }
    }

    fun logMood(userId: String, mood: MoodType, note: String = "") {
        viewModelScope.launch {
            val entry = moodRepository.saveMood(userId, mood, note)
            _todayMood.value = entry
        }
    }
}

class AssessmentViewModel(
    private val assessmentRepository: AssessmentRepository
) : ViewModel() {

    private val _currentAssessment = MutableStateFlow(AssessmentType.PHQ_9)
    val currentAssessment = _currentAssessment.asStateFlow()

    private val _questions = MutableStateFlow<List<AssessmentQuestion>>(emptyList())
    val questions = _questions.asStateFlow()

    private val _currentIndex = MutableStateFlow(0)
    val currentIndex = _currentIndex.asStateFlow()

    private val _answers = MutableStateFlow<MutableMap<Int, Int>>(mutableMapOf())
    val answers = _answers.asStateFlow()

    private val _currentResult = MutableStateFlow<AssessmentResult?>(null)
    val currentResult = _currentResult.asStateFlow()

    private val _allResults = MutableStateFlow<List<AssessmentResult>>(emptyList())
    val allResults = _allResults.asStateFlow()

    fun startAssessment(type: AssessmentType) {
        _currentAssessment.value = type
        val qList = assessmentRepository.getQuestions(type)
        _questions.value = qList
        _currentIndex.value = 0
        _answers.value = mutableMapOf()
    }

    fun selectOption(score: Int) {
        val q = _questions.value.getOrNull(_currentIndex.value) ?: return
        val map = _answers.value.toMutableMap()
        map[q.id] = score
        _answers.value = map
    }

    fun nextQuestion(userId: String, onFinished: () -> Unit) {
        if (_currentIndex.value < _questions.value.size - 1) {
            _currentIndex.value = _currentIndex.value + 1
        } else {
            // Submit assessment
            viewModelScope.launch {
                val res = assessmentRepository.submitAssessment(
                    userId = userId,
                    type = _currentAssessment.value,
                    answers = _answers.value
                )
                _currentResult.value = res
                onFinished()
            }
        }
    }

    fun loadUserResults(userId: String) {
        viewModelScope.launch {
            assessmentRepository.getResultsForUser(userId).collect { list ->
                _allResults.value = list
            }
        }
    }
}

class AppointmentViewModel(
    private val appointmentRepository: AppointmentRepository
) : ViewModel() {

    private val _userAppointments = MutableStateFlow<List<Appointment>>(emptyList())
    val userAppointments = _userAppointments.asStateFlow()

    private val _lastBooked = MutableStateFlow<Appointment?>(null)
    val lastBooked = _lastBooked.asStateFlow()

    fun loadAppointments(userId: String) {
        viewModelScope.launch {
            appointmentRepository.getAppointmentsForUser(userId).collect { list ->
                _userAppointments.value = list
            }
        }
    }

    fun bookAppointment(
        userId: String,
        userName: String,
        professional: User,
        dateString: String,
        timeSlot: String,
        type: AppointmentType,
        onSuccess: (Appointment) -> Unit,
        onError: (String) -> Unit
    ) {
        viewModelScope.launch {
            val res = appointmentRepository.bookAppointment(
                userId = userId,
                userName = userName,
                professionalId = professional.id,
                professionalName = professional.fullName,
                professionalTitle = professional.occupation.ifEmpty { "Clinical Psychologist" },
                dateString = dateString,
                timeSlot = timeSlot,
                type = type
            )
            res.onSuccess { apt ->
                _lastBooked.value = apt
                onSuccess(apt)
            }.onFailure { err ->
                onError(err.message ?: "Booking failed")
            }
        }
    }
}

class ChatViewModel(
    private val chatRepository: ChatRepository
) : ViewModel() {

    private val _messages = MutableStateFlow<List<Message>>(emptyList())
    val messages = _messages.asStateFlow()

    private val _aiMessages = MutableStateFlow<List<Message>>(emptyList())
    val aiMessages = _aiMessages.asStateFlow()

    fun loadConversation(conversationId: String) {
        viewModelScope.launch {
            chatRepository.getMessagesForConversation(conversationId).collect { list ->
                _messages.value = list
            }
        }
    }

    fun loadAiChat() {
        viewModelScope.launch {
            chatRepository.getAiChatHistory().collect { list ->
                _aiMessages.value = list
            }
        }
    }

    fun sendMessage(conversationId: String, senderId: String, senderName: String, text: String) {
        viewModelScope.launch {
            chatRepository.sendMessage(conversationId, senderId, senderName, text, isFromMe = true)
        }
    }

    fun sendAiMessage(userText: String) {
        viewModelScope.launch {
            chatRepository.sendAiChatMessage(userText)
        }
    }
}

class ProfessionalViewModel(
    private val professionalRepository: ProfessionalRepository,
    private val clinicalRepository: ClinicalRepository,
    private val appointmentRepository: AppointmentRepository
) : ViewModel() {

    private val _patients = MutableStateFlow<List<PatientSummary>>(emptyList())
    val patients = _patients.asStateFlow()

    private val _appointments = MutableStateFlow<List<Appointment>>(emptyList())
    val appointments = _appointments.asStateFlow()

    private val _supportPlan = MutableStateFlow<SupportPlan?>(null)
    val supportPlan = _supportPlan.asStateFlow()

    private val _reports = MutableStateFlow<List<ClinicalReport>>(emptyList())
    val reports = _reports.asStateFlow()

    fun loadDashboard(profId: String) {
        viewModelScope.launch {
            professionalRepository.getPatientsForProfessional(profId).collect { list ->
                _patients.value = list
            }
        }
        viewModelScope.launch {
            appointmentRepository.getAppointmentsForProfessional(profId).collect { list ->
                _appointments.value = list
            }
        }
        viewModelScope.launch {
            clinicalRepository.getReportsForPatient("user_sarah").collect { list ->
                _reports.value = list
            }
        }
    }

    fun loadPatientClinical(patientId: String) {
        viewModelScope.launch {
            clinicalRepository.getSupportPlanForPatient(patientId).collect { plan ->
                _supportPlan.value = plan
            }
        }
    }

    fun saveSessionNote(note: SessionNote) {
        viewModelScope.launch {
            clinicalRepository.saveSessionNote(note)
        }
    }

    fun updateSupportPlan(plan: SupportPlan) {
        viewModelScope.launch {
            clinicalRepository.updateSupportPlan(plan)
            _supportPlan.value = plan
        }
    }
}

class AdminViewModel(
    private val adminRepository: AdminRepository
) : ViewModel() {

    private val _stats = MutableStateFlow(AdminDashboardStats(124, 98, 18, 2, 450, 85))
    val stats = _stats.asStateFlow()

    private val _users = MutableStateFlow<List<User>>(emptyList())
    val users = _users.asStateFlow()

    private val _professionals = MutableStateFlow<List<User>>(emptyList())
    val professionals = _professionals.asStateFlow()

    init {
        viewModelScope.launch {
            adminRepository.getAdminStats().collect { s ->
                _stats.value = s
            }
        }
        viewModelScope.launch {
            adminRepository.getAllUsers().collect { uList ->
                _users.value = uList
            }
        }
        viewModelScope.launch {
            adminRepository.getAllProfessionals().collect { pList ->
                _professionals.value = pList
            }
        }
    }

    fun updateProfessionalStatus(profId: String, status: VerificationStatus) {
        viewModelScope.launch {
            adminRepository.updateProfessionalStatus(profId, status)
        }
    }

    fun toggleUserActive(userId: String, isActive: Boolean) {
        viewModelScope.launch {
            adminRepository.toggleUserActive(userId, isActive)
        }
    }
}
