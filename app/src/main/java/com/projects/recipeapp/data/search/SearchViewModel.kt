package com.projects.recipeapp.data.search

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel


class SearchViewModel : ViewModel() {
    private var searchedMealLiveData = MutableLiveData<MealDetail>()


    fun searchMealDetail(name: String,context: Context?) {
//        RetrofitModule.apiService.getMealByName(name).enqueue(object : Callback<RandomMealResponse> {
//            override fun onResponse(call: Call<RandomMealResponse>, response: Response<RandomMealResponse>) {
//                if (response.body()?.meals == null)
//                    Toast.makeText(context?.applicationContext, "No such a meal", Toast.LENGTH_SHORT).show()
//                else
//                    searchedMealLiveData.value = response.body()!!.meals[0]
//            }
//
//            override fun onFailure(call: Call<RandomMealResponse>, t: Throwable) {
//                Log.e("TAG", t.message.toString())
//            }
//
//        })
    }

    fun observeSearchLiveData(): LiveData<MealDetail> {
        return searchedMealLiveData
    }
}