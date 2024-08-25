package com.projects.android8.myApp.data.source.remote.network

import com.projects.android8.myApp.data.source.remote.model.Category
import com.projects.android8.myApp.data.source.remote.model.CategoryList
import com.projects.android8.myApp.data.source.remote.model.Meal
import com.projects.android8.myApp.data.source.remote.model.MealList
import com.projects.android8.myApp.data.source.remote.model.MealsByCategory
import com.projects.android8.myApp.data.source.remote.model.MealsByCategoryList
import com.projects.android8.myApp.data.source.remote.model.RandomMealResponse
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiServices {

    @GET("random.php")
    suspend fun getRandomMeal(): MealList

    @GET("filter.php")
    suspend fun getPopularItems(@Query("c") categoryName :String) : MealsByCategoryList

    @GET("categories.php")
    suspend fun getCategories() : CategoryList

    @GET("search.php?")
    suspend fun getMealByName(@Query("s") s:String): RandomMealResponse


}