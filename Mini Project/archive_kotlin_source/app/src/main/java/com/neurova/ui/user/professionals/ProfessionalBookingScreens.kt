package com.neurova.ui.user.professionals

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
import com.neurova.domain.model.AppointmentType
import com.neurova.domain.model.User
import com.neurova.ui.components.*
import com.neurova.ui.theme.*

@Composable
fun ProfessionalDiscoveryScreen(
    professionals: List<User>,
    onSelectProfessional: (User) -> Unit,
    onOpenFilters: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedFilterChip by remember { mutableStateOf("All") }
    val filterChips = listOf("All", "Female", "Male", "Online", "In-person", "Nearby")

    val filteredList = remember(searchQuery, selectedFilterChip, professionals) {
        professionals.filter { prof ->
            val matchesQuery = prof.fullName.contains(searchQuery, ignoreCase = true) ||
                    prof.specialization.contains(searchQuery, ignoreCase = true) ||
                    prof.qualification.contains(searchQuery, ignoreCase = true)
            val matchesChip = when (selectedFilterChip) {
                "Female" -> prof.gender == "Female"
                "Male" -> prof.gender == "Male"
                "Online" -> prof.isOnline
                else -> true
            }
            matchesQuery && matchesChip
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
            title = "Search Psychologists",
            onBackClick = onBack,
            actions = {
                IconButton(onClick = onOpenFilters) {
                    Icon(Icons.Outlined.Tune, contentDescription = "Filters", tint = NeurovaNavy)
                }
            }
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Search Bar
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = { Text("Search name, issue or location...", style = MaterialTheme.typography.bodyMedium.copy(color = NeurovaTextHint)) },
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

        // Quick Filter Chips (matching page 9 screenshot 1)
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(filterChips) { chip ->
                val isSelected = selectedFilterChip == chip
                Surface(
                    shape = PillShape,
                    color = if (isSelected) NeurovaNavy else Color.White,
                    border = androidx.compose.foundation.BorderStroke(1.dp, if (isSelected) NeurovaNavy else NeurovaBorder),
                    modifier = Modifier.clickable { selectedFilterChip = chip }
                ) {
                    Text(
                        text = chip,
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

        // Professional Cards List
        filteredList.forEach { prof ->
            ProfessionalCardItem(
                professional = prof,
                onBookClick = { onSelectProfessional(prof) }
            )
            Spacer(modifier = Modifier.height(14.dp))
        }
    }
}

@Composable
fun ProfessionalCardItem(
    professional: User,
    onBookClick: () -> Unit
) {
    Surface(
        shape = CardShape,
        color = Color.White,
        border = androidx.compose.foundation.BorderStroke(1.dp, NeurovaBorder),
        modifier = Modifier
            .fillMaxWidth()
            .clip(CardShape)
            .clickable(onClick = onBookClick)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .clip(CircleShape)
                        .background(NeurovaSageLight)
                        .border(1.5.dp, NeurovaSageBorder, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = if (professional.gender == "Female") "👩‍⚕️" else "👨‍⚕️", fontSize = 28.sp)
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = professional.fullName,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = NeurovaNavy
                        )
                    )
                    Text(
                        text = professional.occupation.ifEmpty { "Clinical Psychologist" },
                        style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextSecondary)
                    )
                    Text(
                        text = "${professional.experienceYears}+ years experience",
                        style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextHint, fontSize = 11.sp)
                    )
                }

                IconButton(onClick = {}) {
                    Icon(Icons.Outlined.FavoriteBorder, contentDescription = "Favorite", tint = NeurovaTextSecondary)
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = "⭐ ${professional.rating}", style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold, color = NeurovaNavy))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = "(${professional.reviewCount}+ reviews)", style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextHint, fontSize = 11.sp))
                }

                Button(
                    onClick = onBookClick,
                    shape = PillShape,
                    colors = ButtonDefaults.buttonColors(containerColor = NeurovaNavy),
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 6.dp),
                    modifier = Modifier.height(38.dp)
                ) {
                    Text(text = "Book", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold, color = Color.White))
                }
            }
        }
    }
}

@Composable
fun ProfessionalProfileScreen(
    professional: User,
    onBookAppointment: () -> Unit,
    onSendMessage: () -> Unit,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(NeurovaCream)
            .statusBarsPadding()
            .padding(horizontal = 20.dp)
            .verticalScroll(rememberScrollState())
            .padding(bottom = 40.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            NeurovaTopBar(
                title = "Doctor Profile",
                onBackClick = onBack
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Profile Header Card (matching page 10 screenshot 1)
            Surface(
                shape = CardShape,
                color = Color.White,
                border = androidx.compose.foundation.BorderStroke(1.dp, NeurovaBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(90.dp)
                            .clip(CircleShape)
                            .background(NeurovaSageLight)
                            .border(2.dp, NeurovaSage, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = if (professional.gender == "Female") "👩‍⚕️" else "👨‍⚕️", fontSize = 42.sp)
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Text(
                        text = professional.fullName,
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.Bold,
                            color = NeurovaNavy
                        )
                    )

                    Text(
                        text = professional.occupation.ifEmpty { "Clinical Psychologist" },
                        style = MaterialTheme.typography.bodyMedium.copy(color = NeurovaTextSecondary)
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = "⭐ ${professional.rating}", style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold, color = NeurovaNavy))
                        Text(text = " (${professional.reviewCount})", style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextHint))
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Tags
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("Anxiety", "Depression", "Counselling").forEach { tag ->
                            Surface(shape = PillShape, color = NeurovaSageLight) {
                                Text(
                                    text = tag,
                                    style = MaterialTheme.typography.bodySmall.copy(color = NeurovaSage, fontWeight = FontWeight.SemiBold),
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = professional.bio.ifEmpty {
                            "Compassionate and evidence-based therapy to help you overcome challenges and build a healthier, happier life."
                        },
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = NeurovaTextSecondary,
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                            lineHeight = 22.sp
                        )
                    )
                }
            }
        }

        Column(modifier = Modifier.padding(top = 24.dp)) {
            NeurovaButton(
                text = "Book Appointment",
                onClick = onBookAppointment
            )

            Spacer(modifier = Modifier.height(10.dp))

            NeurovaOutlinedButton(
                text = "Message",
                onClick = onSendMessage
            )
        }
    }
}

@Composable
fun SelectDateTimeScreen(
    professional: User,
    onConfirmBooking: (String, String, AppointmentType) -> Unit,
    onBack: () -> Unit
) {
    var selectedDate by remember { mutableStateOf("Fri, 14 Feb 2025") }
    var selectedTimeSlot by remember { mutableStateOf("01:00 PM - 01:50 PM") }
    var consultationType by remember { mutableStateOf(AppointmentType.ONLINE) }

    val daysOfWeek = listOf(
        "Sun 10", "Mon 11", "Tue 12", "Wed 13", "Thu 14", "Fri 15", "Sat 16"
    )

    val timeSlots = listOf(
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

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(NeurovaCream)
            .statusBarsPadding()
            .padding(horizontal = 20.dp)
            .verticalScroll(rememberScrollState())
            .padding(bottom = 40.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            NeurovaTopBar(
                title = "Select Date & Time",
                onBackClick = onBack
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "February 2025",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    color = NeurovaNavy
                )
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Horizontal week selector (matching page 10 screenshot 3)
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(daysOfWeek) { dayLabel ->
                    val isSelected = selectedDate.contains(dayLabel.takeLast(2))
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = if (isSelected) NeurovaNavy else Color.White,
                        border = androidx.compose.foundation.BorderStroke(1.dp, if (isSelected) NeurovaNavy else NeurovaBorder),
                        modifier = Modifier.clickable {
                            selectedDate = "Fri, ${dayLabel.takeLast(2)} Feb 2025"
                        }
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                        ) {
                            Text(
                                text = dayLabel.take(3),
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = if (isSelected) Color.White.copy(alpha = 0.8f) else NeurovaTextSecondary
                                )
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = dayLabel.takeLast(2),
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = if (isSelected) Color.White else NeurovaNavy
                                )
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Consultation Mode Switcher
            Text(
                text = "Consultation Type",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = NeurovaNavy
                )
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Surface(
                    shape = PillShape,
                    color = if (consultationType == AppointmentType.ONLINE) NeurovaNavy else Color.White,
                    border = androidx.compose.foundation.BorderStroke(1.dp, if (consultationType == AppointmentType.ONLINE) NeurovaNavy else NeurovaBorder),
                    modifier = Modifier
                        .weight(1f)
                        .clickable { consultationType = AppointmentType.ONLINE }
                ) {
                    Row(
                        modifier = Modifier.padding(vertical = 10.dp, horizontal = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Videocam,
                            contentDescription = null,
                            tint = if (consultationType == AppointmentType.ONLINE) Color.White else NeurovaNavy,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Video Call",
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = if (consultationType == AppointmentType.ONLINE) Color.White else NeurovaNavy
                            )
                        )
                    }
                }

                Surface(
                    shape = PillShape,
                    color = if (consultationType == AppointmentType.IN_PERSON) NeurovaNavy else Color.White,
                    border = androidx.compose.foundation.BorderStroke(1.dp, if (consultationType == AppointmentType.IN_PERSON) NeurovaNavy else NeurovaBorder),
                    modifier = Modifier
                        .weight(1f)
                        .clickable { consultationType = AppointmentType.IN_PERSON }
                ) {
                    Row(
                        modifier = Modifier.padding(vertical = 10.dp, horizontal = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.LocationOn,
                            contentDescription = null,
                            tint = if (consultationType == AppointmentType.IN_PERSON) Color.White else NeurovaNavy,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "In-Person",
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = if (consultationType == AppointmentType.IN_PERSON) Color.White else NeurovaNavy
                            )
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Available Time Slots Grid (matching page 10 screenshot 3)
            Text(
                text = "Available Time Slots",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = NeurovaNavy
                )
            )

            Spacer(modifier = Modifier.height(12.dp))

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                timeSlots.chunked(2).forEach { rowSlots ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        rowSlots.forEach { slot ->
                            val isSelected = selectedTimeSlot == slot
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = if (isSelected) NeurovaNavy else Color.White,
                                border = androidx.compose.foundation.BorderStroke(1.dp, if (isSelected) NeurovaNavy else NeurovaBorder),
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { selectedTimeSlot = slot }
                            ) {
                                Box(
                                    modifier = Modifier.padding(vertical = 12.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = slot.take(8),
                                        style = MaterialTheme.typography.bodyMedium.copy(
                                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                            color = if (isSelected) Color.White else NeurovaNavy
                                        )
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        NeurovaButton(
            text = "Confirm Appointment",
            onClick = {
                onConfirmBooking(selectedDate, selectedTimeSlot, consultationType)
            }
        )
    }
}

@Composable
fun AppointmentConfirmedScreen(
    appointment: Appointment,
    onViewAppointment: () -> Unit,
    onBackToHome: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(NeurovaCream)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(24.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Spacer(modifier = Modifier.height(10.dp))

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    modifier = Modifier
                        .size(90.dp)
                        .background(NeurovaSageLight, CircleShape)
                        .border(3.dp, NeurovaSage, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = "Success",
                        tint = NeurovaSage,
                        modifier = Modifier.size(50.dp)
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "Appointment Confirmed",
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        color = NeurovaNavy
                    )
                )

                Text(
                    text = "Your session has been successfully booked.",
                    style = MaterialTheme.typography.bodyMedium.copy(color = NeurovaTextSecondary)
                )

                Spacer(modifier = Modifier.height(28.dp))

                // Appointment detail card (matching page 10 screenshot 4)
                Surface(
                    shape = CardShape,
                    color = Color.White,
                    border = androidx.compose.foundation.BorderStroke(1.dp, NeurovaBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(52.dp)
                                    .background(NeurovaSageLight, CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(text = "👩‍⚕️", fontSize = 24.sp)
                            }
                            Spacer(modifier = Modifier.width(14.dp))
                            Column {
                                Text(
                                    text = appointment.professionalName,
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = NeurovaNavy
                                    )
                                )
                                Text(
                                    text = appointment.professionalTitle,
                                    style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextSecondary)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))
                        HorizontalDivider(color = NeurovaBorder)
                        Spacer(modifier = Modifier.height(16.dp))

                        DetailRow(icon = Icons.Outlined.CalendarToday, label = appointment.dateString)
                        Spacer(modifier = Modifier.height(10.dp))
                        DetailRow(icon = Icons.Outlined.Schedule, label = appointment.timeSlot)
                        Spacer(modifier = Modifier.height(10.dp))
                        DetailRow(icon = Icons.Outlined.Videocam, label = appointment.type.displayName)
                    }
                }
            }

            Column(modifier = Modifier.fillMaxWidth()) {
                NeurovaButton(
                    text = "View Appointment",
                    onClick = onViewAppointment
                )

                Spacer(modifier = Modifier.height(10.dp))

                NeurovaOutlinedButton(
                    text = "Back to Home",
                    onClick = onBackToHome
                )
            }
        }
    }
}

@Composable
fun DetailRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(imageVector = icon, contentDescription = null, tint = NeurovaNavy, modifier = Modifier.size(18.dp))
        Spacer(modifier = Modifier.width(10.dp))
        Text(text = label, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium, color = NeurovaNavy))
    }
}

@Composable
fun AppointmentDetailsScreen(
    appointment: Appointment,
    onJoinConsultation: () -> Unit,
    onReschedule: () -> Unit,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(NeurovaCream)
            .statusBarsPadding()
            .padding(horizontal = 20.dp)
            .verticalScroll(rememberScrollState())
            .padding(bottom = 40.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            NeurovaTopBar(
                title = "Appointment Details",
                onBackClick = onBack
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Professional Card (matching page 11 screenshot 1)
            Surface(
                shape = CardShape,
                color = Color.White,
                border = androidx.compose.foundation.BorderStroke(1.dp, NeurovaBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(60.dp)
                            .background(NeurovaSageLight, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "👩‍⚕️", fontSize = 28.sp)
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text(
                            text = appointment.professionalName,
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = NeurovaNavy
                            )
                        )
                        Text(
                            text = appointment.professionalTitle,
                            style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextSecondary)
                        )
                        Text(
                            text = "PhD, M.Phil | 8+ years exp.",
                            style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextHint, fontSize = 11.sp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Surface(
                shape = CardShape,
                color = Color.White,
                border = androidx.compose.foundation.BorderStroke(1.dp, NeurovaBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(verticalAlignment = Alignment.Top) {
                        Icon(Icons.Outlined.CalendarToday, contentDescription = null, tint = NeurovaNavy, modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(text = "Date & Time", style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextSecondary))
                            Text(text = "${appointment.dateString}\n${appointment.timeSlot}", style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold, color = NeurovaNavy))
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(verticalAlignment = Alignment.Top) {
                        Icon(Icons.Outlined.Videocam, contentDescription = null, tint = NeurovaNavy, modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(text = "Type", style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextSecondary))
                            Text(text = appointment.type.displayName, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold, color = NeurovaNavy))
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(verticalAlignment = Alignment.Top) {
                        Icon(Icons.Outlined.Notes, contentDescription = null, tint = NeurovaNavy, modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(text = "Notes", style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextSecondary))
                            Text(text = appointment.notes, style = MaterialTheme.typography.bodyMedium.copy(color = NeurovaTextPrimary))
                        }
                    }
                }
            }
        }

        Column(modifier = Modifier.padding(top = 24.dp)) {
            NeurovaButton(
                text = "Join Consultation",
                onClick = onJoinConsultation
            )

            Spacer(modifier = Modifier.height(10.dp))

            NeurovaOutlinedButton(
                text = "Reschedule",
                onClick = onReschedule
            )
        }
    }
}
