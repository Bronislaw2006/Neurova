package com.neurova.ui.user.results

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
import com.neurova.domain.model.AssessmentResult
import com.neurova.domain.model.AssessmentType
import com.neurova.ui.components.*
import com.neurova.ui.theme.*

@Composable
fun ResultsOverviewScreen(
    results: List<AssessmentResult>,
    onViewDetail: (AssessmentType) -> Unit,
    onViewAllDetailed: () -> Unit,
    onBack: () -> Unit
) {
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
                title = "Results Overview",
                onBackClick = onBack,
                actions = {
                    IconButton(onClick = {}) {
                        Icon(Icons.Outlined.CalendarToday, contentDescription = null, tint = NeurovaNavy)
                    }
                }
            )

            Spacer(modifier = Modifier.height(10.dp))

            // 2x2 Grid of Scores (matching page 6 screenshot 2)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // PHQ-9
                ScoreGridCard(
                    title = "PHQ-9",
                    subtitle = "(Depression)",
                    score = "8",
                    severity = "Mild",
                    badgeColor = Color(0xFFE0F2FE),
                    badgeTextColor = Color(0xFF0369A1),
                    icon = "🙂",
                    modifier = Modifier.weight(1f),
                    onClick = { onViewDetail(AssessmentType.PHQ_9) }
                )
                // GAD-7
                ScoreGridCard(
                    title = "GAD-7",
                    subtitle = "(Anxiety)",
                    score = "11",
                    severity = "Moderate",
                    badgeColor = Color(0xFFFEF3C7),
                    badgeTextColor = Color(0xFFB45309),
                    icon = "🌿",
                    modifier = Modifier.weight(1f),
                    onClick = { onViewDetail(AssessmentType.GAD_7) }
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // PCL-5
                ScoreGridCard(
                    title = "PCL-5",
                    subtitle = "(Perceived Stress)",
                    score = "16",
                    severity = "Moderate",
                    badgeColor = Color(0xFFDCFCE7),
                    badgeTextColor = Color(0xFF15803D),
                    icon = "📊",
                    modifier = Modifier.weight(1f),
                    onClick = { onViewDetail(AssessmentType.PCL_5) }
                )
                // ISI
                ScoreGridCard(
                    title = "ISI",
                    subtitle = "(Insomnia)",
                    score = "12",
                    severity = "Moderate",
                    badgeColor = Color(0xFFEDE9FE),
                    badgeTextColor = Color(0xFF6D28D9),
                    icon = "🌙",
                    modifier = Modifier.weight(1f),
                    onClick = { onViewDetail(AssessmentType.ISI) }
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Overall Wellbeing Card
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
                            text = "Overall Wellbeing",
                            style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextSecondary)
                        )
                        Text(
                            text = "Good",
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.Bold,
                                color = NeurovaNavy
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "You're showing good resilience. Keep up the positive habits and take care of yourself.",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = NeurovaTextSecondary,
                        lineHeight = 20.sp
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        NeurovaButton(
            text = "View Detailed Results",
            onClick = onViewAllDetailed
        )
    }
}

@Composable
fun ScoreGridCard(
    title: String,
    subtitle: String,
    score: String,
    severity: String,
    badgeColor: Color,
    badgeTextColor: Color,
    icon: String,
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
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(text = title, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = NeurovaNavy))
                    Text(text = subtitle, style = MaterialTheme.typography.bodySmall.copy(fontSize = 10.sp, color = NeurovaTextSecondary))
                }
                Text(text = icon, fontSize = 20.sp)
            }

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                Text(
                    text = score,
                    style = MaterialTheme.typography.headlineLarge.copy(
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        color = NeurovaNavy
                    )
                )

                Surface(
                    shape = PillShape,
                    color = badgeColor
                ) {
                    Text(
                        text = severity,
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = badgeTextColor
                        ),
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun AssessmentDetailScreen(
    assessmentType: AssessmentType,
    score: Int = 8,
    severity: String = "Mild",
    differenceLastMonth: Int = -3,
    onViewBreakdown: () -> Unit,
    onBack: () -> Unit
) {
    val ranges = if (assessmentType == AssessmentType.PHQ_9) {
        listOf(
            "Minimal" to (0..4),
            "Mild" to (5..9),
            "Moderate" to (10..14),
            "Mod. Severe" to (15..19),
            "Severe" to (20..27)
        )
    } else {
        listOf(
            "Minimal" to (0..4),
            "Mild" to (5..9),
            "Moderate" to (10..14),
            "Severe" to (15..21)
        )
    }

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
                title = "${assessmentType.code} Detail",
                onBackClick = onBack
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Score circular card (matching page 6 screenshot 3 & 4)
            NeurovaCard(backgroundColor = Color.White) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "${assessmentType.code} Result",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.Bold,
                            color = NeurovaNavy
                        )
                    )
                    Text(
                        text = assessmentType.title,
                        style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextSecondary)
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    Box(
                        modifier = Modifier
                            .size(110.dp)
                            .background(Color(0xFFF0FDF4), CircleShape)
                            .border(3.dp, Color(0xFFBBF7D0), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = score.toString(),
                                style = MaterialTheme.typography.headlineLarge.copy(
                                    fontFamily = FontFamily.Serif,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 38.sp,
                                    color = NeurovaNavy
                                )
                            )
                            Text(
                                text = "$severity ${assessmentType.category.displayName}",
                                style = MaterialTheme.typography.bodySmall.copy(
                                    fontSize = 11.sp,
                                    color = NeurovaNavy,
                                    fontWeight = FontWeight.SemiBold
                                )
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // Range scale bar
                    ScoreRangeBar(
                        score = score,
                        maxScore = assessmentType.maxScore,
                        ranges = ranges
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Compared to last month card
            NeurovaCard(backgroundColor = Color.White) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Outlined.BarChart, contentDescription = null, tint = NeurovaTeal)
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "Compared to last month",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = NeurovaNavy,
                                fontWeight = FontWeight.Medium
                            )
                        )
                    }
                    Text(
                        text = if (differenceLastMonth <= 0) "↓ ${kotlin.math.abs(differenceLastMonth)}" else "↑ $differenceLastMonth",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = if (differenceLastMonth <= 0) NeurovaSuccess else Color(0xFFEF4444)
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // "What does this mean?" card
            NeurovaCard(backgroundColor = Color.White) {
                Row(verticalAlignment = Alignment.Top) {
                    Icon(
                        imageVector = Icons.Outlined.Lightbulb,
                        contentDescription = null,
                        tint = Color(0xFFF59E0B),
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = "What does this mean?",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = NeurovaNavy
                            )
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = if (severity == "Mild") {
                                "Your score suggests mild symptoms. It's a good time to focus on self-care, healthy routines, and support systems."
                            } else {
                                "Your score suggests moderate symptoms. Consider relaxation techniques, mindfulness, and seeking support if needed."
                            },
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = NeurovaTextSecondary,
                                lineHeight = 20.sp
                            )
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        NeurovaButton(
            text = "View Breakdown",
            onClick = onViewBreakdown
        )
    }
}

@Composable
fun PersonalWellbeingProfileScreen(
    onNavigateToDetail: (String) -> Unit,
    onBack: () -> Unit
) {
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
                title = "Personal Wellbeing Profile",
                onBackClick = onBack,
                actions = {
                    IconButton(onClick = {}) {
                        Icon(Icons.Outlined.Settings, contentDescription = null, tint = NeurovaNavy)
                    }
                }
            )

            Text(
                text = "An overview of your mental health and lifestyle.",
                style = MaterialTheme.typography.bodyMedium.copy(color = NeurovaTextSecondary),
                modifier = Modifier.padding(bottom = 20.dp)
            )

            // Mood Row
            WellbeingProfileSectionRow(
                title = "Mood",
                status = "Generally stable",
                icon = "🌿",
                onClick = { onNavigateToDetail("Mood") }
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Stress Row
            WellbeingProfileSectionRow(
                title = "Stress",
                status = "Moderate",
                icon = "🔥",
                onClick = { onNavigateToDetail("Stress") }
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Sleep Row
            WellbeingProfileSectionRow(
                title = "Sleep",
                status = "Needs attention",
                icon = "🌙",
                onClick = { onNavigateToDetail("Sleep") }
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Self Reflection Row
            WellbeingProfileSectionRow(
                title = "Self Reflection",
                status = "Growing awareness",
                icon = "👤",
                onClick = { onNavigateToDetail("Self Reflection") }
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        NeurovaButton(
            text = "View Full Profile",
            onClick = { onNavigateToDetail("Full") }
        )
    }
}

@Composable
fun WellbeingProfileSectionRow(
    title: String,
    status: String,
    icon: String,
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
            modifier = Modifier.padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .background(NeurovaCream, CircleShape)
                    .border(1.dp, NeurovaBorder, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(text = icon, fontSize = 22.sp)
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = NeurovaNavy
                    )
                )
                Text(
                    text = status,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = NeurovaTextSecondary
                    )
                )
            }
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
fun HistoricalTrendsScreen(
    onBack: () -> Unit
) {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("PHQ-9", "GAD-7", "Stress (PCL-5)", "Sleep (ISI)")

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
            title = "Historical Trends",
            subtitle = "Track your mental wellbeing over time.",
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
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = if (isSelected) Color.White else NeurovaTextSecondary
                            ),
                            maxLines = 1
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
            Text(
                text = "Your Progress Over Time",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    color = NeurovaNavy
                )
            )

            Surface(
                shape = PillShape,
                color = Color.White,
                border = androidx.compose.foundation.BorderStroke(1.dp, NeurovaBorder)
            ) {
                Text(
                    text = "Last 6 Months v",
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = NeurovaNavy,
                        fontWeight = FontWeight.Medium
                    ),
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Chart Card (Jan - Jun)
        NeurovaCard(backgroundColor = Color.White) {
            SimpleLineTrendChart(
                labels = listOf("Jan", "Feb", "Mar", "Apr", "May", "Jun"),
                series1 = listOf(18f, 14f, 10f, 7f, 5f, 8f),
                series1Color = NeurovaNavy
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                listOf("Jan", "Feb", "Mar", "Apr", "May", "Jun").forEach { m ->
                    Text(text = m, style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp, color = NeurovaTextHint))
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // Improvement banner card
        NeurovaCard(backgroundColor = Color(0xFFF0FDF4), borderColor = Color(0xFFBBF7D0)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Outlined.TrendingDown, contentDescription = null, tint = NeurovaSuccess)
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = "You've shown improvement",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = NeurovaNavy
                        )
                    )
                    Text(
                        text = "Your PHQ-9 score has decreased by 10 points over the last 2 months.",
                        style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextSecondary)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Key Insights list
        NeurovaCard(backgroundColor = Color.White) {
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.Lightbulb, contentDescription = null, tint = Color(0xFFF59E0B), modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Key Insights",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = NeurovaNavy)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(text = "• Your mood has been improving since March.", style = MaterialTheme.typography.bodyMedium.copy(color = NeurovaTextSecondary))
                Spacer(modifier = Modifier.height(6.dp))
                Text(text = "• Stress levels are more stable across exams.", style = MaterialTheme.typography.bodyMedium.copy(color = NeurovaTextSecondary))
                Spacer(modifier = Modifier.height(6.dp))
                Text(text = "• Sleep patterns show gradual improvement.", style = MaterialTheme.typography.bodyMedium.copy(color = NeurovaTextSecondary))
            }
        }
    }
}

@Composable
fun AiSummaryScreen(
    onBack: () -> Unit
) {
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
            title = "AI Summary",
            onBackClick = onBack
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "AI-Assisted Summary",
            style = MaterialTheme.typography.headlineSmall.copy(
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                color = NeurovaNavy
            )
        )
        Text(
            text = "Based on your recent check-ins and assessment results, here are some patterns we've noticed.",
            style = MaterialTheme.typography.bodyMedium.copy(color = NeurovaTextSecondary),
            modifier = Modifier.padding(top = 4.dp, bottom = 20.dp)
        )

        AiSummaryCard(
            title = "Mood Improvement",
            description = "Your mood has been more stable compared to the last 2 months.",
            icon = "📈",
            badgeColor = NeurovaSageLight
        )

        Spacer(modifier = Modifier.height(12.dp))

        AiSummaryCard(
            title = "Anxiety Levels",
            description = "Anxiety levels have slightly increased this month. Consider relaxation techniques.",
            icon = "🧠",
            badgeColor = NeurovaPeach
        )

        Spacer(modifier = Modifier.height(12.dp))

        AiSummaryCard(
            title = "Sleep Patterns",
            description = "Your sleep duration is inconsistent. Try maintaining a regular sleep schedule.",
            icon = "🌙",
            badgeColor = NeurovaLavender
        )

        Spacer(modifier = Modifier.height(12.dp))

        AiSummaryCard(
            title = "Stress Management",
            description = "Your perceived stress levels are moderate. Mindfulness and breathing exercises may help.",
            icon = "🧘",
            badgeColor = NeurovaSky
        )

        Spacer(modifier = Modifier.height(12.dp))

        AiSummaryCard(
            title = "Overall Wellbeing",
            description = "Good — You're showing positive progress. Keep up the healthy habits!",
            icon = "😊",
            badgeColor = Color(0xFFDCFCE7)
        )
    }
}

@Composable
fun AiSummaryCard(
    title: String,
    description: String,
    icon: String,
    badgeColor: Color
) {
    Surface(
        shape = CardShape,
        color = Color.White,
        border = androidx.compose.foundation.BorderStroke(1.dp, NeurovaBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.Top
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .background(badgeColor, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(text = icon, fontSize = 22.sp)
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = NeurovaNavy
                    )
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = NeurovaTextSecondary,
                        lineHeight = 20.sp
                    )
                )
            }
        }
    }
}
