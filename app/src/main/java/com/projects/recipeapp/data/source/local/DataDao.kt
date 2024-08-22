package com.projects.recipeapp.data.source.local

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.projects.android8.myApp.data.source.remote.model.Recipe



@Dao
interface DataDao {
    @Insert
    fun insertFavorite(meal: Recipe.MealDB)

    @Update
    fun updateFavorite(meal: Recipe.MealDB)

    @Query("SELECT * FROM meal_information order by mealId asc")
    fun getAllSavedMeals(): LiveData<List<Recipe.MealDB>>

    @Query("SELECT * FROM meal_information WHERE mealId =:id")
    fun getMealById(id: String): Recipe.MealDB

    @Query("DELETE FROM meal_information WHERE mealId =:id")
    fun deleteMealById(id: String)

    @Delete
    fun deleteMeal(meal: Recipe.MealDB)


}
