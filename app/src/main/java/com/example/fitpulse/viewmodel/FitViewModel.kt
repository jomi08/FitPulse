package com.example.fitpulse.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitpulse.data.*
import kotlinx.coroutines.launch

class FitViewModel : ViewModel() {

    // ── User state ────────────────────────────────────────────────────────────
    var userStats by mutableStateOf(UserStats())
        private set

    // ── Exercise API state ────────────────────────────────────────────────────
    var exercises by mutableStateOf<List<Exercise>>(emptyList())
        private set
    var exerciseLoading by mutableStateOf(false)
        private set
    var exerciseError by mutableStateOf("")
        private set
    var selectedBodyPart by mutableStateOf("back")
        private set
    var searchQuery by mutableStateOf("")
        private set

    // ── Workout state ─────────────────────────────────────────────────────────
    var selectedPlan by mutableStateOf<WorkoutPlan?>(null)
        private set
    var activeWorkout by mutableStateOf(false)
        private set
    var workoutTimer by mutableStateOf(0)
        private set

    // ── Nutrition state ───────────────────────────────────────────────────────
    var todayCalories by mutableStateOf(1825)
        private set
    var calorieGoal by mutableStateOf(2400)
        private set
    var waterGlasses by mutableStateOf(4)
        private set

    // ── My Plan state ─────────────────────────────────────────────────────────
    var myPlanWorkouts by mutableStateOf(
        SampleData.workoutPlans.take(3)
    )
        private set

    init {
        fetchExercises("back")
    }

    fun fetchExercises(bodyPart: String) {
        selectedBodyPart = bodyPart
        viewModelScope.launch {
            try {
                exerciseLoading = true
                exerciseError = ""
                exercises = ExerciseApi.service
                    .getExercisesByBodyPart(bodyPart)
            } catch (e: Exception) {
                exerciseError = "Could not load exercises. Check API key."
                // fallback to empty — UI handles this
            } finally {
                exerciseLoading = false
            }
        }
    }

    fun searchExercises(query: String) {
        searchQuery = query
        if (query.length < 3) return
        viewModelScope.launch {
            try {
                exerciseLoading = true
                exercises = ExerciseApi.service.searchExercises(query)
            } catch (e: Exception) {
                exerciseError = "Search failed"
            } finally {
                exerciseLoading = false
            }
        }
    }

    fun selectPlan(plan: WorkoutPlan) {
        selectedPlan = plan
    }

    fun addToMyPlan(plan: WorkoutPlan) {
        if (!myPlanWorkouts.contains(plan)) {
            myPlanWorkouts = myPlanWorkouts + plan
        }
    }

    fun removeFromMyPlan(plan: WorkoutPlan) {
        myPlanWorkouts = myPlanWorkouts - plan
    }

    fun addWater() {
        if (waterGlasses < 12) waterGlasses++
    }

    fun logMeal(meal: MealItem) {
        todayCalories += meal.calories
    }
}