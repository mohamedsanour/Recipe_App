package com.projects.recipeapp.data.home

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.projects.android8.myApp.data.source.remote.model.Category
import com.projects.android8.myApp.data.source.remote.model.CategoryList
import com.projects.android8.myApp.data.source.remote.model.Meal
import com.projects.android8.myApp.data.source.remote.model.MealList
import com.projects.android8.myApp.data.source.remote.model.MealsByCategory
import com.projects.android8.myApp.data.source.remote.model.MealsByCategoryList
import com.projects.android8.myApp.data.source.remote.network.RetrofitModule
import com.projects.recipeapp.data.repository.MainRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class HomeViewModel() : ViewModel() {
    private var randomMealLiveData = MutableLiveData<Meal>()
    private var popularItemsLiveData = MutableLiveData<List<MealsByCategory>>()
    private var categoriesLiveData = MutableLiveData<List<Category>>()
    private var searchMealsLiveData = MutableLiveData<List<Meal>>()
    private val repository = MainRepository()
    private val _recipes = MutableLiveData<ArrayList<MealList>>()
    val recipes : LiveData<ArrayList<MealList>> = _recipes

    fun getRandomMeal(){
        viewModelScope.launch (Dispatchers.IO){
            val recipes = repository.getRecipe()
            _recipes.postValue(recipes)
        }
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