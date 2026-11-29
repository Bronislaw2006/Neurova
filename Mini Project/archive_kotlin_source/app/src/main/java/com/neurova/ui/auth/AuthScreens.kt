package com.neurova.ui.auth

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
import com.neurova.domain.model.UserRole
import com.neurova.ui.components.*
import com.neurova.ui.theme.*

@Composable
fun SignInScreen(
    onSignInSuccess: () -> Unit,
    onCreateAccountClick: () -> Unit,
    onBack: () -> Unit,
    onQuickDemoLogin: (UserRole) -> Unit
) {
    var emailOrPhone by remember { mutableStateOf("user@neurova.demo") }
    var password by remember { mutableStateOf("password123") }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var showQuickRoleDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(NeurovaCream)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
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

            // Quick Role Switcher Pill for development convenience
            Surface(
                shape = PillShape,
                color = NeurovaSageLight,
                modifier = Modifier.clickable { showQuickRoleDialog = true }
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "⚡ Demo Switcher", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold, color = NeurovaSage))
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        BotanicalEmblem(modifier = Modifier.size(54.dp))
        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Welcome to",
            style = MaterialTheme.typography.headlineSmall.copy(
                fontFamily = FontFamily.Serif,
                color = NeurovaTextSecondary
            )
        )
        Text(
            text = "NEUROVA",
            style = MaterialTheme.typography.headlineMedium.copy(
                fontFamily = FontFamily.Serif,
                letterSpacing = 2.sp,
                fontWeight = FontWeight.Bold,
                color = NeurovaNavy
            )
        )
        Text(
            text = "Modern mental healthcare\nfor a brighter you",
            style = MaterialTheme.typography.bodyMedium.copy(
                color = NeurovaTextSecondary,
                textAlign = TextAlign.Center
            )
        )

        Spacer(modifier = Modifier.height(28.dp))

        NeurovaTextField(
            value = emailOrPhone,
            onValueChange = { emailOrPhone = it },
            label = "Email or phone",
            placeholder = "Enter email or phone number",
            leadingIcon = { Icon(Icons.Outlined.Person, contentDescription = null, tint = NeurovaTextSecondary) }
        )

        Spacer(modifier = Modifier.height(16.dp))

        NeurovaTextField(
            value = password,
            onValueChange = { password = it },
            label = "Password",
            placeholder = "Enter password",
            isPassword = true,
            leadingIcon = { Icon(Icons.Outlined.Lock, contentDescription = null, tint = NeurovaTextSecondary) }
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.End
        ) {
            Text(
                text = "Forgot password?",
                style = MaterialTheme.typography.bodySmall.copy(
                    color = NeurovaNavy,
                    fontWeight = FontWeight.SemiBold
                ),
                modifier = Modifier.clickable { /* Handle forgot password */ }
            )
        }

        if (errorMessage != null) {
            Text(
                text = errorMessage ?: "",
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(vertical = 4.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        NeurovaButton(
            text = "Sign In",
            showArrow = false,
            onClick = {
                if (emailOrPhone.isBlank() || password.isBlank()) {
                    errorMessage = "Please enter your email and password"
                } else {
                    onSignInSuccess()
                }
            }
        )

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            HorizontalDivider(modifier = Modifier.weight(1f), color = NeurovaBorder)
            Text(
                text = "  or continue with  ",
                style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextSecondary)
            )
            HorizontalDivider(modifier = Modifier.weight(1f), color = NeurovaBorder)
        }

        Spacer(modifier = Modifier.height(18.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            // Google
            SocialLoginButton(icon = "G", label = "Google") { onSignInSuccess() }
            Spacer(modifier = Modifier.width(16.dp))
            // Apple
            SocialLoginButton(icon = "", label = "Apple") { onSignInSuccess() }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier.padding(bottom = 20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Don't have an account? ",
                style = MaterialTheme.typography.bodyMedium.copy(color = NeurovaTextSecondary)
            )
            Text(
                text = "Create one",
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = NeurovaNavy,
                    fontWeight = FontWeight.Bold
                ),
                modifier = Modifier.clickable { onCreateAccountClick() }
            )
        }
    }

    if (showQuickRoleDialog) {
        AlertDialog(
            onDismissRequest = { showQuickRoleDialog = false },
            title = { Text("Select Demo Account", fontWeight = FontWeight.Bold, color = NeurovaNavy) },
            text = {
                Column {
                    Text("Instant switch without password typing:", style = MaterialTheme.typography.bodySmall)
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(
                        onClick = {
                            showQuickRoleDialog = false
                            onQuickDemoLogin(UserRole.PATIENT)
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = NeurovaNavy),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Patient / User (Sarah)")
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(
                        onClick = {
                            showQuickRoleDialog = false
                            onQuickDemoLogin(UserRole.PSYCHOLOGIST)
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = NeurovaTeal),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Doctor / Psychologist (Dr. Ananya)")
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(
                        onClick = {
                            showQuickRoleDialog = false
                            onQuickDemoLogin(UserRole.COUNSELLOR)
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = NeurovaSage),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Counsellor (Priya Sharma)")
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(
                        onClick = {
                            showQuickRoleDialog = false
                            onQuickDemoLogin(UserRole.ADMIN)
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF334155)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("System Administrator")
                    }
                }
            },
            confirmButton = {}
        )
    }
}

@Composable
fun SocialLoginButton(
    icon: String,
    label: String,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = Color.White,
        border = androidx.compose.foundation.BorderStroke(1.dp, NeurovaBorder),
        modifier = Modifier
            .size(54.dp)
            .clickable(onClick = onClick)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = icon,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = NeurovaNavy
            )
        }
    }
}

@Composable
fun CreateAccountScreen(
    role: UserRole,
    onCreateSuccess: () -> Unit,
    onBack: () -> Unit
) {
    var fullName by remember { mutableStateOf(if (role == UserRole.PATIENT) "Sarah Kapoor" else "Dr. Sarah Kapoor") }
    var email by remember { mutableStateOf(if (role == UserRole.PATIENT) "sarah@neurova.demo" else "dr.sarah@neurova.demo") }
    var phone by remember { mutableStateOf("+91 98200 44332") }
    var regNumber by remember { mutableStateOf(if (role != UserRole.PATIENT) "RCI-MH-2022-819" else "") }
    var password by remember { mutableStateOf("password123") }
    var agreedToTerms by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(NeurovaCream)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp),
            horizontalArrangement = Arrangement.Start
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
        }

        Spacer(modifier = Modifier.height(10.dp))
        BotanicalEmblem(modifier = Modifier.size(50.dp))
        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Create Account",
            style = MaterialTheme.typography.headlineMedium.copy(
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                color = NeurovaNavy
            )
        )
        Text(
            text = if (role == UserRole.PATIENT) "Join NEUROVA to track and heal together."
            else "Join NEUROVA as a ${if (role == UserRole.PSYCHOLOGIST) "Psychologist" else "Counsellor"}\nLet's take the first step together.",
            style = MaterialTheme.typography.bodyMedium.copy(
                color = NeurovaTextSecondary,
                textAlign = TextAlign.Center
            )
        )

        Spacer(modifier = Modifier.height(24.dp))

        NeurovaTextField(
            value = fullName,
            onValueChange = { fullName = it },
            label = "Full name",
            leadingIcon = { Icon(Icons.Outlined.Person, contentDescription = null, tint = NeurovaTextSecondary) }
        )

        Spacer(modifier = Modifier.height(14.dp))

        NeurovaTextField(
            value = email,
            onValueChange = { email = it },
            label = "Email address",
            leadingIcon = { Icon(Icons.Outlined.Mail, contentDescription = null, tint = NeurovaTextSecondary) }
        )

        Spacer(modifier = Modifier.height(14.dp))

        NeurovaTextField(
            value = phone,
            onValueChange = { phone = it },
            label = "Phone number",
            leadingIcon = { Icon(Icons.Outlined.Phone, contentDescription = null, tint = NeurovaTextSecondary) }
        )

        if (role != UserRole.PATIENT) {
            Spacer(modifier = Modifier.height(14.dp))
            NeurovaTextField(
                value = regNumber,
                onValueChange = { regNumber = it },
                label = "Professional Registration No.",
                leadingIcon = { Icon(Icons.Outlined.Badge, contentDescription = null, tint = NeurovaTextSecondary) }
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        NeurovaTextField(
            value = password,
            onValueChange = { password = it },
            label = "Password",
            isPassword = true,
            leadingIcon = { Icon(Icons.Outlined.Lock, contentDescription = null, tint = NeurovaTextSecondary) }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { agreedToTerms = !agreedToTerms },
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = agreedToTerms,
                onCheckedChange = { agreedToTerms = it },
                colors = CheckboxDefaults.colors(checkedColor = NeurovaNavy)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = "I agree to the Terms of Use and Professional Agreement",
                style = MaterialTheme.typography.bodySmall.copy(color = NeurovaTextPrimary)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        NeurovaButton(
            text = "Create Account",
            enabled = agreedToTerms && fullName.isNotBlank(),
            onClick = onCreateSuccess
        )

        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
fun OtpVerificationScreen(
    phoneNumber: String,
    onVerifySuccess: () -> Unit,
    onBack: () -> Unit
) {
    var digit1 by remember { mutableStateOf("4") }
    var digit2 by remember { mutableStateOf("7") }
    var digit3 by remember { mutableStateOf("1") }
    var digit4 by remember { mutableStateOf("2") }
    var digit5 by remember { mutableStateOf("9") }
    var digit6 by remember { mutableStateOf("8") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(NeurovaCream)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(24.dp),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start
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
            }

            Spacer(modifier = Modifier.height(16.dp))
            BotanicalEmblem(modifier = Modifier.size(54.dp))
            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = "OTP Verification",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    color = NeurovaNavy
                )
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Verify your number",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Medium,
                    color = NeurovaTextPrimary
                )
            )
            Text(
                text = "Enter the 6 digit code sent to\n$phoneNumber",
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = NeurovaTextSecondary,
                    textAlign = TextAlign.Center
                )
            )

            Spacer(modifier = Modifier.height(36.dp))

            // 6 digit boxes matching page 2 screenshot 3
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                DigitBox(digit = digit1)
                DigitBox(digit = digit2)
                DigitBox(digit = digit3)
                DigitBox(digit = digit4)
                DigitBox(digit = digit5)
                DigitBox(digit = digit6)
            }

            Spacer(modifier = Modifier.height(28.dp))

            Text(
                text = "Resend code in 00:26",
                style = MaterialTheme.typography.bodySmall.copy(
                    color = NeurovaTextSecondary
                )
            )
        }

        NeurovaButton(
            text = "Verify",
            onClick = onVerifySuccess
        )
    }
}

@Composable
fun DigitBox(digit: String) {
    Box(
        modifier = Modifier
            .size(46.dp)
            .background(Color.White, RoundedCornerShape(12.dp))
            .border(1.5.dp, if (digit.isNotEmpty()) NeurovaNavy else NeurovaBorder, RoundedCornerShape(12.dp)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = digit,
            style = MaterialTheme.typography.headlineSmall.copy(
                fontWeight = FontWeight.Bold,
                color = NeurovaNavy
            )
        )
    }
}
