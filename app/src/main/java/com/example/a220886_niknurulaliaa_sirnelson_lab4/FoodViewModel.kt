package com.example.a220886_niknurulaliaa_sirnelson_lab4

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

// Data Class dengan 2 fields (Task 2)
data class FoodItem(
    val name: String,
    val calories: Int
)

class SwiftBiteViewModel : ViewModel() {
    var foodLog = mutableStateListOf<FoodItem>(
        FoodItem("Nasi Lemak", 450),
        FoodItem("Iced Milo", 150)
    )
        private set

    // Tambah data matlamat di sini
    val calorieGoal = 2000
    val stepGoal = "10,000 steps"
    val waterGoal = "8 glasses"

    fun addFood(name: String, calories: Int) {
        foodLog.add(FoodItem(name, calories))
    }

    fun getTotalCalories(): Int = foodLog.sumOf { it.calories }
}