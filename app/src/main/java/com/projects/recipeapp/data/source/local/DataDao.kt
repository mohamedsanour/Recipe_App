package com.projects.recipeapp.data.source.local

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface DataDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMeal(meal: MealDB) //Mohammed

    @Query("DELETE FROM meal_information WHERE idMeal = :idMeal")
    suspend fun deleteMealById(idMeal: String) //Mohammed

    @Query("SELECT * FROM meal_information WHERE idMeal = :idMeal")
    suspend fun getMealById(idMeal: String): MealDB? //Mohammed

    @Query("SELECT * FROM meal_information")  //Mohammed
    fun getAllMeals(): LiveData<List<MealDB>>

}

