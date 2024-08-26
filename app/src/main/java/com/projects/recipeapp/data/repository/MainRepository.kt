package com.projects.recipeapp.data.repository

import androidx.lifecycle.LiveData
import com.projects.recipeapp.data.source.remote.network.ApiServices
import com.projects.recipeapp.data.source.remote.network.RetrofitModule
import com.projects.recipeapp.data.source.local.DataDao
import com.projects.recipeapp.data.source.local.MealDB

class MainRepository(
    private val dataDao: DataDao? = null,
    private val apiServices: ApiServices = RetrofitModule.apiService
) {


    val favouriteList: LiveData<List<MealDB>>? = dataDao?.getAllMeals()

    suspend fun getRecipeDetailsById(id: String) =
        apiServices.getRecipeDetailsById(id).meals.firstOrNull() //Mohammed

    suspend fun saveToFavourite(mealDb: MealDB) { //Mohammed
        dataDao?.insertMeal(mealDb)
    }

    suspend fun removeFromFavourite(mealDb: String) { //Mohammed
        dataDao?.deleteMealById(mealDb)
    }


    suspend fun getMealById(mealId: String): MealDB? {
        return dataDao?.getMealById(mealId)
    }

    suspend fun getRecipe() = apiServices.getRandomMeal()
    suspend fun getPopularItems(categoryName: String) = apiServices.getPopularItems(categoryName)
    suspend fun getCategories() = apiServices.getCategories()
    suspend fun getMealByName(name: String) = apiServices.getMealByName(name)

}