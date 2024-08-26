package com.projects.recipeapp.data.source.remote.network

import com.projects.recipeapp.data.source.remote.model.CategoryList
import com.projects.recipeapp.data.source.remote.model.MList
import com.projects.recipeapp.data.source.remote.model.MealsByCategoryList
import com.projects.recipeapp.data.source.remote.model.RandomMealResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiServices {

    @GET("lookup.php?")
    suspend fun getRecipeDetailsById(@Query("i") id: String): MList //Mohammed

    @GET("random.php")
    suspend fun getRandomMeal(): MList

    @GET("filter.php")
    suspend fun getPopularItems(@Query("c") categoryName: String): MealsByCategoryList

    @GET("categories.php")
    suspend fun getCategories(): CategoryList

    @GET("search.php?")
    suspend fun getMealByName(@Query("s") s: String): RandomMealResponse


}