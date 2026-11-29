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
import com.neurova.domain.model.*
import com.neurova.ui.components.*
import com.neurova.ui.theme.*

@Composable
fun PatientInsightsScreen(
    patientName: String = "Sneha Kapoor",
    onBack: () -> Unit
) {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("PHQ-9", "GAD-7", "Mood", "Sleep")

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
            title = "Assessments & Insights",
            subtitle = patientName,
            onBackClick = onBack
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Tabs
        Surface(
            shape = PillShape,
            color = Color.White,
            border = androidx.compose.foundation.BorderStroke(1.dp, NeurovaBorder),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(4.dp)
            ) {
                tabs.forEachIndexed { idx, tab ->
                    val isSelected = selectedTab == idx
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(PillShape)
                            .background(if (isSelected) NeurovaNavy else Color.Transparent)
                            .clickable { selectedTab = idx }
                            .padding(vertical = 8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = tab,
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontWeight = FontWeight.SemiBold,
                                color = if (isSelected) Color.White else NeurovaTextSecondary
                            )
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // PHQ-9 Score Card (matching page 13 screenshot 4)
        NeurovaCard(backgroundColor = Color.White) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = "PHQ-9 Score", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = NeurovaNavy))
                Surface(shape = PillShape, color = Color(0xFFFEF3C7)) {
                    Text(text = "Moderate (14)", style = MaterialTheme.typography.bodySmall.copy(color = Color(0xFFB45309), fontWeight = FontWeight.Bold), modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp))
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            SimpleLineTrendChart(
                labels = listOf("Mar", "Apr", "May", "Jun"),
                series1 = listOf(18f, 16f, 15f, 14f),
                series1Color = Color(0xFFEF4444)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // GAD-7 Score Card
        NeurovaCard(backgroundColor = Color.White) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = "GAD-7 Score", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = NeurovaNavy))
                Surface(shape = PillShape, color = Color(0xFFDCFCE7)) {
                    Text(text = "Mild (8)", style = MaterialTheme.typography.bodySmall.copy(color = Color(0xFF15803D), fontWeight = FontWeight.Bold), modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp))
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            SimpleLineTrendChart(
                labels = listOf("Mar", "Apr", "May", "Jun"),
                series1 = listOf(16f, 12f, 10f, 8f),
                series1Color = NeurovaTeal
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Clinical links
        InsightLinkRow(icon = "📈", title = "Mood Trends")
        Spacer(modifier = Modifier.height(10.dp))
        InsightLinkRow(icon = "🌙", title = "Sleep Patterns")
        Spacer(modifier = Modifier.height(10.dp))
        InsightLinkRow(icon = "📋", title = "Self-Reported Concerns")
    }
}

@Composable
fun InsightLinkRow(icon: String, title: String) {
    Surface(
        shape = CardShape,
        color = Color.White,
        border = androidx.compose.foundation.BorderStroke(1.dp, NeurovaBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = icon, fontSize = 20.sp)
                Spacer(modifier = Modifier.width(12.dp))
                Text(text = title, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold, color = NeurovaNavy))
            }
            Text(text = "View", style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTeal, fontWeight = FontWeight.Bold))
        }
    }
}

@Composable
fun SessionNotesScreen(
    note: SessionNote,
    onSaveDraft: (SessionNote) -> Unit,
    onSaveSession: (SessionNote) -> Unit,
    onBack: () -> Unit
) {
    var subjective by remember { mutableStateOf(note.subjective) }
    var objective by remember { mutableStateOf(note.objective) }
    var assessment by remember { mutableStateOf(note.assessment) }
    var plan by remember { mutableStateOf(note.plan) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(NeurovaCream)
            .statusBarsPadding()
            .padding(horizontal = 20.dp)
            .verticalScroll(rememberScrollState())
            .padding(bottom = 60.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            NeurovaTopBar(
                title = "Session Notes",
                onBackClick = onBack
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Patient Header Card (matching page 14 screenshot 2)
            Surface(
                shape = CardShape,
                color = Color.White,
                border = androidx.compose.foundation.BorderStroke(1.dp, NeurovaBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = note.patientName, style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, color = NeurovaNavy))
                    Text(text = "${note.patientAge} yrs • Follow-up", style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextSecondary))
                    Text(text = "${note.dateDisplay} | ${note.timeDisplay} | ${note.type}", style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextHint, fontSize = 11.sp))
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Key Themes Chips (matching page 16 screenshot 2)
            Text(text = "Key Themes", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold, color = NeurovaNavy))
            Spacer(modifier = Modifier.height(8.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                note.keyThemes.forEach { theme ->
                    Surface(shape = PillShape, color = Color(0xFFFEE2E2)) {
                        Text(
                            text = theme,
                            style = MaterialTheme.typography.bodySmall.copy(color = Color(0xFF991B1B), fontWeight = FontWeight.SemiBold),
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // SOAP Note Sections
            SoapNoteField(label = "Subjective (S)", value = subjective, onValueChange = { subjective = it })
            Spacer(modifier = Modifier.height(12.dp))
            SoapNoteField(label = "Objective (O)", value = objective, onValueChange = { objective = it })
            Spacer(modifier = Modifier.height(12.dp))
            SoapNoteField(label = "Assessment", value = assessment, onValueChange = { assessment = it })
            Spacer(modifier = Modifier.height(12.dp))
            SoapNoteField(label = "Plan", value = plan, onValueChange = { plan = it })
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Save buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedButton(
                onClick = { onSaveDraft(note.copy(subjective = subjective, objective = objective, assessment = assessment, plan = plan, isDraft = true)) },
                shape = PillShape,
                border = androidx.compose.foundation.BorderStroke(1.dp, NeurovaNavy),
                modifier = Modifier
                    .weight(1f)
                    .height(50.dp)
            ) {
                Text("Save as Draft", color = NeurovaNavy, fontWeight = FontWeight.Bold)
            }

            Button(
                onClick = { onSaveSession(note.copy(subjective = subjective, objective = objective, assessment = assessment, plan = plan, isDraft = false)) },
                shape = PillShape,
                colors = ButtonDefaults.buttonColors(containerColor = NeurovaNavy),
                modifier = Modifier
                    .weight(1f)
                    .height(50.dp)
            ) {
                Text("Save Session", fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun SoapNoteField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit
) {
    Column {
        Text(text = label, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold, color = NeurovaNavy))
        Spacer(modifier = Modifier.height(6.dp))
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedBorderColor = NeurovaNavy,
                unfocusedBorderColor = NeurovaBorder
            ),
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 72.dp)
        )
    }
}

@Composable
fun TherapyPlanScreen(
    plan: SupportPlan,
    onUpdatePlan: (SupportPlan) -> Unit,
    onBack: () -> Unit
) {
    var goals by remember { mutableStateOf(plan.goals) }
    var interventions by remember { mutableStateOf(plan.interventions) }
    var nextReviewDate by remember { mutableStateOf(plan.nextReviewDate) }
    var additionalNotes by remember { mutableStateOf(plan.additionalNotes) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(NeurovaCream)
            .statusBarsPadding()
            .padding(horizontal = 20.dp)
            .verticalScroll(rememberScrollState())
            .padding(bottom = 60.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            NeurovaTopBar(
                title = "Therapy Plan",
                subtitle = plan.patientName,
                onBackClick = onBack
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Goals section (matching page 15 screenshot 1)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = "Goals", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = NeurovaNavy))
                Text(text = "+ Add Goal", style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTeal, fontWeight = FontWeight.Bold), modifier = Modifier.clickable {
                    goals = goals + GoalItem("g_${goals.size + 1}", "New Therapy Goal", false)
                })
            }

            Spacer(modifier = Modifier.height(8.dp))

            goals.forEachIndexed { index, goal ->
                PlanCheckboxRow(
                    title = goal.title,
                    checked = goal.isCompleted,
                    onCheckedChange = { checked ->
                        goals = goals.toMutableList().also { it[index] = goal.copy(isCompleted = checked) }
                    }
                )
                Spacer(modifier = Modifier.height(6.dp))
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Interventions section
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = "Interventions", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = NeurovaNavy))
                Text(text = "+ Add Intervention", style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTeal, fontWeight = FontWeight.Bold), modifier = Modifier.clickable {
                    interventions = interventions + InterventionItem("i_${interventions.size + 1}", "New Intervention Technique", false)
                })
            }

            Spacer(modifier = Modifier.height(8.dp))

            interventions.forEachIndexed { index, item ->
                PlanCheckboxRow(
                    title = item.title,
                    checked = item.isCompleted,
                    onCheckedChange = { checked ->
                        interventions = interventions.toMutableList().also { it[index] = item.copy(isCompleted = checked) }
                    }
                )
                Spacer(modifier = Modifier.height(6.dp))
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Next Review Date
            Text(text = "Next Review", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold, color = NeurovaNavy))
            Spacer(modifier = Modifier.height(6.dp))
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color.White,
                border = androidx.compose.foundation.BorderStroke(1.dp, NeurovaBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = nextReviewDate, style = MaterialTheme.typography.bodyMedium.copy(color = NeurovaNavy, fontWeight = FontWeight.Medium))
                    Icon(Icons.Outlined.CalendarToday, contentDescription = null, tint = NeurovaNavy, modifier = Modifier.size(18.dp))
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(text = "Additional notes", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold, color = NeurovaNavy))
            Spacer(modifier = Modifier.height(6.dp))
            OutlinedTextField(
                value = additionalNotes,
                onValueChange = { additionalNotes = it },
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedBorderColor = NeurovaNavy,
                    unfocusedBorderColor = NeurovaBorder
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(90.dp)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        NeurovaButton(
            text = "Update Plan",
            onClick = {
                onUpdatePlan(plan.copy(goals = goals, interventions = interventions, nextReviewDate = nextReviewDate, additionalNotes = additionalNotes))
            }
        )
    }
}

@Composable
fun PlanCheckboxRow(
    title: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = Color.White,
        border = androidx.compose.foundation.BorderStroke(1.dp, NeurovaBorder),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onCheckedChange(!checked) }
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = checked,
                onCheckedChange = onCheckedChange,
                colors = CheckboxDefaults.colors(checkedColor = NeurovaNavy)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = title, style = MaterialTheme.typography.bodyMedium.copy(color = NeurovaNavy))
        }
    }
}

@Composable
fun ResourcesLibraryScreen(
    resources: List<ResourceItem>,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedCategory by remember { mutableStateOf<ResourceCategory?>(null) }
    val categories = ResourceCategory.values().toList()

    val filtered = remember(selectedCategory, resources) {
        if (selectedCategory == null) resources else resources.filter { it.category == selectedCategory }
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
            title = "Resources Library",
            onBackClick = onBack
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Categories Row (matching page 17 screenshot 1)
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(categories) { cat ->
                val isSelected = selectedCategory == cat
                Surface(
                    shape = PillShape,
                    color = if (isSelected) NeurovaNavy else Color.White,
                    border = androidx.compose.foundation.BorderStroke(1.dp, if (isSelected) NeurovaNavy else NeurovaBorder),
                    modifier = Modifier.clickable {
                        selectedCategory = if (isSelected) null else cat
                    }
                ) {
                    Text(
                        text = cat.label,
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

        // Resource cards
        filtered.forEach { res ->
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
                            .background(
                                when (res.type) {
                                    "Video" -> NeurovaSky
                                    "PDF" -> NeurovaPeach
                                    else -> NeurovaSageLight
                                },
                                CircleShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = when (res.type) {
                                "Video" -> "🎥"
                                "PDF" -> "📄"
                                else -> "📝"
                            },
                            fontSize = 20.sp
                        )
                    }

                    Spacer(modifier = Modifier.width(14.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = res.title,
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = NeurovaNavy)
                        )
                        Text(
                            text = "${res.type} • ${res.durationText}",
                            style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextSecondary)
                        )
                    }

                    Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, tint = NeurovaTextHint, modifier = Modifier.size(18.dp))
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
fun ProfessionalProfileScreen(
    user: User,
    onLogout: () -> Unit,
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
            title = "Profile",
            onBackClick = onBack
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Professional Profile Header Card (matching page 15 screenshot 3 & page 17 screenshot 3)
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
                        .size(80.dp)
                        .clip(CircleShape)
                        .background(NeurovaSageLight)
                        .border(2.dp, NeurovaSage, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = if (user.gender == "Female") "👩‍⚕️" else "👨‍⚕️", fontSize = 38.sp)
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = user.fullName,
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        color = NeurovaNavy
                    )
                )

                Text(
                    text = user.occupation.ifEmpty { "Clinical Psychologist" },
                    style = MaterialTheme.typography.bodySmall.copy(color = NeurovaSage, fontWeight = FontWeight.SemiBold)
                )

                Text(
                    text = "${user.qualification} • ${user.experienceYears}+ years exp.",
                    style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextSecondary)
                )

                Text(
                    text = "Reg: ${user.registrationNumber}",
                    style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextHint, fontSize = 11.sp)
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Menu items
        ProfessionalMenuItem(icon = Icons.Outlined.Person, title = "Personal Information") {}
        Spacer(modifier = Modifier.height(10.dp))
        ProfessionalMenuItem(icon = Icons.Outlined.Badge, title = "Professional Details") {}
        Spacer(modifier = Modifier.height(10.dp))
        ProfessionalMenuItem(icon = Icons.Outlined.CalendarMonth, title = "Availability & Calendar Sync") {}
        Spacer(modifier = Modifier.height(10.dp))
        ProfessionalMenuItem(icon = Icons.Outlined.Notifications, title = "Notifications") {}
        Spacer(modifier = Modifier.height(10.dp))
        ProfessionalMenuItem(icon = Icons.Outlined.Lock, title = "Security & Privacy") {}
        Spacer(modifier = Modifier.height(10.dp))
        ProfessionalMenuItem(icon = Icons.Outlined.HelpOutline, title = "Help & Support") {}

        Spacer(modifier = Modifier.height(24.dp))

        // Red Logout button
        Surface(
            shape = CardShape,
            color = Color(0xFFFEF2F2),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFFECACA)),
            modifier = Modifier
                .fillMaxWidth()
                .clip(CardShape)
                .clickable(onClick = onLogout)
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Outlined.ExitToApp, contentDescription = null, tint = Color(0xFFDC2626))
                Spacer(modifier = Modifier.width(14.dp))
                Text(
                    text = "Logout",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFDC2626)
                    )
                )
            }
        }
    }
}

@Composable
fun ProfessionalMenuItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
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
                    .size(38.dp)
                    .background(NeurovaCream, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = icon, contentDescription = null, tint = NeurovaNavy, modifier = Modifier.size(20.dp))
            }
            Spacer(modifier = Modifier.width(14.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.SemiBold,
                    color = NeurovaNavy
                ),
                modifier = Modifier.weight(1f)
            )
            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, tint = NeurovaTextHint, modifier = Modifier.size(18.dp))
        }
    }
}
