package com.example.fitpulse

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.fitpulse.navigation.FitNavGraph
import com.example.fitpulse.navigation.Screen
import com.example.fitpulse.ui.theme.*
import com.example.fitpulse.viewmodel.FitViewModel

data class BottomNavItem(
    val label: String,
    val icon: ImageVector,
    val route: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FitPulseTheme {
                FitPulseApp()
            }
        }
    }
}

@Composable
fun FitPulseApp() {
    val navController = rememberNavController()
    val viewModel: FitViewModel = viewModel()

    val bottomNavItems = listOf(
        BottomNavItem("Home",    Icons.Filled.Home,         Screen.Home.route),
        BottomNavItem("Explore", Icons.Filled.Search,       Screen.Explore.route),
        BottomNavItem("My Plan", Icons.Filled.FitnessCenter,Screen.MyPlan.route),
        BottomNavItem("Stats",   Icons.Filled.BarChart,     Screen.Stats.route),
        BottomNavItem("Profile", Icons.Filled.Person,       Screen.Profile.route),
    )

    // screens where bottom nav should be hidden
    val hideNavRoutes = listOf(
        Screen.WorkoutDetail.route,
        Screen.Nutrition.route
    )

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val showBottomNav = currentRoute !in hideNavRoutes

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = DeepPurple,
        bottomBar = {
            AnimatedVisibility(
                visible = showBottomNav,
                enter = slideInVertically { it },
                exit = slideOutVertically { it }
            ) {
                FitBottomNav(navController, bottomNavItems, currentRoute)
            }
        }
    ) { paddingValues ->
        Box(modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)) {
            FitNavGraph(navController, viewModel)
        }
    }
}

@Composable
fun FitBottomNav(
    navController: NavController,
    items: List<BottomNavItem>,
    currentRoute: String?
) {
    NavigationBar(
        containerColor = CardDark,
        tonalElevation = 0.dp
    ) {
        items.forEach { item ->
            val selected = currentRoute == item.route
            NavigationBarItem(
                selected = selected,
                onClick = {
                    navController.navigate(item.route) {
                        popUpTo(Screen.Home.route) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                icon = {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = item.label,
                        tint = if (selected) Gold else TextSecondary
                    )
                },
                label = {
                    Text(
                        item.label,
                        color = if (selected) Gold else TextSecondary,
                        style = MaterialTheme.typography.labelSmall
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    indicatorColor = MidPurple
                )
            )
        }
    }
}