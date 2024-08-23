package com.projects.recipeapp.data.source.local

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query


import androidx.room.OnConflictStrategy
import com.projects.android8.myApp.data.source.remote.model.MealList


@Dao
interface DataDao {
    @Insert
    suspend fun insertMeal(meal: MealList)

    @Query("SELECT * FROM meal_information WHERE idMeal = :mealId")
    suspend fun getMealById(mealId: Int): MealList?

    }
    interface UserDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: UserEntity)

    @Query("SELECT * FROM user_data ORDER BY id DESC")
    fun getAllUsers(): LiveData<List<UserEntity>>

    @Query("SELECT * FROM user_data WHERE user_email LIKE :userEmail AND user_password LIKE :userPassword")
    suspend fun getUser(userEmail: String, userPassword: String): UserEntity?
}