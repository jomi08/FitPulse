package com.example.fitpulse.data

// ── API Models ────────────────────────────────────────────────────────────────

data class Exercise(
    val id: String = "",
    val name: String = "",
    val bodyPart: String = "",
    val equipment: String = "",
    val gifUrl: String = "",
    val target: String = "",
    val secondaryMuscles: List<String> = emptyList(),
    val instructions: List<String> = emptyList()
)

// ── Local Models ──────────────────────────────────────────────────────────────

data class WorkoutPlan(
    val id: Int,
    val name: String,
    val duration: String,
    val level: String,
    val calories: Int,
    val exercises: Int,
    val category: String,
    val gradient: List<Long>,
    val emoji: String
)

data class MealItem(
    val name: String,
    val calories: Int,
    val protein: Int,
    val carbs: Int,
    val fat: Int,
    val emoji: String,
    val mealType: String
)

data class ProgressEntry(
    val day: String,
    val value: Float
)

data class Achievement(
    val id: Int,
    val title: String,
    val description: String,
    val emoji: String,
    val unlocked: Boolean,
    val progress: Float
)

data class UserStats(
    val name: String = "Alex",
    val level: Int = 12,
    val xp: Int = 2450,
    val maxXp: Int = 3000,
    val streak: Int = 7,
    val workoutsCompleted: Int = 48,
    val totalCaloriesBurned: Int = 12500,
    val totalMinutes: Int = 2340
)

// ── Sample Data ───────────────────────────────────────────────────────────────

object SampleData {

    val workoutPlans = listOf(
        WorkoutPlan(1, "Morning Blaze", "30 min", "Beginner",
            320, 8, "Full Body",
            listOf(0xFF7C4DFF, 0xFFE040FB), "🔥"),
        WorkoutPlan(2, "Iron Strength", "45 min", "Intermediate",
            480, 12, "Strength",
            listOf(0xFFFF6F00, 0xFFFFD600), "💪"),
        WorkoutPlan(3, "Cardio Rush", "25 min", "Advanced",
            550, 10, "Cardio",
            listOf(0xFF00BCD4, 0xFF1DE9B6), "⚡"),
        WorkoutPlan(4, "Zen Stretch", "20 min", "Beginner",
            180, 6, "Flexibility",
            listOf(0xFF43A047, 0xFF76FF03), "🧘"),
        WorkoutPlan(5, "HIIT Inferno", "35 min", "Advanced",
            620, 15, "HIIT",
            listOf(0xFFD32F2F, 0xFFFF6D00), "🌋"),
        WorkoutPlan(6, "Core Crusher", "30 min", "Intermediate",
            400, 10, "Core",
            listOf(0xFF1565C0, 0xFF00B0FF), "🎯")
    )

    val meals = listOf(
        MealItem("Oatmeal Bowl", 380, 12, 65, 8, "🥣", "Breakfast"),
        MealItem("Protein Shake", 250, 30, 20, 5, "🥤", "Breakfast"),
        MealItem("Grilled Chicken", 420, 45, 15, 12, "🍗", "Lunch"),
        MealItem("Brown Rice", 220, 5, 45, 2, "🍚", "Lunch"),
        MealItem("Greek Yogurt", 150, 15, 12, 3, "🫙", "Snack"),
        MealItem("Banana", 105, 1, 27, 0, "🍌", "Snack"),
        MealItem("Salmon Fillet", 380, 42, 0, 22, "🐟", "Dinner"),
        MealItem("Mixed Veggies", 120, 4, 22, 1, "🥦", "Dinner")
    )

    val weeklyProgress = listOf(
        ProgressEntry("Mon", 320f),
        ProgressEntry("Tue", 480f),
        ProgressEntry("Wed", 0f),
        ProgressEntry("Thu", 550f),
        ProgressEntry("Fri", 420f),
        ProgressEntry("Sat", 680f),
        ProgressEntry("Sun", 380f)
    )

    val achievements = listOf(
        Achievement(1, "First Blood", "Complete your first workout",
            "🏆", true, 1f),
        Achievement(2, "Week Warrior", "7 day streak",
            "🔥", true, 1f),
        Achievement(3, "Iron Will", "Complete 50 workouts",
            "💪", false, 0.96f),
        Achievement(4, "Calorie Crusher", "Burn 10000 calories total",
            "⚡", true, 1f),
        Achievement(5, "Early Bird", "Work out before 7am",
            "🌅", false, 0f),
        Achievement(6, "Marathon Mind", "Work out 30 days straight",
            "🏃", false, 0.23f)
    )

    val bodyParts = listOf("back", "cardio", "chest",
        "lower arms", "lower legs", "neck",
        "shoulders", "upper arms", "upper legs", "waist")

    val equipmentList = listOf("All", "barbell", "dumbbell",
        "cable", "bodyweight", "machine", "kettlebell", "band")
}