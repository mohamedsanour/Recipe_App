package com.projects.android8.myApp.data.source.remote.network


import com.projects.recipeapp.data.source.local.MealDB
import com.projects.recipeapp.data.source.local.MealList
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiServices {

    @GET("lookup.php?")
    suspend fun getRecipeDetailsById (@Query("i") id : String) : MealList

}