package com.projects.android8.myApp.data.source.remote.network

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
//Retrofit Client
object RetrofitModule {
    private const val BASE_URL = "https://www.themealdb.com/api/json/v1/1/"


    //Interceptor will log all HTTP request
    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }
    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .build()

    private val retrofitClient = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    // Exposing the ApiService interface for making network requests
    val apiService: ApiServices = retrofitClient.create(ApiServices::class.java)

}