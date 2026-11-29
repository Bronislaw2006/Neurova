package com.neurova.ui.admin

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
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
import com.neurova.domain.model.AssessmentType
import com.neurova.domain.model.User
import com.neurova.domain.model.VerificationStatus
import com.neurova.domain.repository.AdminDashboardStats
import com.neurova.ui.components.*
import com.neurova.ui.theme.*

@Composable
fun AdminDashboardScreen(
    stats: AdminDashboardStats,
    onNavigateToUsers: () -> Unit,
    onNavigateToProfessionals: () -> Unit,
    onNavigateToAssessments: () -> Unit,
    onLogout: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(NeurovaCream)
            .statusBarsPadding()
            .padding(horizontal = 20.dp)
            .verticalScroll(rememberScrollState())
            .padding(bottom = 90.dp)
    ) {
        // Top Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(text = "NEUROVA Admin Portal", style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTeal, fontWeight = FontWeight.Bold))
                Text(
                    text = "Platform Overview",
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        color = NeurovaNavy
                    )
                )
            }

            IconButton(
                onClick = onLogout,
                modifier = Modifier
                    .size(40.dp)
                    .background(Color(0xFFFEF2F2), CircleShape)
                    .border(1.dp, Color(0xFFFECACA), CircleShape)
            ) {
                Icon(Icons.Outlined.ExitToApp, contentDescription = "Logout", tint = Color(0xFFDC2626))
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // 6 Metrics Grid
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            AdminMetricCard(title = "Total Users", count = stats.totalUsers.toString(), icon = "👥", color = NeurovaNavy, modifier = Modifier.weight(1f), onClick = onNavigateToUsers)
            AdminMetricCard(title = "Active Users", count = stats.activeUsers.toString(), icon = "🟢", color = NeurovaSuccess, modifier = Modifier.weight(1f), onClick = onNavigateToUsers)
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            AdminMetricCard(title = "Professionals", count = stats.totalProfessionals.toString(), icon = "👩‍⚕️", color = NeurovaTeal, modifier = Modifier.weight(1f), onClick = onNavigateToProfessionals)
            AdminMetricCard(title = "Pending Verification", count = stats.pendingVerifications.toString(), icon = "⏳", color = Color(0xFFF59E0B), modifier = Modifier.weight(1f), onClick = onNavigateToProfessionals)
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            AdminMetricCard(title = "Assessments Taken", count = stats.totalAssessmentsTaken.toString(), icon = "📊", color = NeurovaNavyLight, modifier = Modifier.weight(1f), onClick = onNavigateToAssessments)
            AdminMetricCard(title = "Appointments", count = stats.totalAppointments.toString(), icon = "📅", color = NeurovaSage, modifier = Modifier.weight(1f), onClick = {})
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Quick Admin Actions
        Text(text = "Quick Management", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = NeurovaNavy))
        Spacer(modifier = Modifier.height(12.dp))

        NeurovaCard(onClick = onNavigateToProfessionals, backgroundColor = Color.White) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "🛡️", fontSize = 24.sp)
                Spacer(modifier = Modifier.width(14.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(text = "Professional Credential Verifications", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = NeurovaNavy))
                    Text(text = "${stats.pendingVerifications} professionals pending clinical review", style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextSecondary))
                }
                Icon(Icons.Default.ChevronRight, contentDescription = null, tint = NeurovaTextHint)
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        NeurovaCard(onClick = onNavigateToUsers, backgroundColor = Color.White) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "👤", fontSize = 24.sp)
                Spacer(modifier = Modifier.width(14.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(text = "User Directory & Safety Controls", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = NeurovaNavy))
                    Text(text = "Manage accounts, activation and audit logs", style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextSecondary))
                }
                Icon(Icons.Default.ChevronRight, contentDescription = null, tint = NeurovaTextHint)
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        NeurovaCard(onClick = onNavigateToAssessments, backgroundColor = Color.White) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "📝", fontSize = 24.sp)
                Spacer(modifier = Modifier.width(14.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(text = "Assessment Engine & Question Banks", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = NeurovaNavy))
                    Text(text = "Manage PHQ-9, GAD-7, PCL-5, ISI scoring rules", style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextSecondary))
                }
                Icon(Icons.Default.ChevronRight, contentDescription = null, tint = NeurovaTextHint)
            }
        }
    }
}

@Composable
fun AdminMetricCard(
    title: String,
    count: String,
    icon: String,
    color: Color,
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
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = title, style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextSecondary, fontSize = 11.sp), maxLines = 1)
                Text(text = icon, fontSize = 16.sp)
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = count,
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    color = color
                )
            )
        }
    }
}

@Composable
fun AdminUsersScreen(
    users: List<User>,
    onToggleActive: (String, Boolean) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    var searchQuery by remember { mutableStateOf("") }
    val filtered = remember(searchQuery, users) {
        users.filter { it.fullName.contains(searchQuery, ignoreCase = true) || it.email.contains(searchQuery, ignoreCase = true) }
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
            title = "User Management",
            onBackClick = onBack
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = { Text("Search users by name or email...", style = MaterialTheme.typography.bodyMedium.copy(color = NeurovaTextHint)) },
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

        Spacer(modifier = Modifier.height(16.dp))

        filtered.forEach { user ->
            Surface(
                shape = CardShape,
                color = Color.White,
                border = androidx.compose.foundation.BorderStroke(1.dp, NeurovaBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(46.dp)
                            .background(NeurovaPeach, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "👤", fontSize = 22.sp)
                    }

                    Spacer(modifier = Modifier.width(14.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = user.fullName, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = NeurovaNavy))
                        Text(text = user.email, style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextSecondary))
                        Text(text = "${user.gender} • ${user.age} yrs • ${user.location}", style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextHint, fontSize = 11.sp))
                    }

                    Switch(
                        checked = user.isActive,
                        onCheckedChange = { onToggleActive(user.id, it) },
                        colors = SwitchDefaults.colors(checkedThumbColor = NeurovaNavy, checkedTrackColor = NeurovaSageLight)
                    )
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
fun AdminProfessionalsScreen(
    professionals: List<User>,
    onUpdateStatus: (String, VerificationStatus) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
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
            title = "Professional Verifications",
            onBackClick = onBack
        )

        Spacer(modifier = Modifier.height(10.dp))

        professionals.forEach { prof ->
            Surface(
                shape = CardShape,
                color = Color.White,
                border = androidx.compose.foundation.BorderStroke(1.dp, NeurovaBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(50.dp)
                                .background(NeurovaSageLight, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = "👩‍⚕️", fontSize = 24.sp)
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(text = prof.fullName, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = NeurovaNavy))
                            Text(text = prof.qualification.ifEmpty { "Clinical Psychologist" }, style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextSecondary))
                            Text(text = "Reg No: ${prof.registrationNumber.ifEmpty { "RCI-MH-2022-819" }}", style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextHint, fontSize = 11.sp))
                        }
                        Surface(
                            shape = PillShape,
                            color = when (prof.verificationStatus) {
                                VerificationStatus.VERIFIED -> Color(0xFFDCFCE7)
                                VerificationStatus.PENDING -> Color(0xFFFEF3C7)
                                else -> Color(0xFFFEE2E2)
                            }
                        ) {
                            Text(
                                text = prof.verificationStatus.name,
                                style = MaterialTheme.typography.bodySmall.copy(
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = when (prof.verificationStatus) {
                                        VerificationStatus.VERIFIED -> Color(0xFF15803D)
                                        VerificationStatus.PENDING -> Color(0xFFB45309)
                                        else -> Color(0xFFB91C1C)
                                    }
                                ),
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = { onUpdateStatus(prof.id, VerificationStatus.VERIFIED) },
                            colors = ButtonDefaults.buttonColors(containerColor = NeurovaSage),
                            shape = PillShape,
                            modifier = Modifier
                                .weight(1f)
                                .height(38.dp)
                        ) {
                            Text("Verify", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }

                        Button(
                            onClick = { onUpdateStatus(prof.id, VerificationStatus.REJECTED) },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEF4444)),
                            shape = PillShape,
                            modifier = Modifier
                                .weight(1f)
                                .height(38.dp)
                        ) {
                            Text("Reject", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }

                        OutlinedButton(
                            onClick = { onUpdateStatus(prof.id, VerificationStatus.SUSPENDED) },
                            shape = PillShape,
                            modifier = Modifier
                                .weight(1f)
                                .height(38.dp)
                        ) {
                            Text("Suspend", fontSize = 12.sp)
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
fun AdminAssessmentsScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val assessments = AssessmentType.values().toList()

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
            title = "Assessment Definitions",
            onBackClick = onBack
        )

        Spacer(modifier = Modifier.height(10.dp))

        assessments.forEach { assessment ->
            var isEnabled by remember { mutableStateOf(true) }
            Surface(
                shape = CardShape,
                color = Color.White,
                border = androidx.compose.foundation.BorderStroke(1.dp, NeurovaBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = assessment.title, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = NeurovaNavy))
                        Text(text = "${assessment.questionCount} Questions • Max score ${assessment.maxScore}", style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextSecondary))
                        Text(text = "Category: ${assessment.category.displayName}", style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTeal, fontSize = 11.sp, fontWeight = FontWeight.SemiBold))
                    }
                    Switch(
                        checked = isEnabled,
                        onCheckedChange = { isEnabled = it },
                        colors = SwitchDefaults.colors(checkedThumbColor = NeurovaNavy)
                    )
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}
