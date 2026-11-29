package com.neurova.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.neurova.domain.model.MoodType
import com.neurova.ui.theme.*

@Composable
fun BotanicalEmblem(
    modifier: Modifier = Modifier,
    leafColor: Color = NeurovaSage
) {
    Canvas(modifier = modifier.size(54.dp)) {
        val w = size.width
        val h = size.height

        // Main center leaf
        val centerPath = Path().apply {
            moveTo(w * 0.5f, h * 0.15f)
            cubicTo(w * 0.72f, h * 0.35f, w * 0.72f, h * 0.65f, w * 0.5f, h * 0.9f)
            cubicTo(w * 0.28f, h * 0.65f, w * 0.28f, h * 0.35f, w * 0.5f, h * 0.15f)
            close()
        }
        drawPath(centerPath, color = leafColor)

        // Left leaf
        val leftPath = Path().apply {
            moveTo(w * 0.45f, h * 0.35f)
            cubicTo(w * 0.15f, h * 0.42f, w * 0.12f, h * 0.7f, w * 0.42f, h * 0.75f)
            cubicTo(w * 0.35f, h * 0.6f, w * 0.38f, h * 0.45f, w * 0.45f, h * 0.35f)
            close()
        }
        drawPath(leftPath, color = leafColor.copy(alpha = 0.8f))

        // Right leaf
        val rightPath = Path().apply {
            moveTo(w * 0.55f, h * 0.35f)
            cubicTo(w * 0.85f, h * 0.42f, w * 0.88f, h * 0.7f, w * 0.58f, h * 0.75f)
            cubicTo(w * 0.65f, h * 0.6f, w * 0.62f, h * 0.45f, w * 0.55f, h * 0.35f)
            close()
        }
        drawPath(rightPath, color = leafColor.copy(alpha = 0.85f))

        // Center stem line
        drawLine(
            color = Color.White.copy(alpha = 0.6f),
            start = Offset(w * 0.5f, h * 0.25f),
            end = Offset(w * 0.5f, h * 0.88f),
            strokeWidth = 2.5f,
            cap = StrokeCap.Round
        )
    }
}

@Composable
fun BotanicalCornerDecoration(
    modifier: Modifier = Modifier,
    alpha: Float = 0.35f
) {
    Canvas(modifier = modifier.size(120.dp, 100.dp)) {
        val w = size.width
        val h = size.height
        val leaf = Path().apply {
            moveTo(0f, 0f)
            cubicTo(w * 0.8f, h * 0.2f, w * 0.9f, h * 0.8f, w * 0.2f, h)
            cubicTo(w * 0.4f, h * 0.5f, w * 0.1f, h * 0.3f, 0f, 0f)
            close()
        }
        drawPath(leaf, color = NeurovaSage.copy(alpha = alpha))
    }
}

@Composable
fun NeurovaBrandHeader(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        BotanicalEmblem(modifier = Modifier.size(56.dp))
        Spacer(modifier = Modifier.height(10.dp))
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
            text = "Your mind matters.",
            style = MaterialTheme.typography.bodyMedium.copy(
                color = NeurovaTextSecondary,
                fontWeight = FontWeight.Normal
            )
        )
    }
}

@Composable
fun NeurovaButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    showArrow: Boolean = true,
    containerColor: Color = NeurovaNavy,
    contentColor: Color = Color.White
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        shape = PillShape,
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = contentColor,
            disabledContainerColor = containerColor.copy(alpha = 0.4f),
            disabledContentColor = contentColor.copy(alpha = 0.6f)
        ),
        contentPadding = PaddingValues(horizontal = 24.dp, vertical = 14.dp),
        modifier = modifier
            .fillMaxWidth()
            .height(54.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = text,
                style = MaterialTheme.typography.labelLarge.copy(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
            )
            if (showArrow) {
                Spacer(modifier = Modifier.width(8.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

@Composable
fun NeurovaOutlinedButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    borderColor: Color = NeurovaBorder,
    textColor: Color = NeurovaNavy
) {
    OutlinedButton(
        onClick = onClick,
        shape = PillShape,
        border = ButtonDefaults.outlinedButtonBorder.copy(brush = Brush.linearGradient(listOf(borderColor, borderColor))),
        colors = ButtonDefaults.outlinedButtonColors(
            contentColor = textColor,
            containerColor = Color.Transparent
        ),
        modifier = modifier
            .fillMaxWidth()
            .height(52.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge.copy(
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold
            )
        )
    }
}

@Composable
fun NeurovaCard(
    modifier: Modifier = Modifier,
    backgroundColor: Color = Color.White,
    borderColor: Color = NeurovaBorder,
    elevation: Dp = 0.dp,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val clickableMod = if (onClick != null) {
        Modifier.clickable(onClick = onClick)
    } else Modifier

    Surface(
        shape = CardShape,
        color = backgroundColor,
        shadowElevation = elevation,
        modifier = modifier
            .fillMaxWidth()
            .border(1.dp, borderColor, CardShape)
            .then(clickableMod)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            content = content
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NeurovaTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String = "",
    modifier: Modifier = Modifier,
    isPassword: Boolean = false,
    leadingIcon: @Composable (() -> Unit)? = null,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default
) {
    var passwordVisible by remember { mutableStateOf(false) }

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label, style = MaterialTheme.typography.bodyMedium) },
        placeholder = { Text(placeholder, style = MaterialTheme.typography.bodyMedium.copy(color = NeurovaTextHint)) },
        leadingIcon = leadingIcon,
        trailingIcon = if (isPassword) {
            {
                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Icon(
                        imageVector = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                        contentDescription = "Toggle password visibility",
                        tint = NeurovaTextSecondary
                    )
                }
            }
        } else null,
        visualTransformation = if (isPassword && !passwordVisible) PasswordVisualTransformation() else VisualTransformation.None,
        singleLine = true,
        shape = RoundedCornerShape(14.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
            focusedBorderColor = NeurovaNavy,
            unfocusedBorderColor = NeurovaBorder,
            focusedTextColor = NeurovaTextPrimary,
            unfocusedTextColor = NeurovaTextPrimary
        ),
        keyboardOptions = keyboardOptions,
        keyboardActions = keyboardActions,
        modifier = modifier
            .fillMaxWidth()
            .height(60.dp)
    )
}

@Composable
fun NeurovaTopBar(
    title: String,
    onBackClick: (() -> Unit)? = null,
    subtitle: String? = null,
    actions: @Composable RowScope.() -> Unit = {}
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f)
        ) {
            if (onBackClick != null) {
                IconButton(
                    onClick = onBackClick,
                    modifier = Modifier
                        .size(38.dp)
                        .background(Color.White, CircleShape)
                        .border(1.dp, NeurovaBorder, CircleShape)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = NeurovaNavy,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
            }
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        color = NeurovaNavy,
                        fontSize = 20.sp
                    )
                )
                if (subtitle != null) {
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = NeurovaTextSecondary
                        )
                    )
                }
            }
        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
            content = actions
        )
    }
}

@Composable
fun MoodSelector(
    selectedMood: MoodType?,
    onMoodSelected: (MoodType) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        val moods = listOf(
            MoodType.VERY_LOW,
            MoodType.LOW,
            MoodType.OKAY,
            MoodType.GOOD,
            MoodType.GREAT
        )

        moods.forEach { mood ->
            val isSelected = selectedMood == mood
            val moodColor = when (mood) {
                MoodType.VERY_LOW -> MoodVeryLowColor
                MoodType.LOW -> MoodLowColor
                MoodType.OKAY -> MoodOkayColor
                MoodType.GOOD -> MoodGoodColor
                MoodType.GREAT -> MoodGreatColor
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .clickable { onMoodSelected(mood) }
                    .padding(4.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .background(
                            color = if (isSelected) moodColor.copy(alpha = 0.2f) else Color.White,
                            shape = CircleShape
                        )
                        .border(
                            width = if (isSelected) 2.5.dp else 1.dp,
                            color = if (isSelected) moodColor else NeurovaBorder,
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = mood.emoji,
                        fontSize = 26.sp
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = mood.label,
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontSize = 11.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                        color = if (isSelected) NeurovaNavy else NeurovaTextSecondary
                    )
                )
            }
        }
    }
}

@Composable
fun ScoreRangeBar(
    score: Int,
    maxScore: Int,
    ranges: List<Pair<String, IntRange>>
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(14.dp)
                .clip(PillShape)
        ) {
            val colors = listOf(
                Color(0xFF81C784), // Minimal green
                Color(0xFFFFD54F), // Mild yellow
                Color(0xFFFFB74D), // Moderate orange
                Color(0xFFFF8A65), // Moderately severe
                Color(0xFFE57373)  // Severe red
            )
            ranges.forEachIndexed { index, (label, range) ->
                val weight = (range.last - range.first + 1).toFloat()
                Box(
                    modifier = Modifier
                        .weight(weight)
                        .fillMaxHeight()
                        .background(colors.getOrElse(index) { Color.LightGray })
                )
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            ranges.forEach { (label, range) ->
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = label,
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontSize = 10.sp,
                            color = NeurovaTextSecondary
                        )
                    )
                    Text(
                        text = "(${range.first}-${range.last})",
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontSize = 9.sp,
                            color = NeurovaTextHint
                        )
                    )
                }
            }
        }
    }
}

@Composable
fun SleepArcGauge(
    hours: Float,
    targetHours: Float = 8f,
    modifier: Modifier = Modifier
) {
    val progress = (hours / targetHours).coerceIn(0f, 1f)
    val animatedProgress by animateFloatAsState(targetValue = progress, label = "sleepProgress")

    Box(
        modifier = modifier
            .size(190.dp)
            .padding(8.dp),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val strokeWidth = 14.dp.toPx()
            val diameter = size.minDimension - strokeWidth
            val arcSize = Size(diameter, diameter)
            val topLeft = Offset(strokeWidth / 2, strokeWidth / 2)

            // Background Arc (180 degrees bottom, or 240 degrees)
            drawArc(
                color = Color(0xFFE2E8F0),
                startAngle = 150f,
                sweepAngle = 240f,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
            )

            // Progress Arc
            drawArc(
                brush = Brush.sweepGradient(
                    listOf(Color(0xFF38BDF8), Color(0xFF2563EB), Color(0xFF1E3A8A))
                ),
                startAngle = 150f,
                sweepAngle = 240f * animatedProgress,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
            )
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "🌙", fontSize = 24.sp)
            val h = hours.toInt()
            val m = ((hours - h) * 60).toInt()
            Text(
                text = "${h}h ${m}m",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = NeurovaNavy
                )
            )
            Text(
                text = "Total Sleep",
                style = MaterialTheme.typography.bodySmall.copy(
                    color = NeurovaTextSecondary
                )
            )
        }
    }
}

@Composable
fun WeeklySleepBarChart(
    days: List<Pair<String, Float>>, // e.g. "Mon" to 8f, "Tue" to 6.8f...
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(130.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Bottom
    ) {
        val maxVal = 10f
        days.forEach { (day, h) ->
            val ratio = (h / maxVal).coerceIn(0.1f, 1f)
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Bottom,
                modifier = Modifier.weight(1f)
            ) {
                Box(
                    modifier = Modifier
                        .width(18.dp)
                        .fillMaxHeight(ratio)
                        .clip(RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp))
                        .background(
                            brush = Brush.verticalGradient(
                                listOf(Color(0xFF60A5FA), Color(0xFF2563EB))
                            )
                        )
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = day,
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontSize = 11.sp,
                        color = NeurovaTextSecondary
                    )
                )
            }
        }
    }
}

@Composable
fun SimpleLineTrendChart(
    labels: List<String>,
    series1: List<Float>, // e.g. Mood (Teal)
    series2: List<Float>? = null, // e.g. Stress (Purple)
    series1Color: Color = NeurovaTeal,
    series2Color: Color = NeurovaLavenderDark,
    modifier: Modifier = Modifier
) {
    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(160.dp)
            .padding(top = 10.dp, bottom = 24.dp, start = 8.dp, end = 8.dp)
    ) {
        val w = size.width
        val h = size.height
        val maxVal = 40f

        // Draw horizontal grid lines
        for (i in 0..4) {
            val y = h * (i / 4f)
            drawLine(
                color = Color(0xFFE2E8F0),
                start = Offset(0f, y),
                end = Offset(w, y),
                strokeWidth = 1f
            )
        }

        // Draw Series 1
        if (series1.size > 1) {
            val path1 = Path()
            val stepX = w / (series1.size - 1)
            series1.forEachIndexed { index, value ->
                val x = index * stepX
                val y = h - (value / maxVal) * h
                if (index == 0) path1.moveTo(x, y) else path1.lineTo(x, y)
                drawCircle(color = series1Color, radius = 4.dp.toPx(), center = Offset(x, y))
            }
            drawPath(path1, color = series1Color, style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round))
        }

        // Draw Series 2
        if (series2 != null && series2.size > 1) {
            val path2 = Path()
            val stepX = w / (series2.size - 1)
            series2.forEachIndexed { index, value ->
                val x = index * stepX
                val y = h - (value / maxVal) * h
                if (index == 0) path2.moveTo(x, y) else path2.lineTo(x, y)
                drawCircle(color = series2Color, radius = 4.dp.toPx(), center = Offset(x, y))
            }
            drawPath(path2, color = series2Color, style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round))
        }
    }
}
