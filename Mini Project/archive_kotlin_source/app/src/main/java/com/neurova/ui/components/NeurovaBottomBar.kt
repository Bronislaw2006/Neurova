package com.neurova.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.neurova.domain.model.UserRole
import com.neurova.ui.theme.*

data class BottomNavItem(
    val route: String,
    val title: String,
    val icon: ImageVector,
    val selectedIcon: ImageVector
)

@Composable
fun NeurovaBottomBar(
    currentRoute: String,
    role: UserRole,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val items = when (role) {
        UserRole.PATIENT -> listOf(
            BottomNavItem("user_home", "Home", Icons.Outlined.Home, Icons.Filled.Home),
            BottomNavItem("daily_checkin", "Check-in", Icons.Outlined.SentimentSatisfied, Icons.Filled.SentimentSatisfied),
            BottomNavItem("screening_hub", "Assessments", Icons.Outlined.Assignment, Icons.Filled.Assignment),
            BottomNavItem("ai_guide", "AI Guide", Icons.Outlined.AutoAwesome, Icons.Filled.AutoAwesome),
            BottomNavItem("appointments", "Appointments", Icons.Outlined.CalendarToday, Icons.Filled.CalendarMonth),
            BottomNavItem("user_profile", "Profile", Icons.Outlined.Person, Icons.Filled.Person)
        )
        UserRole.PSYCHOLOGIST -> listOf(
            BottomNavItem("prof_home", "Home", Icons.Outlined.Home, Icons.Filled.Home),
            BottomNavItem("prof_patients", "Patients", Icons.Outlined.Group, Icons.Filled.Group),
            BottomNavItem("prof_appointments", "Appointments", Icons.Outlined.CalendarToday, Icons.Filled.CalendarMonth),
            BottomNavItem("prof_reports", "Reports", Icons.Outlined.Description, Icons.Filled.Description),
            BottomNavItem("prof_profile", "Profile", Icons.Outlined.Person, Icons.Filled.Person)
        )
        UserRole.COUNSELLOR -> listOf(
            BottomNavItem("prof_home", "Home", Icons.Outlined.Home, Icons.Filled.Home),
            BottomNavItem("prof_patients", "Clients", Icons.Outlined.Group, Icons.Filled.Group),
            BottomNavItem("prof_appointments", "Appointments", Icons.Outlined.CalendarToday, Icons.Filled.CalendarMonth),
            BottomNavItem("prof_resources", "Resources", Icons.Outlined.MenuBook, Icons.Filled.MenuBook),
            BottomNavItem("prof_profile", "Profile", Icons.Outlined.Person, Icons.Filled.Person)
        )
        UserRole.ADMIN -> listOf(
            BottomNavItem("admin_home", "Home", Icons.Outlined.Dashboard, Icons.Filled.Dashboard),
            BottomNavItem("admin_users", "Users", Icons.Outlined.People, Icons.Filled.People),
            BottomNavItem("admin_professionals", "Doctors", Icons.Outlined.MedicalServices, Icons.Filled.MedicalServices),
            BottomNavItem("admin_assessments", "Assessments", Icons.Outlined.Assignment, Icons.Filled.Assignment),
            BottomNavItem("admin_settings", "Settings", Icons.Outlined.Settings, Icons.Filled.Settings)
        )
    }

    Surface(
        color = Color.White,
        shadowElevation = 8.dp,
        modifier = modifier
            .fillMaxWidth()
            .border(width = 1.dp, color = NeurovaBorder)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(vertical = 8.dp, horizontal = 4.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            items.forEach { item ->
                val isSelected = currentRoute == item.route
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .clip(CircleShape)
                        .clickable { onNavigate(item.route) }
                        .padding(horizontal = 6.dp, vertical = 4.dp)
                ) {
                    Icon(
                        imageVector = if (isSelected) item.selectedIcon else item.icon,
                        contentDescription = item.title,
                        tint = if (isSelected) NeurovaNavy else NeurovaTextSecondary,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = item.title,
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontSize = 10.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                            color = if (isSelected) NeurovaNavy else NeurovaTextSecondary
                        )
                    )
                }
            }
        }
    }
}
