package com.projects.recipeapp.data.repository

import com.projects.android8.myApp.data.source.remote.network.RetrofitModule
import com.projects.recipeapp.data.source.local.MealDB

class MainRepository {
    private val apiServices = RetrofitModule.apiService

    suspend fun getRecipeDetailsById(id : String) = apiServices.getRecipeDetailsById(id).meals.firstOrNull()

    suspend fun saveToFavourite(mealDb : MealDB){
        TODO("implement room" )
    }

    suspend fun removeFromFavourite(mealDb : MealDB){
        TODO("implement room" )
    }

}