package com.projects.recipeapp.details_and_favourite

import android.app.Application
import android.util.Log
import androidx.lifecycle.*
import com.projects.android8.myApp.data.source.remote.model.Recipe
import com.projects.android8.myApp.data.source.remote.network.RetrofitModule
import com.projects.recipeapp.data.repository.MainRepository
import com.projects.recipeapp.data.source.local.MealsDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class DetailsViewModel(application: Application) : AndroidViewModel(application) {
    val TAG = "MainMVVM"
    private val mutableMealDetail = MutableLiveData<List<Recipe.MealDetail>>()
    private val mutableMealBottomSheet = MutableLiveData<List<Recipe.MealDetail>>()
    private  var allMeals: LiveData<List<Recipe.MealDB>>
    private  var repository: MainRepository

    init {
        val mealDao = MealsDatabase.getInstance(application).dao()
        repository = MainRepository(mealDao)
        allMeals = repository.mealList
    }

    fun getAllSavedMeals() {
        viewModelScope.launch(Dispatchers.Main) {
        }
    }

    fun insertMeal(meal: Recipe.MealDB) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.insertFavoriteMeal(meal)
            withContext(Dispatchers.Main) {
            }
        }
    }

    fun deleteMeal(meal: Recipe.MealDB) = viewModelScope.launch(Dispatchers.IO) {
        repository.deleteMeal(meal)
    }

    fun getMealById(id: String) {
        RetrofitModule.apiService.getMealById(id).enqueue(object : Callback<Recipe.RandomMealResponse> {
            override fun onResponse(call: Call<Recipe.RandomMealResponse>, response: Response<Recipe.RandomMealResponse>) {
                mutableMealDetail.value = response.body()!!.meals
            }

            override fun onFailure(call: Call<Recipe.RandomMealResponse>, t: Throwable) {
                Log.e(TAG, t.message.toString())
            }

        })
    }

    fun isMealSavedInDatabase(mealId: String): Boolean {
        var meal: Recipe.MealDB? = null
        runBlocking(Dispatchers.IO) {
            meal = repository.getMealById(mealId)
        }
        if (meal == null)
            return false
        return true

    }

    fun deleteMealById(mealId:String){
        viewModelScope.launch(Dispatchers.IO) {
            repository.deleteMealById(mealId)
        }
    }

    fun getMealByIdBottomSheet(id: String) {
        RetrofitModule.apiService.getMealById(id).enqueue(object : Callback<Recipe.RandomMealResponse> {
            override fun onResponse(call: Call<Recipe.RandomMealResponse>, response: Response<Recipe.RandomMealResponse>) {
                mutableMealBottomSheet.value = response.body()!!.meals
            }

            override fun onFailure(call: Call<Recipe.RandomMealResponse>, t: Throwable) {
                Log.e(TAG, t.message.toString())
            }

        })
    }

    fun observeMealDetail(): LiveData<List<Recipe.MealDetail>> {
        return mutableMealDetail
    }

    fun observeMealBottomSheet(): LiveData<List<Recipe.MealDetail>> {
        return mutableMealBottomSheet
    }

    fun observeSaveMeal(): LiveData<List<Recipe.MealDB>> {
        return allMeals
    }
}