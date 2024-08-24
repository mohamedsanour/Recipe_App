package com.projects.recipeapp.data.source.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query


@Dao
interface DataDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMeal(meal: MealList)

    @Delete
    suspend fun deleteMealById(id: String)

    @Query("SELECT * FROM meal_information WHERE mealId = :mealId")
    suspend fun getMealById(mealId: Int): MealList?
}