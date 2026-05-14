package com.example.fitpulse.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.PaintingStyle.Companion.Stroke
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.*
import androidx.navigation.NavController
import com.example.fitpulse.data.SampleData
import com.example.fitpulse.ui.theme.*
import com.example.fitpulse.viewmodel.FitViewModel
import kotlinx.coroutines.delay

@Composable
fun WorkoutDetailScreen(navController: NavController, viewModel: FitViewModel) {
    val plan = viewModel.selectedPlan ?: return

    var isStarted by remember { mutableStateOf(false) }
    var seconds by remember { mutableStateOf(0) }
    var currentExercise by remember { mutableStateOf(0) }

    // sample exercises for the plan
    val exercises = remember {
        listOf(
            "Warm Up — Light Cardio",
            "Push Ups — 3 × 15",
            "Squats — 3 × 20",
            "Plank Hold — 3 × 45s",
            "Jumping Jacks — 3 × 30",
            "Mountain Climbers — 3 × 20",
            "Cool Down — Stretching"
        ).take(plan.exercises.coerceAtMost(7))
    }

    // timer
    LaunchedEffect(isStarted) {
        if (isStarted) {
            while (isStarted) {
                delay(1000)
                seconds++
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepPurple)
            .verticalScroll(rememberScrollState())
    ) {
        // header with gradient
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
                .background(
                    Brush.linearGradient(plan.gradient.map { Color(it) })
                )
        ) {
            // back button
            IconButton(
                onClick = { navController.popBackStack() },
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(16.dp)
                    .background(Color.Black.copy(alpha = 0.3f), CircleShape)
            ) {
                Icon(Icons.Filled.ArrowBack, null, tint = Color.White)
            }

            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(20.dp)
            ) {
                Text(plan.emoji, fontSize = 40.sp)
                Text(
                    plan.name,
                    color = Color.White,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "${plan.duration} • ${plan.level} • ${plan.calories} kcal",
                    color = Color.White.copy(alpha = 0.8f),
                    fontSize = 14.sp
                )
            }
        }

        // timer section
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = CardDark)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // animated timer ring
                Box(
                    modifier = Modifier.size(120.dp),
                    contentAlignment = Alignment.Center
                ) {
                    val infiniteTransition = rememberInfiniteTransition(label = "timer")
                    val rotation by infiniteTransition.animateFloat(
                        initialValue = 0f,
                        targetValue = if (isStarted) 360f else 0f,
                        animationSpec = infiniteRepeatable(
                            tween(2000, easing = LinearEasing)
                        ),
                        label = "timerRot"
                    )

                    androidx.compose.foundation.Canvas(
                        modifier = Modifier.size(120.dp)
                    ) {
                        drawArc(
                            color = DividerColor,
                            startAngle = 0f,
                            sweepAngle = 360f,
                            useCenter = false,
                            style = Stroke(8f, cap = StrokeCap.Round)
                        )
                        if (isStarted) {
                            drawArc(
                                brush = Brush.sweepGradient(listOf(Gold, LightPurple)),
                                startAngle = rotation,
                                sweepAngle = 180f,
                                useCenter = false,
                                style = Stroke(8f, cap = StrokeCap.Round)
                            )
                        }
                    }

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            formatTime(seconds),
                            color = TextPrimary,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            if (isStarted) "Active" else "Ready",
                            color = if (isStarted) NeonGreen else TextSecondary,
                            fontSize = 12.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // start/pause button
                Button(
                    onClick = { isStarted = !isStarted },
                    modifier = Modifier
                        .fillMaxWidth(0.7f)
                        .height(52.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isStarted)
                            Color(0xFFFF6D00) else Gold
                    )
                ) {
                    Text(
                        if (isStarted) "⏸ Pause" else "▶ Start Workout",
                        color = DeepPurple,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        // exercise list
        Text(
            "Exercise List",
            color = TextPrimary,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(start = 16.dp, top = 8.dp, bottom = 8.dp)
        )

        Column(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            exercises.forEachIndexed { index, exercise ->
                val isDone = index < currentExercise
                val isCurrent = index == currentExercise && isStarted

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            if (isStarted) currentExercise = index
                        },
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = when {
                            isCurrent -> MidPurple
                            isDone    -> CardDark.copy(alpha = 0.5f)
                            else      -> CardDark
                        }
                    ),
                    border = if (isCurrent)
                        BorderStroke(1.dp, Gold) else null
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .background(
                                    if (isDone) NeonGreen.copy(0.2f)
                                    else if (isCurrent) Gold.copy(0.2f)
                                    else DividerColor,
                                    CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                if (isDone) "✓" else "${index + 1}",
                                color = if (isDone) NeonGreen
                                else if (isCurrent) Gold
                                else TextSecondary,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Text(
                            exercise,
                            color = if (isDone) TextSecondary else TextPrimary,
                            fontSize = 14.sp,
                            fontWeight = if (isCurrent) FontWeight.Bold
                            else FontWeight.Normal
                        )

                        if (isCurrent) {
                            Spacer(modifier = Modifier.weight(1f))
                            Text("← Now", color = Gold, fontSize = 12.sp)
                        }
                    }
                }
            }
        }

        // complete button
        Spacer(modifier = Modifier.height(20.dp))
        Button(
            onClick = { navController.popBackStack() },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .padding(horizontal = 16.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = NeonGreen)
        ) {
            Text(
                "✅ Complete Workout",
                color = DeepPurple,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

fun formatTime(seconds: Int): String {
    val m = seconds / 60
    val s = seconds % 60
    return "%02d:%02d".format(m, s)
}