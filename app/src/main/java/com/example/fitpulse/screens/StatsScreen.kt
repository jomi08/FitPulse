package com.example.fitpulse.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.navigation.NavController
import com.example.fitpulse.data.SampleData
import com.example.fitpulse.ui.theme.*
import com.example.fitpulse.viewmodel.FitViewModel
import kotlin.math.max

@Composable
fun StatsScreen(navController: NavController, viewModel: FitViewModel) {
    val stats = viewModel.userStats

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepPurple)
            .verticalScroll(rememberScrollState())
    ) {
        // header
        Column(modifier = Modifier.padding(16.dp)) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                "📊 My Stats",
                color = TextPrimary,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
            Text("Your fitness journey", color = TextSecondary, fontSize = 14.sp)
        }

        // XP level card
        XPLevelCard(stats.level, stats.xp, stats.maxXp)

        Spacer(modifier = Modifier.height(16.dp))

        // weekly bar chart
        Text(
            "Weekly Calories Burned",
            color = TextPrimary,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        )
        WeeklyBarChart()

        Spacer(modifier = Modifier.height(16.dp))

        // body stats ring charts
        Text(
            "Body Metrics",
            color = TextPrimary,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            RingStatCard("Workouts", stats.workoutsCompleted,
                50, "💪", Gold, Modifier.weight(1f))
            RingStatCard("Streak", stats.streak,
                30, "🔥", Color(0xFFFF6D00), Modifier.weight(1f))
            RingStatCard("Hours", stats.totalMinutes / 60,
                100, "⏱️", NeonGreen, Modifier.weight(1f))
        }

        Spacer(modifier = Modifier.height(16.dp))

        // achievements
        Text(
            "Achievements",
            color = TextPrimary,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        )

        Column(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            SampleData.achievements.forEach { achievement ->
                AchievementRow(achievement)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
fun XPLevelCard(level: Int, xp: Int, maxXp: Int) {
    val progress = xp.toFloat() / maxXp.toFloat()
    val animatedProgress by animateFloatAsState(
        targetValue = progress,
        animationSpec = tween(1200, easing = EaseOutCubic),
        label = "xpProgress"
    )

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = CardDark)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.horizontalGradient(
                        listOf(DarkPurple, CardDark)
                    )
                )
                .padding(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // level badge
                Box(
                    modifier = Modifier
                        .size(70.dp)
                        .background(
                            Brush.radialGradient(
                                listOf(Gold.copy(0.4f), DarkPurple)
                            ),
                            CircleShape
                        )
                        .border(2.dp, Gold, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("⭐", fontSize = 16.sp)
                        Text(
                            "Lv.$level",
                            color = Gold,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            "Level $level",
                            color = TextPrimary,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "$xp / $maxXp XP",
                            color = Gold,
                            fontSize = 13.sp
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(50))
                            .background(DividerColor)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(animatedProgress)
                                .fillMaxHeight()
                                .clip(RoundedCornerShape(50))
                                .background(
                                    Brush.horizontalGradient(
                                        listOf(Gold, GoldLight)
                                    )
                                )
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        "${maxXp - xp} XP to Level ${level + 1}",
                        color = TextSecondary,
                        fontSize = 11.sp
                    )
                }
            }
        }
    }
}

@Composable
fun WeeklyBarChart() {
    val data = SampleData.weeklyProgress
    val maxValue = data.maxOf { it.value }.coerceAtLeast(1f)

    val animatedValues = data.map { entry ->
        val animated by animateFloatAsState(
            targetValue = entry.value / maxValue,
            animationSpec = tween(800, easing = EaseOutBounce),
            label = "bar_${entry.day}"
        )
        Pair(entry, animated)
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = CardDark)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            // bars
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp),
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                animatedValues.forEach { (entry, animVal) ->
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Bottom,
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                    ) {
                        if (entry.value > 0) {
                            Text(
                                "${entry.value.toInt()}",
                                color = Gold,
                                fontSize = 9.sp
                            )
                            Spacer(modifier = Modifier.height(3.dp))
                        }
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(0.6f)
                                .fillMaxHeight(
                                    if (entry.value > 0) max(0.05f, animVal) else 0.05f
                                )
                                .clip(RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp))
                                .background(
                                    if (entry.value > 0)
                                        Brush.verticalGradient(listOf(Gold, LightPurple))
                                    else
                                        Brush.verticalGradient(
                                            listOf(DividerColor, DividerColor)
                                        )
                                )
                        )
                    }
                }
            }

            HorizontalDivider(color = DividerColor, thickness = 0.5.dp)

            // day labels
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                data.forEach { entry ->
                    Text(
                        entry.day,
                        color = TextSecondary,
                        fontSize = 11.sp,
                        modifier = Modifier.weight(1f),
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )
                }
            }
        }
    }
}

@Composable
fun RingStatCard(
    label: String,
    value: Int,
    max: Int,
    emoji: String,
    color: Color,
    modifier: Modifier
) {
    val progress = (value.toFloat() / max.toFloat()).coerceIn(0f, 1f)
    val animatedProgress by animateFloatAsState(
        targetValue = progress,
        animationSpec = tween(1000),
        label = "ring_$label"
    )

    Card(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = CardDark)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier.size(70.dp),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.size(70.dp)) {
                    // background ring
                    drawArc(
                        color = DividerColor,
                        startAngle = -90f,
                        sweepAngle = 360f,
                        useCenter = false,
                        style = Stroke(width = 8f, cap = StrokeCap.Round),
                        topLeft = Offset(8f, 8f),
                        size = androidx.compose.ui.geometry.Size(
                            size.width - 16f,
                            size.height - 16f
                        )
                    )
                    // progress ring
                    drawArc(
                        brush = Brush.sweepGradient(
                            listOf(color.copy(0.5f), color)
                        ),
                        startAngle = -90f,
                        sweepAngle = 360f * animatedProgress,
                        useCenter = false,
                        style = Stroke(width = 8f, cap = StrokeCap.Round),
                        topLeft = Offset(8f, 8f),
                        size = androidx.compose.ui.geometry.Size(
                            size.width - 16f,
                            size.height - 16f
                        )
                    )
                }
                Text(emoji, fontSize = 22.sp)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                "$value",
                color = color,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            Text(label, color = TextSecondary, fontSize = 11.sp)
        }
    }
}

@Composable
fun AchievementRow(achievement: com.example.fitpulse.data.Achievement) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (achievement.unlocked) CardDark else CardDark.copy(alpha = 0.5f)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(
                        if (achievement.unlocked) Gold.copy(0.2f) else DividerColor,
                        CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    achievement.emoji,
                    fontSize = 22.sp,
                    color = if (achievement.unlocked)
                        Color.Unspecified
                    else
                        Color.Gray
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    achievement.title,
                    color = if (achievement.unlocked) TextPrimary else TextSecondary,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    achievement.description,
                    color = TextSecondary,
                    fontSize = 11.sp
                )
                if (!achievement.unlocked && achievement.progress > 0) {
                    Spacer(modifier = Modifier.height(6.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(4.dp)
                            .clip(RoundedCornerShape(50))
                            .background(DividerColor)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(achievement.progress)
                                .fillMaxHeight()
                                .clip(RoundedCornerShape(50))
                                .background(Gold.copy(0.6f))
                        )
                    }
                }
            }

            if (achievement.unlocked) {
                Text("✅", fontSize = 18.sp)
            } else {
                Text(
                    "${(achievement.progress * 100).toInt()}%",
                    color = TextSecondary,
                    fontSize = 12.sp
                )
            }
        }
    }
}