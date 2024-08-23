package com.projects.recipeapp.data.search

import android.content.Context
import android.util.Log
import android.widget.Toast
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.projects.android8.myApp.data.source.remote.model.Recipe
import com.projects.android8.myApp.data.source.remote.network.RetrofitModule
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class SearchViewModel : ViewModel() {
    private var searchedMealLiveData = MutableLiveData<Recipe.MealDetail>()


    fun searchMealDetail(name: String,context: Context?) {
        RetrofitModule.apiService.getMealByName(name).enqueue(object : Callback<Recipe.RandomMealResponse> {
            override fun onResponse(call: Call<Recipe.RandomMealResponse>, response: Response<Recipe.RandomMealResponse>) {
                if (response.body()?.meals == null)
                    Toast.makeText(context?.applicationContext, "No such a meal", Toast.LENGTH_SHORT).show()
                else
                    searchedMealLiveData.value = response.body()!!.meals[0]
            }

            override fun onFailure(call: Call<Recipe.RandomMealResponse>, t: Throwable) {
                Log.e("TAG", t.message.toString())
            }

        })
    }

    fun observeSearchLiveData(): LiveData<Recipe.MealDetail> {
        return searchedMealLiveData
    }
}