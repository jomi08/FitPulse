package com.example.fitpulse.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.*
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.fitpulse.data.*
import com.example.fitpulse.ui.theme.*
import com.example.fitpulse.viewmodel.FitViewModel

@Composable
fun ExploreScreen(navController: NavController, viewModel: FitViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepPurple)
    ) {
        // header
        Column(modifier = Modifier.padding(16.dp)) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                "🔍 Explore",
                color = TextPrimary,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                "Discover exercises by muscle group",
                color = TextSecondary,
                fontSize = 14.sp
            )
            Spacer(modifier = Modifier.height(12.dp))

            // search bar
            OutlinedTextField(
                value = viewModel.searchQuery,
                onValueChange = { viewModel.searchExercises(it) },
                placeholder = { Text("Search exercises...", color = TextSecondary) },
                leadingIcon = {
                    Icon(Icons.Filled.Search, null, tint = TextSecondary)
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Gold,
                    unfocusedBorderColor = DividerColor,
                    focusedTextColor = TextPrimary,
                    unfocusedTextColor = TextPrimary,
                    cursorColor = Gold,
                    focusedContainerColor = CardDark,
                    unfocusedContainerColor = CardDark
                )
            )
        }

        // body part chips
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(bottom = 12.dp)
        ) {
            items(SampleData.bodyParts) { part ->
                val selected = part == viewModel.selectedBodyPart
                FilterChip(
                    selected = selected,
                    onClick = { viewModel.fetchExercises(part) },
                    label = {
                        Text(
                            part.replaceFirstChar { it.uppercase() },
                            fontSize = 13.sp
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = Gold,
                        selectedLabelColor = DeepPurple,
                        containerColor = CardDark,
                        labelColor = TextSecondary
                    )
                )
            }
        }

        // exercise grid
        if (viewModel.exerciseLoading) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    CircularProgressIndicator(color = Gold)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text("Loading exercises...", color = TextSecondary)
                }
            }
        } else if (viewModel.exerciseError.isNotEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("⚠️", fontSize = 48.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(viewModel.exerciseError, color = TextSecondary)
                    Spacer(modifier = Modifier.height(16.dp))
                    // show sample exercises as fallback
                    Text(
                        "Showing sample data",
                        color = Gold,
                        fontSize = 12.sp
                    )
                }
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(
                    start = 16.dp,
                    end = 16.dp,
                    bottom = 24.dp
                ),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(viewModel.exercises) { exercise ->
                    ExerciseCard(exercise)
                }
            }
        }
    }
}

@Composable
fun ExerciseCard(exercise: Exercise) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { expanded = !expanded },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = CardDark)
    ) {
        Column {
            // exercise GIF
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
                    .clip(RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp))
                    .background(DarkPurple)
            ) {
                AsyncImage(
                    model = exercise.gifUrl,
                    contentDescription = exercise.name,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                // target muscle badge
                Box(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(8.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color.Black.copy(alpha = 0.6f))
                        .padding(horizontal = 6.dp, vertical = 3.dp)
                ) {
                    Text(
                        exercise.target,
                        color = Gold,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    exercise.name.replaceFirstChar { it.uppercase() },
                    color = TextPrimary,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 2
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    exercise.equipment,
                    color = TextSecondary,
                    fontSize = 11.sp
                )

                // expanded instructions
                if (expanded && exercise.instructions.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    HorizontalDivider(color = DividerColor)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "Instructions:",
                        color = Gold,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                    exercise.instructions.take(3).forEachIndexed { i, step ->
                        Text(
                            "${i + 1}. $step",
                            color = TextSecondary,
                            fontSize = 10.sp,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }
                }
            }
        }
    }
}