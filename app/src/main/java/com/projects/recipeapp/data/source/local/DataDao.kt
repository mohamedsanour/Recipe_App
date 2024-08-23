package com.projects.recipeapp.data.source.local

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query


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

@Dao
interface UserDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: UserEntity)


    @Query("SELECT * FROM user_data ORDER BY id DESC")
    fun getAllUsers(): LiveData<List<UserEntity>>

    @Query("SELECT * FROM user_data WHERE user_email LIKE :userEmail AND user_password LIKE :userPassword")
    suspend fun getUser(userEmail: String, userPassword: String): UserEntity?
}