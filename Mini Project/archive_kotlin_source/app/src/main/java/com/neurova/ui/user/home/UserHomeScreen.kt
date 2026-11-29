package com.neurova.ui.user.home

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.neurova.domain.model.*
import com.neurova.ui.components.*
import com.neurova.ui.theme.*

@Composable
fun UserHomeScreen(
    user: User,
    todayMood: MoodEntry?,
    upcomingAppointment: Appointment?,
    onMoodSelected: (MoodType) -> Unit,
    onNavigateToCheckIn: () -> Unit,
    onNavigateToAssessments: () -> Unit,
    onNavigateToAiGuide: () -> Unit,
    onNavigateToAppointments: () -> Unit,
    onNavigateToMoodCalendar: () -> Unit,
    onNavigateToTrends: () -> Unit,
    onNavigateToNotifications: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(NeurovaCream)
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(bottom = 90.dp)
    ) {
        // Top Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(NeurovaPeach)
                        .border(1.5.dp, NeurovaPeachDark.copy(alpha = 0.4f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "👩",
                        fontSize = 24.sp
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = "Good morning,",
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
                        text = "Mon, 12 Feb",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = NeurovaTextSecondary,
                            fontSize = 11.sp
                        )
                    )
                }
            }

            IconButton(
                onClick = onNavigateToNotifications,
                modifier = Modifier
                    .size(42.dp)
                    .background(Color.White, CircleShape)
                    .border(1.dp, NeurovaBorder, CircleShape)
            ) {
                Box {
                    Icon(
                        imageVector = Icons.Outlined.Notifications,
                        contentDescription = "Notifications",
                        tint = NeurovaNavy
                    )
                    // Unread badge dot
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .background(Color(0xFFEF4444), CircleShape)
                            .align(Alignment.TopEnd)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Serene Quote Card (matching page 3 screenshot 2)
        Surface(
            shape = RoundedCornerShape(22.dp),
            color = NeurovaPeach.copy(alpha = 0.7f),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFFBD38D).copy(alpha = 0.5f)),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "“",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = NeurovaSage,
                        lineHeight = 16.sp
                    )
                    Text(
                        text = "A small step today\nfor a calmer tomorrow.",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.SemiBold,
                            color = NeurovaNavy
                        )
                    )
                }
                Box(
                    modifier = Modifier
                        .size(76.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(
                            brush = Brush.verticalGradient(
                                listOf(Color(0xFFFEEBC8), Color(0xFFFBD38D))
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    BotanicalEmblem(modifier = Modifier.size(50.dp), leafColor = NeurovaSage)
                }
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        // Today's Check-in
        Column(modifier = Modifier.padding(horizontal = 20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Today's Check-in",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        color = NeurovaNavy
                    )
                )
                Text(
                    text = "See All >",
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = NeurovaTeal,
                        fontWeight = FontWeight.SemiBold
                    ),
                    modifier = Modifier.clickable { onNavigateToMoodCalendar() }
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Surface(
                shape = CardShape,
                color = Color.White,
                border = androidx.compose.foundation.BorderStroke(1.dp, NeurovaBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    MoodSelector(
                        selectedMood = todayMood?.moodType,
                        onMoodSelected = { mood ->
                            onMoodSelected(mood)
                            onNavigateToCheckIn()
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Quick Access Row (Assessments, AI Guide, Appointments)
        Column(modifier = Modifier.padding(horizontal = 20.dp)) {
            Text(
                text = "Quick Access",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    color = NeurovaNavy
                )
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                QuickAccessCard(
                    title = "Assessments",
                    icon = Icons.Outlined.Assignment,
                    bgColor = NeurovaSageLight,
                    iconColor = NeurovaSage,
                    onClick = onNavigateToAssessments,
                    modifier = Modifier.weight(1f)
                )
                QuickAccessCard(
                    title = "AI Guide",
                    icon = Icons.Outlined.AutoAwesome,
                    bgColor = NeurovaLavender,
                    iconColor = NeurovaLavenderDark,
                    onClick = onNavigateToAiGuide,
                    modifier = Modifier.weight(1f)
                )
                QuickAccessCard(
                    title = "Appointments",
                    icon = Icons.Outlined.CalendarMonth,
                    bgColor = NeurovaSky,
                    iconColor = NeurovaSkyDark,
                    onClick = onNavigateToAppointments,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Upcoming Consultation Card if any
        if (upcomingAppointment != null) {
            Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                Text(
                    text = "Upcoming Session",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        color = NeurovaNavy
                    )
                )

                Spacer(modifier = Modifier.height(12.dp))

                NeurovaCard(
                    onClick = onNavigateToAppointments,
                    backgroundColor = Color.White
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(50.dp)
                                .background(NeurovaSageLight, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = "👩‍⚕️", fontSize = 24.sp)
                        }
                        Spacer(modifier = Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = upcomingAppointment.professionalName,
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = NeurovaNavy
                                )
                            )
                            Text(
                                text = "${upcomingAppointment.dateString} • ${upcomingAppointment.timeSlot}",
                                style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextSecondary)
                            )
                        }
                        Surface(
                            shape = PillShape,
                            color = NeurovaNavy
                        ) {
                            Text(
                                text = "Join",
                                style = MaterialTheme.typography.labelLarge.copy(
                                    color = Color.White,
                                    fontSize = 12.sp
                                ),
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }

        // Trends & Insights Shortcut Card
        Column(modifier = Modifier.padding(horizontal = 20.dp)) {
            NeurovaCard(
                onClick = onNavigateToTrends,
                backgroundColor = Color(0xFFF3F7F5),
                borderColor = NeurovaSageBorder
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Mood & Stress Trends",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontFamily = FontFamily.Serif,
                                fontWeight = FontWeight.Bold,
                                color = NeurovaNavy
                            )
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "View progress over weeks and track improvements.",
                            style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextSecondary)
                        )
                    }
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        tint = NeurovaNavy
                    )
                }
            }
        }
    }
}

@Composable
fun QuickAccessCard(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    bgColor: Color,
    iconColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = CardShape,
        color = Color.White,
        border = androidx.compose.foundation.BorderStroke(1.dp, NeurovaBorder),
        modifier = modifier
            .clip(CardShape)
            .clickable(onClick = onClick)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(vertical = 16.dp, horizontal = 8.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .background(bgColor, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = iconColor,
                    modifier = Modifier.size(22.dp)
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.bodySmall.copy(
                    fontWeight = FontWeight.SemiBold,
                    color = NeurovaNavy,
                    fontSize = 12.sp
                )
            )
        }
    }
}
