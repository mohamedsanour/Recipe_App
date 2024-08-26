package com.projects.recipeapp.data.repository

import androidx.lifecycle.LiveData
import com.projects.android8.myApp.data.source.remote.network.RetrofitModule
import com.projects.recipeapp.data.source.local.DataDao
import com.projects.recipeapp.data.source.local.MealDB

class MainRepository(private val dataDao: DataDao) {

    private val apiServices = RetrofitModule.apiService

    val favouriteList: LiveData<List<MealDB>> = dataDao.getAllMeals()

    suspend fun getRecipeDetailsById(id: String) =
        apiServices.getRecipeDetailsById(id).meals.firstOrNull() //Mohammed

    suspend fun saveToFavourite(mealDb: MealDB) { //Mohammed
        dataDao.insertMeal(mealDb)
    }

    suspend fun removeFromFavourite(mealDb: String) { //Mohammed
        dataDao.deleteMealById(mealDb)
    }


    suspend fun getMealById(mealId: String): MealDB? {
        return dataDao.getMealById(mealId)
    }

}