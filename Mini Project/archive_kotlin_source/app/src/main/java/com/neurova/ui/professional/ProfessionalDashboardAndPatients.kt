package com.neurova.ui.professional

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.neurova.domain.model.Appointment
import com.neurova.domain.model.User
import com.neurova.domain.model.UserRole
import com.neurova.domain.repository.PatientSummary
import com.neurova.ui.components.*
import com.neurova.ui.theme.*

@Composable
fun ProfessionalDashboardScreen(
    user: User,
    appointments: List<Appointment>,
    onSelectPatient: (String) -> Unit,
    onStartSession: (Appointment) -> Unit,
    onNavigateToAppointments: () -> Unit,
    onNavigateToPatients: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isCounsellor = user.role == UserRole.COUNSELLOR

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(NeurovaCream)
            .statusBarsPadding()
            .padding(horizontal = 20.dp)
            .verticalScroll(rememberScrollState())
            .padding(bottom = 90.dp)
    ) {
        // Top Header (matching page 13 screenshot 1 and page 15 screenshot 4)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(NeurovaSageLight)
                        .border(1.5.dp, NeurovaSageBorder, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = if (user.gender == "Female") "👩‍⚕️" else "👨‍⚕️", fontSize = 24.sp)
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = "Good Morning,",
                        style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextSecondary)
                    )
                    Text(
                        text = user.fullName,
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.Bold,
                            color = NeurovaNavy
                        )
                    )
                    Text(
                        text = if (isCounsellor) "Counsellor" else "Clinical Psychologist",
                        style = MaterialTheme.typography.bodySmall.copy(color = NeurovaSage, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                    )
                }
            }

            IconButton(
                onClick = {},
                modifier = Modifier
                    .size(40.dp)
                    .background(Color.White, CircleShape)
                    .border(1.dp, NeurovaBorder, CircleShape)
            ) {
                Icon(Icons.Outlined.Notifications, contentDescription = "Notifications", tint = NeurovaNavy)
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Professional Inspirational Banner
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = Color.White,
            border = androidx.compose.foundation.BorderStroke(1.dp, NeurovaBorder),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (isCounsellor) "“Small conversations can create big changes.”"
                        else "“Every conversation matters. You create safer tomorrows.”",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.SemiBold,
                            color = NeurovaNavy,
                            lineHeight = 22.sp
                        )
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .background(NeurovaSageLight, RoundedCornerShape(14.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    BotanicalEmblem(modifier = Modifier.size(44.dp))
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // 4 Stat Cards Grid (matching page 13 & 15)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            DoctorStatCard(
                count = if (isCounsellor) "6" else "8",
                label = if (isCounsellor) "Today's Sessions" else "Today's Appointments",
                icon = "📅",
                bgColor = NeurovaSky,
                modifier = Modifier.weight(1f),
                onClick = onNavigateToAppointments
            )
            DoctorStatCard(
                count = if (isCounsellor) "18" else "24",
                label = if (isCounsellor) "Active Clients" else "Active Patients",
                icon = "👥",
                bgColor = NeurovaSageLight,
                modifier = Modifier.weight(1f),
                onClick = onNavigateToPatients
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            DoctorStatCard(
                count = if (isCounsellor) "4" else "3",
                label = if (isCounsellor) "Follow-ups Due" else "Assessments Pending",
                icon = "📝",
                bgColor = NeurovaPeach,
                modifier = Modifier.weight(1f),
                onClick = onNavigateToPatients
            )
            DoctorStatCard(
                count = if (isCounsellor) "2" else "5",
                label = if (isCounsellor) "Pending Notes" else "Follow-ups Due",
                icon = "📋",
                bgColor = NeurovaLavender,
                modifier = Modifier.weight(1f),
                onClick = onNavigateToPatients
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Today's Schedule Section
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Today's Schedule",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    color = NeurovaNavy
                )
            )
            Text(
                text = "View All >",
                style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTeal, fontWeight = FontWeight.SemiBold),
                modifier = Modifier.clickable { onNavigateToAppointments() }
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Schedule list
        appointments.take(4).forEach { apt ->
            ScheduleRowItem(
                time = apt.timeSlot.take(8),
                patientName = apt.userName,
                type = apt.notes.take(24),
                mode = if (apt.type.name == "ONLINE") "Online" else "In-person",
                onClick = { onStartSession(apt) }
            )
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
fun DoctorStatCard(
    count: String,
    label: String,
    icon: String,
    bgColor: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        shape = CardShape,
        color = Color.White,
        border = androidx.compose.foundation.BorderStroke(1.dp, NeurovaBorder),
        modifier = modifier
            .clip(CardShape)
            .clickable(onClick = onClick)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(bgColor, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(text = icon, fontSize = 18.sp)
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = count,
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    color = NeurovaNavy
                )
            )
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall.copy(
                    color = NeurovaTextSecondary,
                    fontSize = 11.sp
                )
            )
        }
    }
}

@Composable
fun ScheduleRowItem(
    time: String,
    patientName: String,
    type: String,
    mode: String,
    onClick: () -> Unit
) {
    Surface(
        shape = CardShape,
        color = Color.White,
        border = androidx.compose.foundation.BorderStroke(1.dp, NeurovaBorder),
        modifier = Modifier
            .fillMaxWidth()
            .clip(CardShape)
            .clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.width(76.dp)) {
                Text(
                    text = time,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = NeurovaNavy
                    )
                )
            }

            VerticalDivider(modifier = Modifier.height(36.dp), color = NeurovaBorder)
            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = patientName,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = NeurovaNavy
                    )
                )
                Text(
                    text = type,
                    style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextSecondary)
                )
            }

            Surface(
                shape = PillShape,
                color = if (mode == "Online") NeurovaSageLight else Color(0xFFFEF3C7)
            ) {
                Text(
                    text = mode,
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontSize = 10.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = if (mode == "Online") NeurovaSage else Color(0xFFB45309)
                    ),
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }
        }
    }
}

@Composable
fun PatientListScreen(
    title: String = "My Patients",
    patients: List<PatientSummary>,
    onSelectPatient: (String) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableStateOf("All") }
    val filterTabs = listOf("All (24)", "Active (18)", "Follow-ups (4)", "New (2)")

    val filtered = remember(searchQuery, selectedFilter, patients) {
        patients.filter { p ->
            val matchQuery = p.name.contains(searchQuery, ignoreCase = true) || p.primaryConcern.contains(searchQuery, ignoreCase = true)
            val matchTab = when {
                selectedFilter.startsWith("Active") -> p.status == "Active"
                selectedFilter.startsWith("Follow-ups") -> p.status == "Follow-up"
                selectedFilter.startsWith("New") -> p.status == "New"
                else -> true
            }
            matchQuery && matchTab
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(NeurovaCream)
            .statusBarsPadding()
            .padding(horizontal = 20.dp)
            .verticalScroll(rememberScrollState())
            .padding(bottom = 90.dp)
    ) {
        NeurovaTopBar(
            title = title,
            onBackClick = onBack
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Search Bar
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = { Text("Search by name, ID or condition...", style = MaterialTheme.typography.bodyMedium.copy(color = NeurovaTextHint)) },
            leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = null, tint = NeurovaTextSecondary) },
            shape = PillShape,
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedBorderColor = NeurovaNavy,
                unfocusedBorderColor = NeurovaBorder
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
        )

        Spacer(modifier = Modifier.height(14.dp))

        // Filter Pills
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(filterTabs) { tab ->
                val isSelected = selectedFilter.take(3) == tab.take(3)
                Surface(
                    shape = PillShape,
                    color = if (isSelected) NeurovaNavy else Color.White,
                    border = androidx.compose.foundation.BorderStroke(1.dp, if (isSelected) NeurovaNavy else NeurovaBorder),
                    modifier = Modifier.clickable { selectedFilter = tab }
                ) {
                    Text(
                        text = tab,
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontWeight = FontWeight.SemiBold,
                            color = if (isSelected) Color.White else NeurovaTextSecondary
                        ),
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Patient Rows
        filtered.forEach { patient ->
            PatientRowCard(
                patient = patient,
                onClick = { onSelectPatient(patient.id) }
            )
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
fun PatientRowCard(
    patient: PatientSummary,
    onClick: () -> Unit
) {
    Surface(
        shape = CardShape,
        color = Color.White,
        border = androidx.compose.foundation.BorderStroke(1.dp, NeurovaBorder),
        modifier = Modifier
            .fillMaxWidth()
            .clip(CardShape)
            .clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .background(NeurovaSageLight, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = patient.initials,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = NeurovaNavy
                    )
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = patient.name,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = NeurovaNavy
                    )
                )
                Text(
                    text = "${patient.age} yrs • ${patient.primaryConcern}",
                    style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextSecondary)
                )
            }

            Surface(
                shape = PillShape,
                color = when (patient.status) {
                    "Active" -> Color(0xFFDCFCE7)
                    "Follow-up" -> Color(0xFFFEF3C7)
                    else -> Color(0xFFEDE9FE)
                }
            ) {
                Text(
                    text = patient.status,
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontSize = 10.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = when (patient.status) {
                            "Active" -> Color(0xFF15803D)
                            "Follow-up" -> Color(0xFFB45309)
                            else -> Color(0xFF6D28D9)
                        }
                    ),
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = null,
                tint = NeurovaTextHint,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

@Composable
fun PatientOverviewScreen(
    patientName: String = "Sneha Kapoor",
    patientAge: Int = 19,
    patientGender: String = "Female",
    clientId: String = "NV-2025-0187",
    onNavigateToAssessments: () -> Unit,
    onNavigateToSessionNotes: () -> Unit,
    onNavigateToTherapyPlan: () -> Unit,
    onNavigateToChat: () -> Unit,
    onScheduleSession: () -> Unit,
    onBack: () -> Unit
) {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Overview", "Assessments", "Sessions", "Notes")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(NeurovaCream)
            .statusBarsPadding()
            .padding(horizontal = 20.dp)
            .verticalScroll(rememberScrollState())
            .padding(bottom = 60.dp)
    ) {
        NeurovaTopBar(
            title = "Patient Overview",
            onBackClick = onBack
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Patient Header Card (matching page 13 screenshot 3)
        Surface(
            shape = CardShape,
            color = Color.White,
            border = androidx.compose.foundation.BorderStroke(1.dp, NeurovaBorder),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(60.dp)
                            .background(NeurovaPeach, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "👩", fontSize = 32.sp)
                    }

                    Spacer(modifier = Modifier.width(14.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = patientName,
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = NeurovaNavy
                                )
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Surface(shape = PillShape, color = Color(0xFFDCFCE7)) {
                                Text(
                                    text = "Active",
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = Color(0xFF15803D),
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold
                                    ),
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                )
                            }
                        }
                        Text(
                            text = "$patientAge yrs • $patientGender",
                            style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextSecondary)
                        )
                        Text(
                            text = "Patient ID: $clientId",
                            style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextHint, fontSize = 11.sp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Tabs (Overview, Assessments, Sessions, Notes)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    tabs.forEachIndexed { index, tab ->
                        val isSelected = selectedTab == index
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .clickable {
                                    selectedTab = index
                                    if (tab == "Assessments") onNavigateToAssessments()
                                    if (tab == "Notes") onNavigateToSessionNotes()
                                }
                                .padding(vertical = 4.dp)
                        ) {
                            Text(
                                text = tab,
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                    color = if (isSelected) NeurovaNavy else NeurovaTextSecondary
                                )
                            )
                            if (isSelected) {
                                Spacer(modifier = Modifier.height(4.dp))
                                Box(modifier = Modifier.size(24.dp, 2.5.dp).background(NeurovaNavy, PillShape))
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Quick Clinical Stats (Primary Concern, Current Status, Duration)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            PatientStatBox(icon = "🧠", title = "Anxiety", label = "Primary Concern", modifier = Modifier.weight(1f))
            PatientStatBox(icon = "📊", title = "Moderate", label = "Current Status", modifier = Modifier.weight(1f))
            PatientStatBox(icon = "📅", title = "3 months", label = "Since First Visit", modifier = Modifier.weight(1f))
        }

        Spacer(modifier = Modifier.height(20.dp))

        // About Sections Card
        Surface(
            shape = CardShape,
            color = Color.White,
            border = androidx.compose.foundation.BorderStroke(1.dp, NeurovaBorder),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(text = "About", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = NeurovaNavy))
                Spacer(modifier = Modifier.height(12.dp))

                AboutRowItem(icon = Icons.Outlined.Person, title = "Personal Details", subtitle = "Undergraduate student, living with family")
                Spacer(modifier = Modifier.height(10.dp))
                AboutRowItem(icon = Icons.Outlined.Phone, title = "Contact Information", subtitle = "+91 98111 00001 • sneha@neurova.demo")
                Spacer(modifier = Modifier.height(10.dp))
                AboutRowItem(icon = Icons.Outlined.FamilyRestroom, title = "Family Background", subtitle = "Supportive family, high academic expectations")
                Spacer(modifier = Modifier.height(10.dp))
                AboutRowItem(icon = Icons.Outlined.Healing, title = "Previous Therapy", subtitle = "First-time counselling on Neurova platform")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Recent Activity Card
        Surface(
            shape = CardShape,
            color = Color.White,
            border = androidx.compose.foundation.BorderStroke(1.dp, NeurovaBorder),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(text = "Recent Activity", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = NeurovaNavy))
                Spacer(modifier = Modifier.height(12.dp))

                RecentActivityItem("12 Jun 2025", "PHQ-9 Assessment", onNavigateToAssessments)
                Spacer(modifier = Modifier.height(10.dp))
                RecentActivityItem("10 Jun 2025", "Follow-up Session", onNavigateToSessionNotes)
                Spacer(modifier = Modifier.height(10.dp))
                RecentActivityItem("05 Jun 2025", "Check-in Response", onNavigateToAssessments)
                Spacer(modifier = Modifier.height(10.dp))
                RecentActivityItem("28 May 2025", "GAD-7 Assessment", onNavigateToAssessments)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Action Buttons: Schedule Session & Message
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(
                onClick = onScheduleSession,
                shape = PillShape,
                colors = ButtonDefaults.buttonColors(containerColor = NeurovaNavy),
                modifier = Modifier
                    .weight(1f)
                    .height(50.dp)
            ) {
                Text("Schedule Session", fontWeight = FontWeight.Bold)
            }

            OutlinedButton(
                onClick = onNavigateToChat,
                shape = PillShape,
                border = androidx.compose.foundation.BorderStroke(1.dp, NeurovaNavy),
                modifier = Modifier
                    .weight(1f)
                    .height(50.dp)
            ) {
                Text("Message", color = NeurovaNavy, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun PatientStatBox(
    icon: String,
    title: String,
    label: String,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = CardShape,
        color = Color.White,
        border = androidx.compose.foundation.BorderStroke(1.dp, NeurovaBorder),
        modifier = modifier
    ) {
        Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(text = icon, fontSize = 20.sp)
            Spacer(modifier = Modifier.height(6.dp))
            Text(text = title, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold, color = NeurovaNavy))
            Text(text = label, style = MaterialTheme.typography.bodySmall.copy(fontSize = 9.sp, color = NeurovaTextSecondary))
        }
    }
}

@Composable
fun AboutRowItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String
) {
    Row(verticalAlignment = Alignment.Top) {
        Icon(imageVector = icon, contentDescription = null, tint = NeurovaNavy, modifier = Modifier.size(18.dp))
        Spacer(modifier = Modifier.width(10.dp))
        Column {
            Text(text = title, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold, color = NeurovaNavy))
            Text(text = subtitle, style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextSecondary))
        }
    }
}

@Composable
fun RecentActivityItem(
    date: String,
    title: String,
    onViewClick: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = date,
                modifier = Modifier.width(76.dp),
                style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextHint, fontSize = 11.sp)
            )
            Text(text = title, style = MaterialTheme.typography.bodyMedium.copy(color = NeurovaNavy, fontWeight = FontWeight.Medium))
        }
        Text(
            text = "View",
            style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTeal, fontWeight = FontWeight.Bold),
            modifier = Modifier.clickable(onClick = onViewClick)
        )
    }
}
