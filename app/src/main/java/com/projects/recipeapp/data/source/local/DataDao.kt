package com.projects.recipeapp.data.source.local

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface DataDao { //Mohammed
    @Insert(onConflict = OnConflictStrategy.REPLACE) //Mohammed
    suspend fun insertMeal(meal: MealDB) //Mohammed

    @Query("DELETE FROM meal_information WHERE idMeal = :idMeal") //Mohammed
    suspend fun deleteMealById(idMeal: String) //Mohammed

    @Query("SELECT * FROM meal_information WHERE idMeal = :idMeal") //Mohammed
    suspend fun getMealById(idMeal: String): MealDB? //Mohammed

    @Query("SELECT * FROM meal_information")  //Mohammed
    fun getAllMeals(): LiveData<List<MealDB>> //Mohammed

    @Delete //Mohammed
    fun deleteMeal(meal: MealDB)


}

