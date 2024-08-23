package com.projects.recipeapp.data.repository

import com.projects.android8.myApp.data.source.remote.network.RetrofitModule
import com.projects.recipeapp.data.source.local.MealDB
import androidx.lifecycle.LiveData
import com.projects.android8.myApp.data.source.remote.model.Recipe
import com.projects.recipeapp.data.source.local.DataDao


class MainRepository {
    private val apiServices = RetrofitModule.apiService
    suspend fun getRecipe() = apiServices.getRandomMeal()
    suspend fun getPopularItems(categoryName:String) = apiServices.getPopularItems(categoryName)
    suspend fun getCategories() = apiServices.getCategories()



    suspend fun getRecipeDetailsById(id : String) = apiServices.getRecipeDetailsById(id).meals.firstOrNull()

    suspend fun saveToFavourite(mealDb : MealDB){
        TODO("implement room" )
    }

    suspend fun removeFromFavourite(mealDb : MealDB){
        TODO("implement room" )
    }

    suspend fun getMealById(mealId: String): Recipe.MealDB {
        return mealDao.getMealById(mealId)
    }

    suspend fun deleteMealById(mealId: String) {
        mealDao.deleteMealById(mealId)
    }

    suspend fun deleteMeal(meal: Recipe.MealDB) = mealDao.deleteMeal(meal)


}