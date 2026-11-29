package com.neurova.ui.user.profile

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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.neurova.domain.model.User
import com.neurova.ui.components.*
import com.neurova.ui.theme.*

@Composable
fun UserProfileScreen(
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

        // Profile Avatar Card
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
                        .background(NeurovaPeach)
                        .border(2.dp, NeurovaPeachDark.copy(alpha = 0.5f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "👩", fontSize = 38.sp)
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
                    text = "${user.occupation} • ${user.age} yrs",
                    style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextSecondary)
                )

                Text(
                    text = user.location,
                    style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextHint, fontSize = 11.sp)
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Menu items
        ProfileMenuItem(icon = Icons.Outlined.Person, title = "Personal Information") {}
        Spacer(modifier = Modifier.height(10.dp))
        ProfileMenuItem(icon = Icons.Outlined.HealthAndSafety, title = "Mental Wellbeing Details") {}
        Spacer(modifier = Modifier.height(10.dp))
        ProfileMenuItem(icon = Icons.Outlined.Notifications, title = "Notification Preferences") {}
        Spacer(modifier = Modifier.height(10.dp))
        ProfileMenuItem(icon = Icons.Outlined.Lock, title = "Security & Privacy") {}
        Spacer(modifier = Modifier.height(10.dp))
        ProfileMenuItem(icon = Icons.Outlined.HelpOutline, title = "Help & Support") {}

        Spacer(modifier = Modifier.height(24.dp))

        // Logout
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
fun ProfileMenuItem(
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
