package com.projects.android8.myApp.data.source.remote.network

import com.projects.android8.myApp.data.source.remote.model.CategoryList
import com.projects.android8.myApp.data.source.remote.model.MealList
import com.projects.android8.myApp.data.source.remote.model.MealsByCategoryList
import com.projects.android8.myApp.data.source.remote.model.RandomMealResponse
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query


interface ApiServices {

    @GET("lookup.php?")
    suspend fun getRecipeDetailsById (@Query("i") id : String) : MealList

    @GET("random.php")
    fun getRandomMeal() : Call<MealList>

    @GET("filter.php")
    fun getPopularItems(@Query("c") categoryName :String) : Call<MealsByCategoryList>

    @GET("categories.php")
    fun getCategories() : Call<CategoryList>

    @GET("search.php?")
    fun getMealByName(@Query("s") s:String):Call<RandomMealResponse>
}