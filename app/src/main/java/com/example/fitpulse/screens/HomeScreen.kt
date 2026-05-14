package com.example.fitpulse.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.*
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.navigation.NavController
import com.example.fitpulse.data.SampleData
import com.example.fitpulse.data.WorkoutPlan
import com.example.fitpulse.navigation.Screen
import com.example.fitpulse.ui.theme.*
import com.example.fitpulse.viewmodel.FitViewModel
import kotlin.math.sin

@Composable
fun HomeScreen(navController: NavController, viewModel: FitViewModel) {
    val stats = viewModel.userStats

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepPurple),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        // header
        item { HomeHeader(stats.name, stats.streak) }

        // stats row
        item { StatsRow(stats) }

        // today's goal card
        item { TodayGoalCard(viewModel) }

        // featured workout
        item {
            SectionTitle("🔥 Featured Workouts")
        }
        item {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(SampleData.workoutPlans) { plan ->
                    FeaturedWorkoutCard(plan) {
                        viewModel.selectPlan(plan)
                        navController.navigate(Screen.WorkoutDetail.route)
                    }
                }
            }
        }

        // quick actions
        item { SectionTitle("⚡ Quick Actions") }
        item { QuickActionsRow(navController) }

        // achievements preview
        item { SectionTitle("🏆 Recent Achievements") }
        item {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(SampleData.achievements.filter { it.unlocked }) { achievement ->
                    AchievementBadge(achievement.emoji, achievement.title)
                }
            }
        }

        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}

@Composable
fun HomeHeader(name: String, streak: Int) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
    ) {
        // animated background canvas
        val infiniteTransition = rememberInfiniteTransition(label = "bg")
        val animOffset by infiniteTransition.animateFloat(
            initialValue = 0f,
            targetValue = 360f,
            animationSpec = infiniteRepeatable(
                tween(8000, easing = LinearEasing)
            ),
            label = "offset"
        )

        Canvas(modifier = Modifier.fillMaxSize()) {
            drawAnimatedBackground(animOffset)
        }

        // content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.Bottom
        ) {
            Text(
                "Good Morning 👋",
                color = TextSecondary,
                fontSize = 14.sp
            )
            Text(
                name,
                color = TextPrimary,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(Gold.copy(alpha = 0.2f))
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text("🔥", fontSize = 14.sp)
                        Text(
                            "$streak day streak",
                            color = Gold,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }
    }
}

fun DrawScope.drawAnimatedBackground(offset: Float) {
    val colors = listOf(
        Color(0xFF2D1B69),
        Color(0xFF4A2C8A),
        Color(0xFF1A0533)
    )
    drawRect(
        brush = Brush.radialGradient(
            colors = colors,
            center = Offset(
                size.width * (0.5f + 0.3f * sin(Math.toRadians(offset.toDouble()).toFloat())),
                size.height * 0.5f
            ),
            radius = size.width * 0.8f
        )
    )
    // decorative circles
    drawCircle(
        color = Color(0xFF7C4DFF).copy(alpha = 0.15f),
        radius = 120f,
        center = Offset(size.width * 0.85f, size.height * 0.2f)
    )
    drawCircle(
        color = Color(0xFFFFD700).copy(alpha = 0.08f),
        radius = 80f,
        center = Offset(size.width * 0.1f, size.height * 0.8f)
    )
}

@Composable
fun StatsRow(stats: com.example.fitpulse.data.UserStats) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        StatMiniCard("💪", "${stats.workoutsCompleted}", "Workouts",
            Modifier.weight(1f))
        StatMiniCard("🔥", "${stats.totalCaloriesBurned}", "Calories",
            Modifier.weight(1f))
        StatMiniCard("⏱️", "${stats.totalMinutes}", "Minutes",
            Modifier.weight(1f))
        StatMiniCard("⭐", "Lv.${stats.level}", "Level",
            Modifier.weight(1f))
    }
}

@Composable
fun StatMiniCard(emoji: String, value: String, label: String, modifier: Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = CardDark)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(emoji, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                value,
                color = Gold,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                label,
                color = TextSecondary,
                fontSize = 10.sp
            )
        }
    }
}

@Composable
fun TodayGoalCard(viewModel: FitViewModel) {
    val calories = viewModel.todayCalories
    val goal = viewModel.calorieGoal
    val progress = calories.toFloat() / goal.toFloat()

    // animated progress
    val animatedProgress by animateFloatAsState(
        targetValue = progress,
        animationSpec = tween(1000),
        label = "calorieProgress"
    )

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = CardDark)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Today's Goal",
                    color = TextPrimary,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "$calories / $goal kcal",
                    color = Gold,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            // animated progress bar
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(10.dp)
                    .clip(RoundedCornerShape(50))
                    .background(DarkPurple)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(animatedProgress)
                        .fillMaxHeight()
                        .clip(RoundedCornerShape(50))
                        .background(
                            Brush.horizontalGradient(
                                listOf(LightPurple, Gold)
                            )
                        )
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // water tracker
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("💧", fontSize = 16.sp)
                    Text(
                        "Water",
                        color = TextSecondary,
                        fontSize = 14.sp
                    )
                    // water glasses
                    Row(horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                        repeat(8) { index ->
                            Box(
                                modifier = Modifier
                                    .size(12.dp)
                                    .clip(CircleShape)
                                    .background(
                                        if (index < viewModel.waterGlasses)
                                            Color(0xFF00BCD4)
                                        else
                                            DividerColor
                                    )
                            )
                        }
                    }
                }
                TextButton(onClick = { viewModel.addWater() }) {
                    Text("+", color = Gold, fontSize = 20.sp)
                }
            }
        }
    }
}

@Composable
fun FeaturedWorkoutCard(plan: WorkoutPlan, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .width(220.dp)
            .height(160.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(24.dp),
        elevation = CardDefaults.cardElevation(8.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.linearGradient(
                        plan.gradient.map { Color(it) }
                    )
                )
                .padding(16.dp)
        ) {
            // level badge
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.Black.copy(alpha = 0.3f))
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Text(
                    plan.level,
                    color = Color.White,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Column(
                modifier = Modifier.align(Alignment.BottomStart)
            ) {
                Text(plan.emoji, fontSize = 32.sp)
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    plan.name,
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "${plan.duration} • ${plan.calories} kcal",
                    color = Color.White.copy(alpha = 0.8f),
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Composable
fun QuickActionsRow(navController: NavController) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        QuickActionButton(
            "🥗", "Nutrition",
            Modifier.weight(1f)
        ) { navController.navigate(Screen.Nutrition.route) }

        QuickActionButton(
            "📊", "My Stats",
            Modifier.weight(1f)
        ) { navController.navigate(Screen.Stats.route) }

        QuickActionButton(
            "🔍", "Explore",
            Modifier.weight(1f)
        ) { navController.navigate(Screen.Explore.route) }
    }
}

@Composable
fun QuickActionButton(
    emoji: String,
    label: String,
    modifier: Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier.clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = CardMid)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(emoji, fontSize = 28.sp)
            Spacer(modifier = Modifier.height(6.dp))
            Text(label, color = TextPrimary, fontSize = 12.sp)
        }
    }
}

@Composable
fun AchievementBadge(emoji: String, title: String) {
    Column(
        modifier = Modifier
            .width(80.dp)
            .padding(bottom = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(60.dp)
                .clip(CircleShape)
                .background(
                    Brush.radialGradient(listOf(Gold.copy(0.3f), DarkPurple))
                )
                .border(2.dp, Gold, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(emoji, fontSize = 24.sp)
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            title,
            color = TextSecondary,
            fontSize = 10.sp,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center,
            maxLines = 2
        )
    }
}

@Composable
fun SectionTitle(title: String) {
    Text(
        text = title,
        color = TextPrimary,
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(
            start = 16.dp, end = 16.dp,
            top = 20.dp, bottom = 10.dp
        )
    )
}