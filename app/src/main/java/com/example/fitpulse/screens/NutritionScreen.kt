package com.example.fitpulse.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.navigation.NavController
import com.example.fitpulse.data.MealItem
import com.example.fitpulse.data.SampleData
import com.example.fitpulse.ui.theme.*
import com.example.fitpulse.viewmodel.FitViewModel

@Composable
fun NutritionScreen(navController: NavController, viewModel: FitViewModel) {
    val mealTypes = listOf("All", "Breakfast", "Lunch", "Snack", "Dinner")
    var selectedMealType by remember { mutableStateOf("All") }

    val filteredMeals = if (selectedMealType == "All")
        SampleData.meals
    else
        SampleData.meals.filter { it.mealType == selectedMealType }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepPurple)
    ) {
        // top bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(Icons.Filled.ArrowBack, null, tint = TextPrimary)
            }
            Spacer(modifier = Modifier.width(8.dp))
            Column {
                Text(
                    "🥗 Nutrition",
                    color = TextPrimary,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
                Text("Track your daily intake", color = TextSecondary, fontSize = 13.sp)
            }
        }

        // macro summary card
        MacroSummaryCard(viewModel)

        Spacer(modifier = Modifier.height(12.dp))

        // meal type filter
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(bottom = 12.dp)
        ) {
            items(mealTypes) { type ->
                val selected = type == selectedMealType
                FilterChip(
                    selected = selected,
                    onClick = { selectedMealType = type },
                    label = { Text(type, fontSize = 13.sp) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = Gold,
                        selectedLabelColor = DeepPurple,
                        containerColor = CardDark,
                        labelColor = TextSecondary
                    )
                )
            }
        }

        // meal list
        LazyColumn(
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                bottom = 24.dp
            ),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(filteredMeals) { meal ->
                MealCard(meal) { viewModel.logMeal(meal) }
            }
        }
    }
}

@Composable
fun MacroSummaryCard(viewModel: FitViewModel) {
    val protein = 87
    val carbs = 210
    val fat = 45
    val total = protein + carbs + fat
    val proteinRatio = protein.toFloat() / total
    val carbsRatio = carbs.toFloat() / total
    val fatRatio = fat.toFloat() / total

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = CardDark)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    "Today's Macros",
                    color = TextPrimary,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "${viewModel.todayCalories} kcal",
                    color = Gold,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // macro bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(12.dp)
                    .clip(RoundedCornerShape(50))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(proteinRatio)
                        .fillMaxHeight()
                        .background(Color(0xFF7C4DFF))
                )
                Box(
                    modifier = Modifier
                        .fillMaxWidth(carbsRatio / (1f - proteinRatio))
                        .fillMaxHeight()
                        .background(Gold)
                )
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .fillMaxHeight()
                        .background(NeonGreen)
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            // macro breakdown
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                MacroChip("Protein", "${protein}g", Color(0xFF7C4DFF))
                MacroChip("Carbs", "${carbs}g", Gold)
                MacroChip("Fat", "${fat}g", NeonGreen)
            }
        }
    }
}

@Composable
fun MacroChip(label: String, value: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .background(color, CircleShape)
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(value, color = TextPrimary, fontSize = 15.sp, fontWeight = FontWeight.Bold)
        Text(label, color = TextSecondary, fontSize = 11.sp)
    }
}

@Composable
fun MealCard(meal: MealItem, onLog: () -> Unit) {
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
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .background(DarkPurple, RoundedCornerShape(14.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(meal.emoji, fontSize = 28.sp)
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    meal.name,
                    color = TextPrimary,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    meal.mealType,
                    color = TextSecondary,
                    fontSize = 12.sp
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    MacroTag("P:${meal.protein}g", Color(0xFF7C4DFF))
                    MacroTag("C:${meal.carbs}g", Gold)
                    MacroTag("F:${meal.fat}g", NeonGreen)
                }
            }

            Column(horizontalAlignment = Alignment.End) {
                Text(
                    "${meal.calories}",
                    color = Gold,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Text("kcal", color = TextSecondary, fontSize = 11.sp)
                Spacer(modifier = Modifier.height(6.dp))
                TextButton(
                    onClick = onLog,
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Text("+ Log", color = Gold, fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
fun MacroTag(text: String, color: Color) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(6.dp))
            .background(color.copy(alpha = 0.15f))
            .padding(horizontal = 6.dp, vertical = 2.dp)
    ) {
        Text(text, color = color, fontSize = 10.sp, fontWeight = FontWeight.Bold)
    }
}