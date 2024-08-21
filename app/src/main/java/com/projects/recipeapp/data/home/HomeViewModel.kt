package com.projects.recipeapp.data.home

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.projects.android8.myApp.data.source.remote.model.Category
import com.projects.android8.myApp.data.source.remote.model.CategoryList
import com.projects.android8.myApp.data.source.remote.model.Meal
import com.projects.android8.myApp.data.source.remote.model.MealList
import com.projects.android8.myApp.data.source.remote.model.MealsByCategory
import com.projects.android8.myApp.data.source.remote.model.MealsByCategoryList
import com.projects.android8.myApp.data.source.remote.network.RetrofitModule
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class HomeViewModel() : ViewModel() {
    private var randomMealLiveData = MutableLiveData<Meal>()
    private var popularItemsLiveData = MutableLiveData<List<MealsByCategory>>()
    private var categoriesLiveData = MutableLiveData<List<Category>>()
    private var searchMealsLiveData = MutableLiveData<List<Meal>>()

    fun getRandomMeal(){
        RetrofitModule.apiService.getRandomMeal().enqueue(object  : Callback<MealList> {
            override fun onResponse(call: Call<MealList>, response: Response<MealList>) {
                if (response.body() != null){
                    val randomMeal : Meal = response.body()!!.meals[0]
                    randomMealLiveData.value = randomMeal
                }else{
                    return
                }
            }

            override fun onFailure(call: Call<MealList>, t: Throwable) {
                Log.d("HomeFragment", t.message.toString())
            }
        })
    }

    fun getPopularItems(){
        RetrofitModule.apiService.getPopularItems("SeaFood").enqueue(object :
            Callback<MealsByCategoryList> {
            override fun onResponse(call: Call<MealsByCategoryList>, response: Response<MealsByCategoryList>) {
                if (response.body() !=null){
                    popularItemsLiveData.value = response.body()!!.meals
                }
            }

            override fun onFailure(call: Call<MealsByCategoryList>, t: Throwable) {
                Log.d("HomeFragment", t.message.toString())
            }
        })
    }
    fun observeSearchMealsLiveData() : LiveData<List<Meal>> = searchMealsLiveData

    fun getCategories(){
        RetrofitModule.apiService.getCategories().enqueue(object  : Callback<CategoryList> {
            override fun onResponse(call: Call<CategoryList>, response: Response<CategoryList>) {
                response.body()?.let { categoryList ->
                    categoriesLiveData.postValue(categoryList.categories)
                }
            }

            override fun onFailure(call: Call<CategoryList>, t: Throwable) {
                Log.e("HomeViewModel", t.message.toString() )
            }

        })
    }

    fun observeRandomMealLivedata() : LiveData<Meal> {
        return randomMealLiveData
    }
    fun observePopularItemsLiveData(): LiveData<List<MealsByCategory>> {
        return popularItemsLiveData
    }
    fun observeCategoriesLiveData(): LiveData<List<Category>> {
        return categoriesLiveData
    }
}