package com.projects.recipeapp.ui.recipe.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.projects.recipeapp.data.source.remote.model.CategoryList
import com.projects.recipeapp.data.source.remote.model.MList
import com.projects.recipeapp.data.source.remote.model.MealsByCategoryList
import com.projects.recipeapp.data.repository.MainRepository
import com.projects.recipeapp.data.source.local.MealDB
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {
    private var randomMealLiveData = MutableLiveData<MealDB>()
    private var popularItemsLiveData = MutableLiveData<MealsByCategoryList>()
    private var categoriesLiveData = MutableLiveData<CategoryList>()
    private val repository = MainRepository()
    private val _recipes = MutableLiveData<MList>()

    fun getRandomMeal() {
        viewModelScope.launch(Dispatchers.IO) {
            val recipes = repository.getRecipe()
            _recipes.postValue(recipes)
        }
    }


    fun getPopularItems() {
        viewModelScope.launch(Dispatchers.IO) {
            val recipes = repository.getPopularItems("SeaFood")
            popularItemsLiveData.postValue(recipes)
        }
    }

    fun getCategories() {
        viewModelScope.launch(Dispatchers.IO) {
            val recipes = repository.getCategories()
            categoriesLiveData.postValue(recipes)
        }
    }

    fun observeRandomMealLivedata(): LiveData<MealDB> {
        return randomMealLiveData
    }

    fun observePopularItemsLiveData(): LiveData<MealsByCategoryList> {
        return popularItemsLiveData
    }

    fun observeCategoriesLiveData(): LiveData<CategoryList> {
        return categoriesLiveData
    }
}