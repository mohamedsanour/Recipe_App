package com.projects.recipeapp.ui.recipe.search

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.projects.android8.myApp.data.source.remote.model.Recipe
import com.projects.recipeapp.data.repository.MainRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class SearchViewModel : ViewModel() {
    private var searchedMealLiveData = MutableLiveData<Recipe.RandomMealResponse>()
    private val repository = MainRepository()

    fun searchMealDetail(name: String) {

        viewModelScope.launch(Dispatchers.IO) {
            val recipes = repository.getMealByName(name)
            searchedMealLiveData.postValue(recipes)
        }
    }

    fun observeSearchLiveData(): LiveData<Recipe.RandomMealResponse> {
        return searchedMealLiveData
    }
}
