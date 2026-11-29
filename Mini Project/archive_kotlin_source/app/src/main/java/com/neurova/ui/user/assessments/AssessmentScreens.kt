package com.neurova.ui.user.assessments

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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.neurova.domain.model.AssessmentCategory
import com.neurova.domain.model.AssessmentQuestion
import com.neurova.domain.model.AssessmentType
import com.neurova.ui.components.*
import com.neurova.ui.theme.*

@Composable
fun ScreeningHubScreen(
    onSelectAssessment: (AssessmentType) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedCategory by remember { mutableStateOf(AssessmentCategory.ALL) }
    val categories = AssessmentCategory.values().toList()

    val assessments = remember(selectedCategory) {
        val all = AssessmentType.values().toList()
        if (selectedCategory == AssessmentCategory.ALL) all
        else all.filter { it.category == selectedCategory }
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
            title = "Screening Hub",
            onBackClick = onBack
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Mental Health Assessments",
            style = MaterialTheme.typography.titleLarge.copy(
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                color = NeurovaNavy
            )
        )
        Text(
            text = "Take a mental health assessment to understand your wellbeing better.",
            style = MaterialTheme.typography.bodyMedium.copy(color = NeurovaTextSecondary)
        )

        Spacer(modifier = Modifier.height(18.dp))

        // Categories Row
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(categories) { cat ->
                val isSelected = selectedCategory == cat
                Surface(
                    shape = PillShape,
                    color = if (isSelected) NeurovaNavy else Color.White,
                    border = androidx.compose.foundation.BorderStroke(1.dp, if (isSelected) NeurovaNavy else NeurovaBorder),
                    modifier = Modifier.clickable { selectedCategory = cat }
                ) {
                    Text(
                        text = cat.displayName,
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontWeight = FontWeight.SemiBold,
                            color = if (isSelected) Color.White else NeurovaTextSecondary
                        ),
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Assessment Cards List
        assessments.forEach { assessment ->
            AssessmentHubCard(
                assessment = assessment,
                onClick = { onSelectAssessment(assessment) }
            )
            Spacer(modifier = Modifier.height(14.dp))
        }
    }
}

@Composable
fun AssessmentHubCard(
    assessment: AssessmentType,
    onClick: () -> Unit
) {
    val iconEmoji = when (assessment) {
        AssessmentType.PHQ_9 -> "😔"
        AssessmentType.GAD_7 -> "🧠"
        AssessmentType.PCL_5 -> "🌿"
        AssessmentType.ISI -> "🌙"
        AssessmentType.PERSONALITY -> "👤"
    }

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
                    .background(NeurovaCream, CircleShape)
                    .border(1.dp, NeurovaBorder, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(text = iconEmoji, fontSize = 22.sp)
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = assessment.title,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = NeurovaNavy
                    )
                )
                Text(
                    text = assessment.subtitle,
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = NeurovaTextSecondary,
                        fontSize = 12.sp
                    )
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Outlined.Assignment,
                        contentDescription = null,
                        modifier = Modifier.size(13.dp),
                        tint = NeurovaTeal
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "${assessment.questionCount} questions",
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontSize = 11.sp,
                            color = NeurovaTextSecondary
                        )
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "•", style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextHint))
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(
                        imageVector = Icons.Outlined.Schedule,
                        contentDescription = null,
                        modifier = Modifier.size(13.dp),
                        tint = NeurovaTeal
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "${assessment.estimatedMinutes} mins",
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontSize = 11.sp,
                            color = NeurovaTextSecondary
                        )
                    )
                }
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
fun AssessmentIntroScreen(
    assessment: AssessmentType,
    onStartAssessment: () -> Unit,
    onBack: () -> Unit
) {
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

            Spacer(modifier = Modifier.height(20.dp))

            // Serene seated illustration card (matching page 5 screenshot 2)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(260.dp)
                    .clip(RoundedCornerShape(28.dp))
                    .background(
                        brush = Brush.verticalGradient(
                            listOf(Color(0xFFE2F1ED), Color(0xFFCCE4D8))
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    BotanicalEmblem(modifier = Modifier.size(70.dp))
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(text = "🧘", fontSize = 48.sp)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "${assessment.title}\nScreening",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    color = NeurovaNavy
                )
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = assessment.description,
                style = MaterialTheme.typography.bodyLarge.copy(
                    color = NeurovaTextSecondary,
                    lineHeight = 22.sp
                )
            )

            Spacer(modifier = Modifier.height(20.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Surface(
                    shape = PillShape,
                    color = Color.White,
                    border = androidx.compose.foundation.BorderStroke(1.dp, NeurovaBorder)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Outlined.Assignment, contentDescription = null, modifier = Modifier.size(16.dp), tint = NeurovaNavy)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(text = "${assessment.questionCount} questions", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold))
                    }
                }

                Surface(
                    shape = PillShape,
                    color = Color.White,
                    border = androidx.compose.foundation.BorderStroke(1.dp, NeurovaBorder)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Outlined.Schedule, contentDescription = null, modifier = Modifier.size(16.dp), tint = NeurovaNavy)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(text = "${assessment.estimatedMinutes} minutes", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold))
                    }
                }
            }
        }

        NeurovaButton(
            text = "Start Assessment",
            onClick = onStartAssessment
        )
    }
}

@Composable
fun AssessmentQuestionScreen(
    assessmentType: AssessmentType,
    questions: List<AssessmentQuestion>,
    currentIndex: Int,
    selectedScore: Int?,
    onOptionSelected: (Int) -> Unit,
    onNextClicked: () -> Unit,
    onBack: () -> Unit
) {
    val question = questions.getOrNull(currentIndex) ?: return
    val progress = (currentIndex + 1).toFloat() / questions.size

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
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .size(38.dp)
                        .background(Color.White, CircleShape)
                        .border(1.dp, NeurovaBorder, CircleShape)
                ) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = NeurovaNavy)
                }

                Spacer(modifier = Modifier.width(16.dp))

                Text(
                    text = "${assessmentType.code} Question",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        color = NeurovaNavy
                    )
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Question counter & Progress bar
            Text(
                text = "Question ${currentIndex + 1} of ${questions.size}",
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.SemiBold,
                    color = NeurovaTextSecondary
                )
            )

            Spacer(modifier = Modifier.height(8.dp))

            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(PillShape),
                color = NeurovaNavy,
                trackColor = Color(0xFFE2E8F0)
            )

            Spacer(modifier = Modifier.height(28.dp))

            // Main Question Text (matching page 5 screenshot 3)
            Text(
                text = question.text,
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    color = NeurovaNavy,
                    lineHeight = 30.sp
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Info callout box (i)
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = NeurovaSky.copy(alpha = 0.5f),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFBAE6FD)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Info,
                        contentDescription = null,
                        tint = NeurovaSkyDark,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = question.instruction,
                        style = MaterialTheme.typography.bodySmall.copy(color = NeurovaNavy)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Radio options
            question.options.forEach { option ->
                val isSelected = selectedScore == option.score
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = if (isSelected) Color(0xFFF0F7F4) else Color.White,
                    border = androidx.compose.foundation.BorderStroke(
                        width = if (isSelected) 2.dp else 1.dp,
                        color = if (isSelected) NeurovaNavy else NeurovaBorder
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .clickable { onOptionSelected(option.score) }
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = isSelected,
                            onClick = { onOptionSelected(option.score) },
                            colors = RadioButtonDefaults.colors(
                                selectedColor = NeurovaNavy,
                                unselectedColor = NeurovaBorder
                            )
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = option.label,
                            style = MaterialTheme.typography.bodyLarge.copy(
                                fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                                color = NeurovaNavy
                            )
                        )
                    }
                }
            }
        }

        NeurovaButton(
            text = if (currentIndex == questions.size - 1) "Submit" else "Next",
            enabled = selectedScore != null,
            onClick = onNextClicked
        )
    }
}

@Composable
fun AssessmentCompletedScreen(
    onViewResults: () -> Unit,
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
                    text = "Assessment\nCompleted",
                    style = MaterialTheme.typography.headlineLarge.copy(
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        color = NeurovaNavy
                    )
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Thank you for sharing.\nYour results are ready.",
                    style = MaterialTheme.typography.bodyLarge.copy(
                        color = NeurovaTextSecondary,
                        textAlign = TextAlign.Center
                    )
                )
            }

            Column(modifier = Modifier.fillMaxWidth()) {
                NeurovaButton(
                    text = "View Results",
                    onClick = onViewResults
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
