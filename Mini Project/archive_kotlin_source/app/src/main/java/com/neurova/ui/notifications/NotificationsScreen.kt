package com.neurova.ui.notifications

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.neurova.domain.model.InAppNotification
import com.neurova.ui.theme.CardShape
import com.neurova.ui.components.NeurovaTopBar
import com.neurova.ui.theme.*

@Composable
fun NotificationsScreen(
    notifications: List<InAppNotification>,
    onNotificationClick: (InAppNotification) -> Unit,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(NeurovaCream)
            .statusBarsPadding()
            .padding(horizontal = 20.dp)
    ) {
        NeurovaTopBar(
            title = "Notifications",
            onBackClick = onBack
        )

        Spacer(modifier = Modifier.height(10.dp))

        if (notifications.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(text = "No notifications yet", color = NeurovaTextSecondary)
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(notifications) { notif ->
                    Surface(
                        shape = CardShape,
                        color = Color.White,
                        border = androidx.compose.foundation.BorderStroke(1.dp, if (!notif.isRead) NeurovaSage else NeurovaBorder),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(CardShape)
                            .clickable { onNotificationClick(notif) }
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .background(if (!notif.isRead) NeurovaSageLight else NeurovaCream, CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Notifications,
                                    contentDescription = null,
                                    tint = if (!notif.isRead) NeurovaSage else NeurovaTextSecondary,
                                    modifier = Modifier.size(20.dp)
                                )
                            }

                            Spacer(modifier = Modifier.width(12.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = notif.title,
                                        style = MaterialTheme.typography.titleMedium.copy(
                                            fontWeight = if (!notif.isRead) FontWeight.Bold else FontWeight.SemiBold,
                                            color = NeurovaNavy
                                        )
                                    )
                                    Text(
                                        text = notif.timeFormatted,
                                        style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextHint, fontSize = 10.sp)
                                    )
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = notif.message,
                                    style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextSecondary, lineHeight = 18.sp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
