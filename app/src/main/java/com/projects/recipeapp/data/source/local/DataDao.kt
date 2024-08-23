package com.projects.recipeapp.data.source.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query



@Dao
interface DataDao {
    @Insert
    suspend fun insertMeal(meal: MealList)

    @Query("SELECT * FROM meal_information WHERE idMeal = :mealId")
    suspend fun getMealById(mealId: Int): MealList?
}