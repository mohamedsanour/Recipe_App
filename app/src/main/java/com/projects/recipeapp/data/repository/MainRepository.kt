package com.projects.recipeapp.data.repository

import com.projects.android8.myApp.data.source.remote.network.RetrofitModule
import com.projects.recipeapp.data.source.local.MealDB
import androidx.lifecycle.LiveData
import com.projects.recipeapp.data.source.local.DataDao


class MainRepository {
    private lateinit var dataDao: DataDao

    private val apiServices = RetrofitModule.apiService

    suspend fun getRecipeDetailsById(id : String) = apiServices.getRecipeDetailsById(id).meals.firstOrNull() //Mohammed

    suspend fun saveToFavourite(mealDb : MealDB){ //Mohammed
        dataDao.insertMeal(mealDb)
    }
    suspend fun removeFromFavourite(mealId : String){ //Mohammed
        dataDao.deleteMealById(mealId)
    }

    suspend fun getFavouriteMeals() : LiveData<List<MealDB>>{ //Mohammed
        return dataDao.getAllMeals()
    }


}