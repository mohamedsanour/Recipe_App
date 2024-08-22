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
    private var popularItemsLiveData = MutableLiveData<MealsByCategoryList>()
    private var categoriesLiveData = MutableLiveData<CategoryList>()
    private var searchMealsLiveData = MutableLiveData<List<Meal>>()
    private val repository = MainRepository()
    private val _recipes = MutableLiveData<MealList>()
    val recipes : LiveData<MealList> = _recipes

    fun getRandomMeal(){
        viewModelScope.launch (Dispatchers.IO){
            val recipes = repository.getRecipe()
            _recipes.postValue(recipes)
        }
    }


    fun getPopularItems(){
        viewModelScope.launch (Dispatchers.IO){
            val recipes = repository.getPopularItems("SeaFood")
            popularItemsLiveData.postValue(recipes)
        }
    }

    fun observeSearchMealsLiveData() : LiveData<List<Meal>> = searchMealsLiveData

    fun getCategories(){
        viewModelScope.launch (Dispatchers.IO){
            val recipes = repository.getCategories()
            categoriesLiveData.postValue(recipes)
        }
    }

    fun observeRandomMealLivedata() : LiveData<Meal> {
        return randomMealLiveData
    }
    fun observePopularItemsLiveData(): LiveData<MealsByCategoryList> {
        return popularItemsLiveData
    }
    fun observeCategoriesLiveData(): LiveData<CategoryList> {
        return categoriesLiveData
    }
}