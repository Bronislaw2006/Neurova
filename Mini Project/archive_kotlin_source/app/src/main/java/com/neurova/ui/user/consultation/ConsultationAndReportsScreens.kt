package com.neurova.ui.user.consultation

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.neurova.domain.model.ClinicalReport
import com.neurova.domain.model.Message
import com.neurova.ui.components.*
import com.neurova.ui.theme.*

@Composable
fun UserChatScreen(
    doctorName: String = "Dr. Ananya Rao",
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
        // Chat Header (matching page 11 screenshot 2)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onBack,
                modifier = Modifier
                    .size(36.dp)
                    .background(Color.White, CircleShape)
                    .border(1.dp, NeurovaBorder, CircleShape)
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = NeurovaNavy)
            }

            Spacer(modifier = Modifier.width(10.dp))

            Box(
                modifier = Modifier
                    .size(42.dp)
                    .background(NeurovaSageLight, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "👩‍⚕️", fontSize = 22.sp)
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = doctorName,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = NeurovaNavy
                    )
                )
                Text(
                    text = "• Online",
                    style = MaterialTheme.typography.bodySmall.copy(color = NeurovaSuccess, fontSize = 11.sp)
                )
            }

            IconButton(onClick = {}) {
                Icon(Icons.Outlined.Search, contentDescription = "Search", tint = NeurovaNavy)
            }
        }

        HorizontalDivider(color = NeurovaBorder)

        // Messages List
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(messages) { msg ->
                val isMe = msg.isFromMe
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = if (isMe) Arrangement.End else Arrangement.Start
                ) {
                    Surface(
                        shape = RoundedCornerShape(
                            topStart = 16.dp,
                            topEnd = 16.dp,
                            bottomStart = if (isMe) 16.dp else 4.dp,
                            bottomEnd = if (isMe) 4.dp else 16.dp
                        ),
                        color = if (isMe) Color(0xFFE2EAFC) else Color.White,
                        border = androidx.compose.foundation.BorderStroke(1.dp, if (isMe) Color(0xFFC7D7F0) else NeurovaBorder),
                        modifier = Modifier.widthIn(max = 280.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = msg.text,
                                style = MaterialTheme.typography.bodyMedium.copy(color = NeurovaNavy, lineHeight = 20.sp)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "${msg.timeFormatted} ✓✓",
                                style = MaterialTheme.typography.bodySmall.copy(
                                    fontSize = 10.sp,
                                    color = NeurovaTextHint,
                                    textAlign = TextAlign.End
                                ),
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }
            }
        }

        // Input bar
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
                    Icon(Icons.Outlined.AttachFile, contentDescription = "Attachment", tint = NeurovaTextSecondary)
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

                IconButton(onClick = {}) {
                    Icon(Icons.Outlined.SentimentSatisfied, contentDescription = "Emoji", tint = NeurovaTextSecondary)
                }

                IconButton(
                    onClick = {
                        if (inputText.isNotBlank()) {
                            onSendMessage(inputText)
                            inputText = ""
                        }
                    },
                    modifier = Modifier
                        .size(40.dp)
                        .background(NeurovaNavy, CircleShape)
                ) {
                    Icon(Icons.AutoMirrored.Filled.Send, contentDescription = "Send", tint = Color.White, modifier = Modifier.size(18.dp))
                }
            }
        }
    }
}

@Composable
fun VideoConsultationScreen(
    title: String = "Session with Dr. Ananya Rao",
    onEndSession: () -> Unit
) {
    var isMuted by remember { mutableStateOf(false) }
    var isCameraOff by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0F172A))
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Top Bar with Timer and End button (matching page 14 screenshot 1)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = onEndSession,
                        modifier = Modifier.background(Color(0x33FFFFFF), CircleShape)
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = title,
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        )
                        Text(
                            text = "00:24:16",
                            style = MaterialTheme.typography.bodySmall.copy(color = Color(0xFF94A3B8))
                        )
                    }
                }

                Button(
                    onClick = onEndSession,
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEF4444)),
                    shape = PillShape,
                    modifier = Modifier.height(36.dp)
                ) {
                    Text("End", color = Color.White, fontWeight = FontWeight.Bold)
                }
            }

            // Main Video Area
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(Color(0xFF1E293B)),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(
                        modifier = Modifier
                            .size(130.dp)
                            .background(Color(0xFF334155), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "👩‍⚕️", fontSize = 64.sp)
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "Dr. Ananya Rao",
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    )
                    Text(
                        text = "Video Consultation (Active)",
                        style = MaterialTheme.typography.bodyMedium.copy(color = Color(0xFF94A3B8))
                    )
                }

                // Self-view PiP in top-right
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(16.dp)
                        .size(100.dp, 130.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color(0xFF475569))
                        .border(1.5.dp, Color(0xFF64748B), RoundedCornerShape(16.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "👩", fontSize = 42.sp)
                }
            }

            // Bottom Controls Bar (Mic, Camera, Chat, Share, More)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 24.dp, horizontal = 20.dp),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                VideoControlButton(
                    label = "Mic",
                    icon = if (isMuted) Icons.Filled.MicOff else Icons.Filled.Mic,
                    isActive = !isMuted,
                    onClick = { isMuted = !isMuted }
                )
                VideoControlButton(
                    label = "Camera",
                    icon = if (isCameraOff) Icons.Filled.VideocamOff else Icons.Filled.Videocam,
                    isActive = !isCameraOff,
                    onClick = { isCameraOff = !isCameraOff }
                )
                VideoControlButton(
                    label = "Chat",
                    icon = Icons.Outlined.Chat,
                    isActive = false,
                    onClick = {}
                )
                VideoControlButton(
                    label = "Share",
                    icon = Icons.Outlined.ScreenShare,
                    isActive = false,
                    onClick = {}
                )
                VideoControlButton(
                    label = "More",
                    icon = Icons.Outlined.MoreHoriz,
                    isActive = false,
                    onClick = {}
                )
            }
        }
    }
}

@Composable
fun VideoControlButton(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    isActive: Boolean,
    onClick: () -> Unit
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        IconButton(
            onClick = onClick,
            modifier = Modifier
                .size(50.dp)
                .background(if (isActive) Color(0xFF334155) else Color(0xFFEF4444), CircleShape)
        ) {
            Icon(imageVector = icon, contentDescription = label, tint = Color.White)
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(text = label, style = MaterialTheme.typography.bodySmall.copy(color = Color(0xFF94A3B8), fontSize = 11.sp))
    }
}

@Composable
fun SessionSummaryScreen(
    onViewFullSummary: () -> Unit,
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
                title = "Session Summary",
                onBackClick = onBack
            )

            Spacer(modifier = Modifier.height(10.dp))

            BotanicalEmblem(modifier = Modifier.size(50.dp))
            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Session Summary",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    color = NeurovaNavy
                )
            )

            Text(
                text = "Here's a summary of your consultation with Dr. Ananya Rao.",
                style = MaterialTheme.typography.bodyMedium.copy(color = NeurovaTextSecondary)
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Key Discussion Points Card (matching page 12 screenshot 1)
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
                                .size(28.dp)
                                .background(NeurovaSageLight, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.Check, contentDescription = null, tint = NeurovaSage, modifier = Modifier.size(16.dp))
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "Key Discussion Points",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = NeurovaNavy)
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    SummaryBulletItem(icon = Icons.Outlined.Chat, text = "Anxiety related to exams")
                    Spacer(modifier = Modifier.height(12.dp))
                    SummaryBulletItem(icon = Icons.Outlined.Lightbulb, text = "Sleep difficulties")
                    Spacer(modifier = Modifier.height(12.dp))
                    SummaryBulletItem(icon = Icons.Outlined.BookmarkBorder, text = "Coping strategies discussed")
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Detailed clinical cards (matching page 12 screenshot 2)
            ClinicalDetailCard(
                icon = "🙂",
                title = "Mood & Emotional Health",
                description = "Explored current stress levels and emotional wellbeing."
            )

            Spacer(modifier = Modifier.height(12.dp))

            ClinicalDetailCard(
                icon = "👤",
                title = "Thought Patterns",
                description = "Discussed negative thought patterns and triggers."
            )

            Spacer(modifier = Modifier.height(12.dp))

            ClinicalDetailCard(
                icon = "🌿",
                title = "Coping Strategies",
                description = "Practised breathing exercises and built a routine for better sleep."
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        NeurovaButton(
            text = "View Full Summary",
            onClick = onViewFullSummary
        )
    }
}

@Composable
fun SummaryBulletItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    text: String
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(imageVector = icon, contentDescription = null, tint = NeurovaNavy, modifier = Modifier.size(18.dp))
        Spacer(modifier = Modifier.width(12.dp))
        Text(text = text, style = MaterialTheme.typography.bodyMedium.copy(color = NeurovaTextPrimary))
    }
}

@Composable
fun ClinicalDetailCard(
    icon: String,
    title: String,
    description: String
) {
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
                    .size(42.dp)
                    .background(NeurovaCream, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(text = icon, fontSize = 20.sp)
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = NeurovaNavy)
                )
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextSecondary)
                )
            }
            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, tint = NeurovaTextHint, modifier = Modifier.size(18.dp))
        }
    }
}

@Composable
fun ReportsScreen(
    reports: List<ClinicalReport>,
    onViewReport: (ClinicalReport) -> Unit,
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
            title = "Reports",
            onBackClick = onBack
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Assessment Reports",
            style = MaterialTheme.typography.headlineSmall.copy(
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                color = NeurovaNavy
            )
        )

        Spacer(modifier = Modifier.height(18.dp))

        // Report Cards (matching page 12 screenshot 4)
        reports.forEach { report ->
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
                            .background(NeurovaSageLight, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Outlined.Description, contentDescription = null, tint = NeurovaSage, modifier = Modifier.size(24.dp))
                    }
                    Spacer(modifier = Modifier.width(14.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = report.title,
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = NeurovaNavy)
                        )
                        Text(
                            text = report.dateDisplay,
                            style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextSecondary)
                        )
                    }
                    Button(
                        onClick = { onViewReport(report) },
                        shape = PillShape,
                        colors = ButtonDefaults.buttonColors(containerColor = NeurovaNavy),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                        modifier = Modifier.height(34.dp)
                    ) {
                        Text("View", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}
