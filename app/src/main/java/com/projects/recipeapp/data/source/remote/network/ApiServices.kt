package com.projects.android8.myApp.data.source.remote.network


import com.projects.android8.myApp.data.source.remote.model.MealsByCategoryList
import com.projects.android8.myApp.data.source.remote.model.Recipe
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiServices {
    @GET("categories.php")
    fun getCategories(): Call<Recipe.CategoryResponse>

    @GET("filter.php?")
    fun getMealsByCategory(@Query("i") category: String): Call<Recipe.MealsResponse>

    @GET("random.php")
    fun getRandomMeal(): Call<Recipe.RandomMealResponse>

    @GET("lookup.php?")
    fun getMealById(@Query("i") id: String): Call<Recipe.RandomMealResponse>

    @GET("search.php?")
    fun getMealByName(@Query("s") s: String): Call<Recipe.RandomMealResponse>

    @GET("filter.php")
    fun getPopularItems(@Query("c") categoryName: String): Call<MealsByCategoryList>


}