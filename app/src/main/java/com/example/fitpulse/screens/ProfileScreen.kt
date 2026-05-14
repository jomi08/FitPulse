package com.example.fitpulse.screens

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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.navigation.NavController
import com.example.fitpulse.ui.theme.*
import com.example.fitpulse.viewmodel.FitViewModel

@Composable
fun ProfileScreen(navController: NavController, viewModel: FitViewModel) {
    val stats = viewModel.userStats

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepPurple)
            .verticalScroll(rememberScrollState())
    ) {
        // profile header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .background(
                    Brush.verticalGradient(
                        listOf(DarkPurple, DeepPurple)
                    )
                )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                // avatar
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .background(
                            Brush.radialGradient(listOf(Gold.copy(0.4f), DarkPurple)),
                            CircleShape
                        )
                        .border(3.dp, Gold, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text("💪", fontSize = 36.sp)
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    stats.name,
                    color = TextPrimary,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "Level ${stats.level} Athlete",
                    color = Gold,
                    fontSize = 14.sp
                )
            }
        }

        // settings items
        val settingsItems = listOf(
            Triple(Icons.Filled.Notifications, "Notifications", "Workout reminders"),
            Triple(Icons.Filled.FitnessCenter, "My Goals", "Set fitness targets"),
            Triple(Icons.Filled.Person, "Edit Profile", "Update your info"),
            Triple(Icons.Filled.Star, "Premium", "Unlock all features"),
            Triple(Icons.Filled.Share, "Share App", "Invite friends"),
            Triple(Icons.Filled.Info, "About", "Version 1.0")
        )

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                "Settings",
                color = TextPrimary,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 4.dp)
            )

            settingsItems.forEach { (icon, title, subtitle) ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = CardDark)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { }
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .background(MidPurple, RoundedCornerShape(12.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(icon, null, tint = Gold,
                                modifier = Modifier.size(22.dp))
                        }

                        Spacer(modifier = Modifier.width(14.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(title, color = TextPrimary, fontSize = 15.sp,
                                fontWeight = FontWeight.SemiBold)
                            Text(subtitle, color = TextSecondary, fontSize = 12.sp)
                        }

                        Icon(Icons.Filled.ChevronRight, null,
                            tint = TextSecondary, modifier = Modifier.size(20.dp))
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}