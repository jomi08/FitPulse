package com.example.fitpulse.screens

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.navigation.NavController
import com.example.fitpulse.data.*
import com.example.fitpulse.navigation.Screen
import com.example.fitpulse.ui.theme.*
import com.example.fitpulse.viewmodel.FitViewModel

@Composable
fun MyPlanScreen(navController: NavController, viewModel: FitViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepPurple)
    ) {
        // header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    "📋 My Plan",
                    color = TextPrimary,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "${viewModel.myPlanWorkouts.size} workouts this week",
                    color = TextSecondary,
                    fontSize = 14.sp
                )
            }
            // add button
            IconButton(
                onClick = { navController.navigate(Screen.Explore.route) },
                modifier = Modifier
                    .size(44.dp)
                    .background(Gold, CircleShape)
            ) {
                Icon(Icons.Filled.Add, null, tint = DeepPurple)
            }
        }

        // weekly calendar strip
        WeeklyCalendarStrip()

        // my workouts
        Text(
            "This Week's Workouts",
            color = TextPrimary,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(start = 16.dp, top = 16.dp, bottom = 8.dp)
        )

        if (viewModel.myPlanWorkouts.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("🏋️", fontSize = 56.sp)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        "No workouts planned yet",
                        color = TextSecondary,
                        fontSize = 16.sp
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(
                        onClick = { navController.navigate(Screen.Explore.route) },
                        colors = ButtonDefaults.buttonColors(containerColor = Gold)
                    ) {
                        Text("Add Workouts", color = DeepPurple)
                    }
                }
            }
        } else {
            LazyColumn(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(
                    items = viewModel.myPlanWorkouts,
                    key = { it.id }
                ) { plan ->
                    AnimatedVisibility(
                        visible = true,
                        enter = fadeIn() + slideInHorizontally()
                    ) {
                        MyPlanWorkoutCard(
                            plan = plan,
                            onStart = {
                                viewModel.selectPlan(plan)
                                navController.navigate(Screen.WorkoutDetail.route)
                            },
                            onRemove = { viewModel.removeFromMyPlan(plan) }
                        )
                    }
                }

                // add more section
                item {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "Discover More",
                        color = TextPrimary,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                }

                // show plans not in my list
                items(
                    SampleData.workoutPlans.filter {
                        !viewModel.myPlanWorkouts.contains(it)
                    }
                ) { plan ->
                    SuggestedWorkoutCard(plan) {
                        viewModel.addToMyPlan(plan)
                    }
                }

                item { Spacer(modifier = Modifier.height(24.dp)) }
            }
        }
    }
}

@Composable
fun WeeklyCalendarStrip() {
    val days = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")
    val dates = listOf(12, 13, 14, 15, 16, 17, 18)
    val activeDay = 4 // Thursday — today

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        days.forEachIndexed { index, day ->
            val isToday = index == activeDay
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    day,
                    color = if (isToday) Gold else TextSecondary,
                    fontSize = 12.sp,
                    fontWeight = if (isToday) FontWeight.Bold else FontWeight.Normal
                )
                Spacer(modifier = Modifier.height(6.dp))
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .background(
                            if (isToday) Gold else CardDark,
                            CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "${dates[index]}",
                        color = if (isToday) DeepPurple else TextSecondary,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}

@Composable
fun MyPlanWorkoutCard(
    plan: WorkoutPlan,
    onStart: () -> Unit,
    onRemove: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = CardDark)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // color indicator
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .background(
                        Brush.linearGradient(plan.gradient.map { Color(it) }),
                        RoundedCornerShape(16.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(plan.emoji, fontSize = 28.sp)
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    plan.name,
                    color = TextPrimary,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "${plan.duration} • ${plan.exercises} exercises • ${plan.calories} kcal",
                    color = TextSecondary,
                    fontSize = 12.sp
                )
                Spacer(modifier = Modifier.height(6.dp))
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(MidPurple)
                        .padding(horizontal = 8.dp, vertical = 3.dp)
                ) {
                    Text(
                        plan.level,
                        color = GoldLight,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = onStart,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Gold),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp)
                ) {
                    Text(
                        "Start",
                        color = DeepPurple,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                IconButton(
                    onClick = onRemove,
                    modifier = Modifier.size(28.dp)
                ) {
                    Icon(
                        Icons.Filled.Delete,
                        null,
                        tint = TextSecondary,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun SuggestedWorkoutCard(plan: WorkoutPlan, onAdd: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = CardMid)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(plan.emoji, fontSize = 32.sp)
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(plan.name, color = TextPrimary, fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold)
                Text("${plan.duration} • ${plan.category}",
                    color = TextSecondary, fontSize = 12.sp)
            }
            IconButton(
                onClick = onAdd,
                modifier = Modifier
                    .size(36.dp)
                    .background(Gold.copy(alpha = 0.2f), CircleShape)
            ) {
                Icon(Icons.Filled.Add, null, tint = Gold,
                    modifier = Modifier.size(20.dp))
            }
        }
    }
}