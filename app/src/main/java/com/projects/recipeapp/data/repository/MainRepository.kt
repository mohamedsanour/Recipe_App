package com.projects.recipeapp.data.repository

import com.projects.android8.myApp.data.source.remote.model.Meal
import com.projects.android8.myApp.data.source.remote.model.MealList
import com.projects.android8.myApp.data.source.remote.network.RetrofitModule

class MainRepository {
    private val apiServices = RetrofitModule.apiService
    suspend fun getRecipe() = apiServices.getRandomMeal()
    suspend fun getPopularItems(categoryName: String) = apiServices.getPopularItems(categoryName)
    suspend fun getCategories() = apiServices.getCategories()
    suspend fun getMealByName(name: String) = apiServices.getMealByName(name)



}