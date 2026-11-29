package com.neurova.ui.user.ai

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.Send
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
import com.neurova.domain.model.Message
import com.neurova.ui.components.*
import com.neurova.ui.theme.*

@Composable
fun AiGuideLandingScreen(
    onStartChat: () -> Unit,
    onExploreTopic: (String) -> Unit,
    onOpenGuidance: () -> Unit,
    onOpenHandoff: () -> Unit,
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
            title = "NEUROVA AI Guide",
            onBackClick = onBack
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Hero Greeting Card (matching page 8 screenshot 1)
        Surface(
            shape = RoundedCornerShape(26.dp),
            color = Color.White,
            border = androidx.compose.foundation.BorderStroke(1.dp, NeurovaBorder),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "You're\nnot alone",
                            style = MaterialTheme.typography.headlineLarge.copy(
                                fontFamily = FontFamily.Serif,
                                fontWeight = FontWeight.Bold,
                                color = NeurovaNavy,
                                lineHeight = 34.sp
                            )
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Here to listen, support and help you navigate your mental health journey.",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = NeurovaTextSecondary,
                                lineHeight = 20.sp
                            )
                        )
                    }

                    Box(
                        modifier = Modifier
                            .size(80.dp)
                            .clip(RoundedCornerShape(20.dp))
                            .background(NeurovaLavender),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "✨", fontSize = 36.sp)
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                NeurovaButton(
                    text = "Start a conversation",
                    onClick = onStartChat
                )

                Spacer(modifier = Modifier.height(10.dp))

                NeurovaOutlinedButton(
                    text = "Explore topics",
                    onClick = onOpenGuidance
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Topics Row
        Text(
            text = "Explore Topics",
            style = MaterialTheme.typography.titleMedium.copy(
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                color = NeurovaNavy
            )
        )

        Spacer(modifier = Modifier.height(12.dp))

        LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            val topics = listOf("Anxiety", "Stress", "Sleep", "Negative Thoughts", "Mindfulness")
            items(topics) { topic ->
                Surface(
                    shape = PillShape,
                    color = Color.White,
                    border = androidx.compose.foundation.BorderStroke(1.dp, NeurovaBorder),
                    modifier = Modifier.clickable { onExploreTopic(topic) }
                ) {
                    Text(
                        text = topic,
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontWeight = FontWeight.SemiBold,
                            color = NeurovaNavy
                        ),
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Daily Support Section
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Daily Support",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    color = NeurovaNavy
                )
            )
            Text(
                text = "See all >",
                style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTeal, fontWeight = FontWeight.SemiBold),
                modifier = Modifier.clickable { onOpenGuidance() }
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            DailySupportCard("Breathing\nExercises", "🌬️", NeurovaSageLight, Modifier.weight(1f)) { onOpenGuidance() }
            DailySupportCard("Guided\nJournaling", "✍️", NeurovaPeach, Modifier.weight(1f)) { onOpenGuidance() }
            DailySupportCard("Audio\nGuides", "🎧", NeurovaSky, Modifier.weight(1f)) { onOpenGuidance() }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Connect with Doctors banner (Professional Handoff)
        NeurovaCard(
            onClick = onOpenHandoff,
            backgroundColor = Color(0xFFF3F8F5),
            borderColor = NeurovaSageBorder
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Need human professional care?",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = NeurovaNavy
                        )
                    )
                    Text(
                        text = "AI assists. Certified psychologists decide.",
                        style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextSecondary)
                    )
                }
                Surface(
                    shape = PillShape,
                    color = NeurovaNavy
                ) {
                    Text(
                        text = "Find Doctor",
                        style = MaterialTheme.typography.labelLarge.copy(color = Color.White, fontSize = 12.sp),
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun DailySupportCard(
    title: String,
    emoji: String,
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
        Column(
            modifier = Modifier.padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .background(bgColor, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(text = emoji, fontSize = 20.sp)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.bodySmall.copy(
                    fontWeight = FontWeight.SemiBold,
                    color = NeurovaNavy,
                    textAlign = TextAlign.Center,
                    fontSize = 11.sp
                )
            )
        }
    }
}

@Composable
fun AiChatScreen(
    messages: List<Message>,
    onSendMessage: (String) -> Unit,
    onBack: () -> Unit
) {
    var inputText by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(NeurovaCream)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        // Chat Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 10.dp),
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
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(
                    text = "NEUROVA AI Guide",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        color = NeurovaNavy
                    )
                )
                Text(
                    text = "Always here to support you",
                    style = MaterialTheme.typography.bodySmall.copy(color = NeurovaSage)
                )
            }
        }

        HorizontalDivider(color = NeurovaBorder)

        // Messages List
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(messages) { msg ->
                AiChatMessageBubble(message = msg)
            }
        }

        // Quick Suggestions Row
        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val suggestions = listOf("Try deep breathing", "Exam anxiety tips", "Help me sleep", "5-4-3-2-1 Grounding")
            items(suggestions) { sugg ->
                Surface(
                    shape = PillShape,
                    color = Color.White,
                    border = androidx.compose.foundation.BorderStroke(1.dp, NeurovaBorder),
                    modifier = Modifier.clickable { onSendMessage(sugg) }
                ) {
                    Text(
                        text = sugg,
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontSize = 12.sp,
                            color = NeurovaNavy,
                            fontWeight = FontWeight.Medium
                        ),
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                    )
                }
            }
        }

        // Chat Input Bar (matching page 8 screenshot 2)
        Surface(
            color = Color.White,
            border = androidx.compose.foundation.BorderStroke(1.dp, NeurovaBorder),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = {}) {
                    Icon(Icons.Outlined.AttachFile, contentDescription = "Attach", tint = NeurovaTextSecondary)
                }

                OutlinedTextField(
                    value = inputText,
                    onValueChange = { inputText = it },
                    placeholder = { Text("Type a message...", style = MaterialTheme.typography.bodyMedium.copy(color = NeurovaTextHint)) },
                    shape = PillShape,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = NeurovaCream,
                        unfocusedContainerColor = NeurovaCream,
                        focusedBorderColor = NeurovaNavy,
                        unfocusedBorderColor = NeurovaBorder
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                )

                Spacer(modifier = Modifier.width(6.dp))

                IconButton(
                    onClick = {
                        if (inputText.isNotBlank()) {
                            onSendMessage(inputText)
                            inputText = ""
                        }
                    },
                    modifier = Modifier
                        .size(42.dp)
                        .background(NeurovaNavy, CircleShape)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Send,
                        contentDescription = "Send",
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun AiChatMessageBubble(message: Message) {
    val isMe = message.isFromMe

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (isMe) Arrangement.End else Arrangement.Start
    ) {
        if (!isMe) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .background(NeurovaSageLight, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "🌿", fontSize = 16.sp)
            }
            Spacer(modifier = Modifier.width(8.dp))
        }

        Surface(
            shape = RoundedCornerShape(
                topStart = 16.dp,
                topEnd = 16.dp,
                bottomStart = if (isMe) 16.dp else 4.dp,
                bottomEnd = if (isMe) 4.dp else 16.dp
            ),
            color = if (isMe) NeurovaNavy else Color.White,
            border = androidx.compose.foundation.BorderStroke(1.dp, if (isMe) NeurovaNavy else NeurovaBorder),
            modifier = Modifier.widthIn(max = 280.dp)
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = message.text,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = if (isMe) Color.White else NeurovaTextPrimary,
                        lineHeight = 20.sp
                    )
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = message.timeFormatted,
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontSize = 10.sp,
                        color = if (isMe) Color.White.copy(alpha = 0.7f) else NeurovaTextHint,
                        textAlign = TextAlign.End
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Composable
fun AiGuidanceScreen(
    onBack: () -> Unit
) {
    var activeBreathingExercise by remember { mutableStateOf(false) }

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
            title = "AI Guidance",
            onBackClick = onBack
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Coping Suggestions",
            style = MaterialTheme.typography.headlineSmall.copy(
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                color = NeurovaNavy
            )
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Deep breathing exercise with expandable interactive circle!
        NeurovaCard(
            onClick = { activeBreathingExercise = !activeBreathingExercise },
            backgroundColor = Color.White
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = "🌬️", fontSize = 24.sp)
                Spacer(modifier = Modifier.width(14.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Deep breathing exercise",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = NeurovaNavy)
                    )
                    Text(
                        text = "Calm your autonomic nervous system (4-7-8 method)",
                        style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextSecondary)
                    )
                }
                Icon(
                    imageVector = if (activeBreathingExercise) Icons.Default.ExpandLess else Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    tint = NeurovaNavy
                )
            }

            if (activeBreathingExercise) {
                Spacer(modifier = Modifier.height(16.dp))
                InteractiveBreathingCircle()
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        GuidanceItemCard(
            title = "Grounding technique (5-4-3-2-1)",
            description = "Anchor your awareness: 5 things you see, 4 you feel, 3 you hear, 2 you smell, 1 you taste.",
            icon = "👁️"
        )

        Spacer(modifier = Modifier.height(14.dp))

        GuidanceItemCard(
            title = "Journaling prompt",
            description = "“What emotion am I carrying right now, and what does it need from me?”",
            icon = "✍️"
        )

        Spacer(modifier = Modifier.height(14.dp))

        GuidanceItemCard(
            title = "Mindfulness meditation",
            description = "A 5-minute seated body scan to gently release tension from your neck and shoulders.",
            icon = "🧘"
        )
    }
}

@Composable
fun InteractiveBreathingCircle() {
    val infiniteTransition = rememberInfiniteTransition(label = "breathe")
    val scale by infiniteTransition.animateFloat(
        initialValue = 0.7f,
        targetValue = 1.3f,
        animationSpec = infiniteRepeatable(
            animation = tween(4000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale"
    )

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(140.dp),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size((90 * scale).dp)
                    .background(NeurovaSage.copy(alpha = 0.25f), CircleShape)
                    .border(2.dp, NeurovaSage, CircleShape)
            )
            Text(
                text = if (scale > 1.0f) "Inhale..." else "Exhale...",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = NeurovaNavy
                )
            )
        }
        Text(
            text = "Follow the rhythm slowly. Repeat 4 times.",
            style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextSecondary)
        )
    }
}

@Composable
fun GuidanceItemCard(
    title: String,
    description: String,
    icon: String
) {
    NeurovaCard(backgroundColor = Color.White) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top
        ) {
            Text(text = icon, fontSize = 24.sp)
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = NeurovaNavy)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextSecondary, lineHeight = 18.sp)
                )
            }
        }
    }
}

@Composable
fun ProfessionalHandoffScreen(
    onFindPsychologist: () -> Unit,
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

            // Serene plant illustration card (matching page 8 screenshot 4)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(240.dp)
                    .clip(RoundedCornerShape(26.dp))
                    .background(
                        brush = Brush.verticalGradient(
                            listOf(Color(0xFFE2F1ED), Color(0xFFCCE4D8))
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                BotanicalEmblem(modifier = Modifier.size(90.dp))
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Get Professional Support",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    color = NeurovaNavy
                )
            )

            Spacer(modifier = Modifier.height(20.dp))

            HandoffBulletRow(icon = Icons.Outlined.Share, text = "Share your assessment results")
            Spacer(modifier = Modifier.height(14.dp))
            HandoffBulletRow(icon = Icons.Outlined.Description, text = "Help prepare for your consultation")
            Spacer(modifier = Modifier.height(14.dp))
            HandoffBulletRow(icon = Icons.Outlined.PersonPin, text = "Connect with licensed professionals")
        }

        NeurovaButton(
            text = "Find a Psychologist",
            onClick = onFindPsychologist
        )
    }
}

@Composable
fun HandoffBulletRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    text: String
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .background(NeurovaSageLight, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(imageVector = icon, contentDescription = null, tint = NeurovaSage, modifier = Modifier.size(18.dp))
        }
        Spacer(modifier = Modifier.width(14.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge.copy(
                color = NeurovaNavy,
                fontWeight = FontWeight.Medium
            )
        )
    }
}
