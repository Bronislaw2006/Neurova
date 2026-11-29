package com.neurova.ui.onboarding

import androidx.compose.foundation.Canvas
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.neurova.domain.model.UserRole
import com.neurova.ui.components.*
import com.neurova.ui.theme.*

@Composable
fun BrandSplashScreen(
    onGetStarted: () -> Unit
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
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(top = 16.dp)
            ) {
                BotanicalEmblem(modifier = Modifier.size(64.dp))
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "NEUROVA",
                    style = MaterialTheme.typography.headlineLarge.copy(
                        fontFamily = FontFamily.Serif,
                        letterSpacing = 3.sp,
                        fontWeight = FontWeight.Bold,
                        color = NeurovaNavy
                    )
                )
                Text(
                    text = "Your mind matters.",
                    style = MaterialTheme.typography.bodyLarge.copy(
                        color = NeurovaTextSecondary,
                        fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
                    )
                )
            }

            // Nature & Serenity visual card
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
                    .clip(RoundedCornerShape(32.dp))
                    .background(
                        brush = Brush.verticalGradient(
                            listOf(Color(0xFFE2F1ED), Color(0xFFCCE4D8), Color(0xFFA6CCB8))
                        )
                    )
                    .border(1.5.dp, NeurovaSageBorder, RoundedCornerShape(32.dp)),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(24.dp)
                ) {
                    BotanicalEmblem(modifier = Modifier.size(90.dp), leafColor = NeurovaSage)
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "A safe space to understand, heal and grow.",
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.Medium,
                            textAlign = TextAlign.Center,
                            color = NeurovaNavy
                        )
                    )
                }
            }

            Column(modifier = Modifier.fillMaxWidth()) {
                NeurovaButton(
                    text = "Get Started",
                    onClick = onGetStarted
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

@Composable
fun WelcomeScreen(
    onContinue: () -> Unit,
    onBack: () -> Unit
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
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .size(40.dp)
                        .background(Color.White, CircleShape)
                        .border(1.dp, NeurovaBorder, CircleShape)
                ) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = NeurovaNavy)
                }
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                BotanicalEmblem(modifier = Modifier.size(80.dp))
                Spacer(modifier = Modifier.height(28.dp))
                Text(
                    text = "Welcome to",
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontFamily = FontFamily.Serif,
                        color = NeurovaTextSecondary
                    )
                )
                Text(
                    text = "NEUROVA",
                    style = MaterialTheme.typography.headlineLarge.copy(
                        fontFamily = FontFamily.Serif,
                        letterSpacing = 2.sp,
                        fontWeight = FontWeight.Bold,
                        color = NeurovaNavy
                    )
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Modern mental healthcare for a brighter you",
                    style = MaterialTheme.typography.bodyLarge.copy(
                        color = NeurovaTextSecondary,
                        textAlign = TextAlign.Center
                    ),
                    modifier = Modifier.padding(horizontal = 24.dp)
                )
            }

            NeurovaButton(
                text = "Continue",
                onClick = onContinue
            )
        }
    }
}

@Composable
fun RoleSelectionScreen(
    selectedRole: UserRole,
    onRoleSelected: (UserRole) -> Unit,
    onContinue: () -> Unit,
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
                    .size(40.dp)
                    .background(Color.White, CircleShape)
                    .border(1.dp, NeurovaBorder, CircleShape)
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = NeurovaNavy)
            }

            Spacer(modifier = Modifier.height(20.dp))

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                BotanicalEmblem(modifier = Modifier.size(44.dp))
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "NEUROVA",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        color = NeurovaNavy
                    )
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Select Your Role",
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        color = NeurovaNavy
                    )
                )
                Text(
                    text = "Choose how you would like to use NEUROVA to continue.",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = NeurovaTextSecondary,
                        textAlign = TextAlign.Center
                    ),
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }

            Spacer(modifier = Modifier.height(28.dp))

            // Role 1: Patient / User
            RoleCard(
                title = "Patient",
                subtitle = "Track your wellbeing, take assessments and get support",
                icon = Icons.Outlined.Person,
                isSelected = selectedRole == UserRole.PATIENT,
                onClick = { onRoleSelected(UserRole.PATIENT) }
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Role 2: Psychologist
            RoleCard(
                title = "Psychologist",
                subtitle = "Provide therapy, manage patients and track their progress",
                icon = Icons.Outlined.Psychology,
                isSelected = selectedRole == UserRole.PSYCHOLOGIST,
                onClick = { onRoleSelected(UserRole.PSYCHOLOGIST) }
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Role 3: Counsellor
            RoleCard(
                title = "Counsellor",
                subtitle = "Offer guidance and support through counselling",
                icon = Icons.Outlined.Groups,
                isSelected = selectedRole == UserRole.COUNSELLOR,
                onClick = { onRoleSelected(UserRole.COUNSELLOR) }
            )
        }

        NeurovaButton(
            text = "Continue",
            onClick = onContinue
        )
    }
}

@Composable
fun RoleCard(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Surface(
        shape = CardShape,
        color = if (isSelected) Color(0xFFF0F7F4) else Color.White,
        border = androidx.compose.foundation.BorderStroke(
            width = if (isSelected) 2.dp else 1.dp,
            color = if (isSelected) NeurovaSage else NeurovaBorder
        ),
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
                    .background(if (isSelected) NeurovaSage.copy(alpha = 0.2f) else NeurovaCream, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = if (isSelected) NeurovaSage else NeurovaNavy,
                    modifier = Modifier.size(24.dp)
                )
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
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = NeurovaTextSecondary
                    )
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = null,
                tint = if (isSelected) NeurovaSage else NeurovaTextHint,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

@Composable
fun PrivacyConsentScreen(
    onConsentApproved: () -> Unit,
    onBack: () -> Unit
) {
    var check1 by remember { mutableStateOf(true) }
    var check2 by remember { mutableStateOf(true) }
    var check3 by remember { mutableStateOf(true) }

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
                    .size(40.dp)
                    .background(Color.White, CircleShape)
                    .border(1.dp, NeurovaBorder, CircleShape)
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = NeurovaNavy)
            }

            Spacer(modifier = Modifier.height(20.dp))

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                BotanicalEmblem(modifier = Modifier.size(54.dp))
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Your Privacy\nis Our Priority",
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        color = NeurovaNavy
                    )
                )
            }

            Spacer(modifier = Modifier.height(28.dp))

            PrivacyCheckboxRow(
                text = "I understand and agree that my personal data is kept private and secure.",
                checked = check1,
                onCheckedChange = { check1 = it }
            )

            Spacer(modifier = Modifier.height(16.dp))

            PrivacyCheckboxRow(
                text = "I consent to the use of my data for mental health assessment and support, with clear explanations provided.",
                checked = check2,
                onCheckedChange = { check2 = it }
            )

            Spacer(modifier = Modifier.height(16.dp))

            PrivacyCheckboxRow(
                text = "I understand AI guidance is not a substitute for professional care and is meant for supportive use only.",
                checked = check3,
                onCheckedChange = { check3 = it }
            )
        }

        NeurovaButton(
            text = "Get Started",
            enabled = check1 && check2 && check3,
            onClick = onConsentApproved
        )
    }
}

@Composable
fun PrivacyCheckboxRow(
    text: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .clickable { onCheckedChange(!checked) }
            .padding(vertical = 6.dp),
        verticalAlignment = Alignment.Top
    ) {
        Checkbox(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = CheckboxDefaults.colors(
                checkedColor = NeurovaNavy,
                checkmarkColor = Color.White
            )
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium.copy(
                color = NeurovaTextPrimary,
                lineHeight = 20.sp
            ),
            modifier = Modifier.padding(top = 8.dp)
        )
    }
}

@Composable
fun HowItWorksScreen(
    onContinue: () -> Unit,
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
                    .size(40.dp)
                    .background(Color.White, CircleShape)
                    .border(1.dp, NeurovaBorder, CircleShape)
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = NeurovaNavy)
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "How\nNEUROVA\nWorks",
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    color = NeurovaNavy,
                    lineHeight = 36.sp
                )
            )

            Spacer(modifier = Modifier.height(32.dp))

            WorkStepItem(
                stepNumber = "1",
                title = "Track & Understand",
                description = "Share your thoughts and emotions in a safe space."
            )

            Spacer(modifier = Modifier.height(24.dp))

            WorkStepItem(
                stepNumber = "2",
                title = "AI Guidance",
                description = "Get personalized insights and wellbeing suggestions."
            )

            Spacer(modifier = Modifier.height(24.dp))

            WorkStepItem(
                stepNumber = "3",
                title = "Professional Support",
                description = "Connect with licensed experts when needed for further care."
            )
        }

        NeurovaButton(
            text = "Continue",
            onClick = onContinue
        )
    }
}

@Composable
fun WorkStepItem(
    stepNumber: String,
    title: String,
    description: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {
        Box(
            modifier = Modifier
                .size(42.dp)
                .background(NeurovaNavy, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = stepNumber,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            )
        }
        Spacer(modifier = Modifier.width(16.dp))
        Column {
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
                    color = NeurovaTextSecondary
                )
            )
        }
    }
}
