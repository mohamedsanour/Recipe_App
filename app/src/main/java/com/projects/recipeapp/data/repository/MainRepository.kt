package com.projects.recipeapp.data.repository

import androidx.lifecycle.LiveData
import com.projects.android8.myApp.data.source.remote.model.Recipe
import com.projects.recipeapp.data.source.local.DataDao

class MainRepository(private val mealDao: DataDao) {

    val mealList: LiveData<List<Recipe.MealDB>> = mealDao.getAllSavedMeals()

    suspend fun insertFavoriteMeal(meal: Recipe.MealDB) {
        mealDao.insertFavorite(meal)
    }

    suspend fun getMealById(mealId: String): Recipe.MealDB {
        return mealDao.getMealById(mealId)
    }

    suspend fun deleteMealById(mealId: String) {
        mealDao.deleteMealById(mealId)
    }

    suspend fun deleteMeal(meal: Recipe.MealDB) = mealDao.deleteMeal(meal)


}