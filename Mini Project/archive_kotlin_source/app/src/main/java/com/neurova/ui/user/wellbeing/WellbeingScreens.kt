package com.neurova.ui.user.wellbeing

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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.neurova.domain.model.MoodType
import com.neurova.ui.components.*
import com.neurova.ui.theme.*

@Composable
fun DailyCheckInScreen(
    onCheckInSubmit: (MoodType, String) -> Unit,
    onBack: () -> Unit
) {
    var selectedMood by remember { mutableStateOf<MoodType?>(MoodType.GOOD) }
    var notes by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(NeurovaCream)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(24.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            IconButton(
                onClick = onBack,
                modifier = Modifier
                    .size(38.dp)
                    .background(Color.White, CircleShape)
                    .border(1.dp, NeurovaBorder, CircleShape)
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = NeurovaNavy)
            }

            Spacer(modifier = Modifier.height(18.dp))

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                BotanicalEmblem(modifier = Modifier.size(52.dp))
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "How are you feeling\ntoday?",
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        color = NeurovaNavy
                    )
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            MoodSelector(
                selectedMood = selectedMood,
                onMoodSelected = { selectedMood = it }
            )

            Spacer(modifier = Modifier.height(36.dp))

            Text(
                text = "What's on your mind?",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = NeurovaNavy
                )
            )

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = notes,
                onValueChange = { notes = it },
                placeholder = {
                    Text(
                        text = "Share your thoughts (optional)...",
                        style = MaterialTheme.typography.bodyMedium.copy(color = NeurovaTextHint)
                    )
                },
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedBorderColor = NeurovaNavy,
                    unfocusedBorderColor = NeurovaBorder
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(130.dp)
            )
        }

        NeurovaButton(
            text = "Next",
            enabled = selectedMood != null,
            onClick = {
                selectedMood?.let { onCheckInSubmit(it, notes) }
            }
        )
    }
}

@Composable
fun CheckInCompletedScreen(
    onViewInsights: () -> Unit,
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
            Spacer(modifier = Modifier.height(20.dp))

            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(96.dp)
                        .background(NeurovaSageLight, CircleShape)
                        .border(3.dp, NeurovaSage, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = "Completed",
                        tint = NeurovaSage,
                        modifier = Modifier.size(54.dp)
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Check-in\nCompleted",
                    style = MaterialTheme.typography.headlineLarge.copy(
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        color = NeurovaNavy
                    )
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Thank you for checking in.\nYou're doing great!",
                    style = MaterialTheme.typography.bodyLarge.copy(
                        color = NeurovaTextSecondary,
                        textAlign = TextAlign.Center
                    )
                )
            }

            Column(modifier = Modifier.fillMaxWidth()) {
                NeurovaButton(
                    text = "View Insights",
                    onClick = onViewInsights
                )

                Spacer(modifier = Modifier.height(12.dp))

                TextButton(
                    onClick = onBackToHome,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Back to Home",
                        style = MaterialTheme.typography.labelLarge.copy(
                            color = NeurovaNavy,
                            fontWeight = FontWeight.SemiBold
                        )
                    )
                }
            }
        }
    }
}

@Composable
fun MoodCalendarScreen(
    onBack: () -> Unit
) {
    var selectedDay by remember { mutableStateOf(12) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(NeurovaCream)
            .statusBarsPadding()
            .padding(horizontal = 20.dp)
    ) {
        NeurovaTopBar(
            title = "Mood Calendar",
            onBackClick = onBack
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Month Navigation
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = {}) {
                Icon(Icons.Default.ChevronLeft, contentDescription = "Prev", tint = NeurovaNavy)
            }
            Text(
                text = "February 2025",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    color = NeurovaNavy
                )
            )
            IconButton(onClick = {}) {
                Icon(Icons.Default.ChevronRight, contentDescription = "Next", tint = NeurovaNavy)
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Days of week header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            listOf("Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat").forEach { day ->
                Text(
                    text = day,
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = NeurovaTextHint,
                        fontWeight = FontWeight.SemiBold
                    ),
                    modifier = Modifier.width(36.dp),
                    textAlign = TextAlign.Center
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Simple Month Grid simulation for Feb 2025 (28 days)
        val sampleMoodDays = mapOf(
            2 to MoodType.LOW,
            3 to MoodType.OKAY,
            4 to MoodType.GOOD,
            5 to MoodType.GOOD,
            6 to MoodType.GOOD,
            7 to MoodType.GREAT,
            8 to MoodType.GREAT,
            9 to MoodType.OKAY,
            10 to MoodType.LOW,
            11 to MoodType.OKAY,
            12 to MoodType.GOOD,
            13 to MoodType.GOOD,
            14 to MoodType.GREAT,
            15 to MoodType.GOOD
        )

        val days = (1..28).toList()
        val chunked = days.chunked(7)

        Column(modifier = Modifier.fillMaxWidth()) {
            chunked.forEach { week ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    week.forEach { d ->
                        val mood = sampleMoodDays[d]
                        val isSelected = selectedDay == d
                        val moodColor = when (mood) {
                            MoodType.VERY_LOW -> MoodVeryLowColor
                            MoodType.LOW -> MoodLowColor
                            MoodType.OKAY -> MoodOkayColor
                            MoodType.GOOD -> MoodGoodColor
                            MoodType.GREAT -> MoodGreatColor
                            null -> Color.Transparent
                        }

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(if (isSelected) NeurovaNavy else Color.Transparent)
                                .clickable { selectedDay = d },
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = d.toString(),
                                style = MaterialTheme.typography.bodySmall.copy(
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                    color = if (isSelected) Color.White else NeurovaTextPrimary
                                )
                            )
                            if (mood != null && !isSelected) {
                                Box(
                                    modifier = Modifier
                                        .size(6.dp)
                                        .background(moodColor, CircleShape)
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        // Today's Mood Card (matching page 4 screenshot 2)
        Text(
            text = "Today's Mood",
            style = MaterialTheme.typography.titleMedium.copy(
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                color = NeurovaNavy
            )
        )

        Spacer(modifier = Modifier.height(10.dp))

        NeurovaCard(backgroundColor = Color.White) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(46.dp)
                        .background(Color(0xFFE8F5E9), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "🙂", fontSize = 24.sp)
                }
                Spacer(modifier = Modifier.width(14.dp))
                Column {
                    Text(
                        text = "Good",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = NeurovaNavy
                        )
                    )
                    Text(
                        text = "Feeling productive and calm overall.",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = NeurovaTextSecondary
                        )
                    )
                }
            }
        }
    }
}

@Composable
fun MoodStressTrendsScreen(
    onBack: () -> Unit
) {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Mood", "Stress", "Sleep")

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
            title = "Mood & Stress Trends",
            onBackClick = onBack
        )

        Spacer(modifier = Modifier.height(8.dp))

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
                tabs.forEachIndexed { index, tab ->
                    val isSelected = selectedTab == index
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(PillShape)
                            .background(if (isSelected) NeurovaNavy else Color.Transparent)
                            .clickable { selectedTab = index }
                            .padding(vertical = 10.dp),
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

        Spacer(modifier = Modifier.height(16.dp))

        // Filter chip
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = PillShape,
                color = Color.White,
                border = androidx.compose.foundation.BorderStroke(1.dp, NeurovaBorder)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Outlined.CalendarToday, contentDescription = null, modifier = Modifier.size(14.dp), tint = NeurovaTextSecondary)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(text = "Last 4 weeks", style = MaterialTheme.typography.bodySmall.copy(color = NeurovaNavy, fontWeight = FontWeight.Medium))
                }
            }

            // Legend
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.size(8.dp).background(NeurovaTeal, CircleShape))
                Spacer(modifier = Modifier.width(4.dp))
                Text(text = "Mood", style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp, color = NeurovaTextSecondary))
                Spacer(modifier = Modifier.width(10.dp))
                Box(modifier = Modifier.size(8.dp).background(NeurovaLavenderDark, CircleShape))
                Spacer(modifier = Modifier.width(4.dp))
                Text(text = "Stress", style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp, color = NeurovaTextSecondary))
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Chart Card
        NeurovaCard(backgroundColor = Color.White) {
            SimpleLineTrendChart(
                labels = listOf("Week 1", "Week 2", "Week 3", "Week 4"),
                series1 = listOf(18f, 24f, 20f, 32f), // Mood
                series2 = listOf(28f, 20f, 24f, 15f)  // Stress
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                listOf("Week 1", "Week 2", "Week 3", "Week 4").forEach { w ->
                    Text(text = w, style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp, color = NeurovaTextHint))
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Today's Mood summary card (+12% compared to last month)
        NeurovaCard(backgroundColor = Color.White) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = "😊", fontSize = 28.sp)
                    Spacer(modifier = Modifier.width(14.dp))
                    Column {
                        Text(
                            text = "Today's Mood",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = NeurovaNavy
                            )
                        )
                        Text(
                            text = "Compared to last month",
                            style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextSecondary)
                        )
                    }
                }
                Text(
                    text = "↑ 12%",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = NeurovaSuccess
                    )
                )
            }
        }
    }
}

@Composable
fun SleepTrackingScreen(
    onBack: () -> Unit
) {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Last Night", "Week", "Month")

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
            title = "Sleep Tracking",
            onBackClick = onBack
        )

        Spacer(modifier = Modifier.height(8.dp))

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
                tabs.forEachIndexed { index, tab ->
                    val isSelected = selectedTab == index
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(PillShape)
                            .background(if (isSelected) NeurovaNavy else Color.Transparent)
                            .clickable { selectedTab = index }
                            .padding(vertical = 10.dp),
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

        Spacer(modifier = Modifier.height(20.dp))

        // Sleep Gauge Arc Card (matching page 4 screenshot 4)
        NeurovaCard(backgroundColor = Color.White) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                SleepArcGauge(hours = 7.33f)

                Spacer(modifier = Modifier.height(16.dp))

                // Weekly sleep bar chart
                WeeklySleepBarChart(
                    days = listOf(
                        "Mon" to 8f,
                        "Tue" to 6.8f,
                        "Wed" to 7.33f,
                        "Thu" to 7f,
                        "Fri" to 6.2f,
                        "Sat" to 8.2f,
                        "Sun" to 7.5f
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Bedtime and Wake Up times row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Surface(
                shape = CardShape,
                color = Color.White,
                border = androidx.compose.foundation.BorderStroke(1.dp, NeurovaBorder),
                modifier = Modifier.weight(1f)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = "🛏️ Bedtime", style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextSecondary))
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = "11:15 PM", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = NeurovaNavy))
                }
            }

            Surface(
                shape = CardShape,
                color = Color.White,
                border = androidx.compose.foundation.BorderStroke(1.dp, NeurovaBorder),
                modifier = Modifier.weight(1f)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = "☀️ Wake Up", style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextSecondary))
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = "6:35 AM", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = NeurovaNavy))
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Sleep Quality Card
        NeurovaCard(backgroundColor = Color.White) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = "😌", fontSize = 24.sp)
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(text = "Sleep Quality", style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextSecondary))
                        Text(text = "Good end", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = NeurovaNavy))
                    }
                }
                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, tint = NeurovaTextHint)
            }
        }
    }
}
