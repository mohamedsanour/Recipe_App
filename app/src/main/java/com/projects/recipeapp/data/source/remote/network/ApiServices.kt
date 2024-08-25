package com.projects.android8.myApp.data.source.remote.network

import com.projects.android8.myApp.data.source.remote.model.CategoryList
import com.projects.android8.myApp.data.source.remote.model.MealList
import com.projects.android8.myApp.data.source.remote.model.MealsByCategoryList
import com.projects.android8.myApp.data.source.remote.model.Recipe
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiServices {

    @GET("lookup.php?")
    suspend fun getRecipeDetailsById (@Query("i") id : String) : MealList

    @GET("random.php")
    suspend fun getRandomMeal(): MealList

    @GET("filter.php")
    suspend fun getPopularItems(@Query("c") categoryName :String) : MealsByCategoryList

    @GET("categories.php")
    suspend fun getCategories() : CategoryList

    @GET("search.php?")
    fun getMealByName(@Query("s") s:String): Recipe.RandomMealResponse
    suspend fun getMealByName(@Query("s") s:String): RandomMealResponse


}