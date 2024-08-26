package com.projects.recipeapp.ui.recipe.details

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.projects.recipeapp.data.repository.MainRepository
import com.projects.recipeapp.data.source.local.MealDB
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class DetailsViewModel(private val repository: MainRepository) : ViewModel() { //Mohammed
    private var _recipeDetailsById = MutableLiveData<MealDB>()
    private val recipeDetailsById: LiveData<MealDB> = _recipeDetailsById
    private var favourites: LiveData<List<MealDB>> = repository.favouriteList?: MutableLiveData()

    private var _isFavourite = MutableLiveData<Boolean>()
    val isFavourite: LiveData<Boolean> = _isFavourite

    fun getRecipeDetailsById(id: String) {
        viewModelScope.launch {
            val recipeDetailsById = repository.getRecipeDetailsById(id)
            recipeDetailsById?.let {
                _recipeDetailsById.postValue(it)
                checkIfFavourite(it.idMeal)
            }
        }
    }

    fun addRecipeToFavorites() {
        viewModelScope.launch(Dispatchers.IO) {
            _recipeDetailsById.value?.let {
                repository.saveToFavourite(it)
                _isFavourite.postValue(true)
            }
        }
    }


    fun removeRecipeFromFavorites() {
        viewModelScope.launch(Dispatchers.IO) {
            _recipeDetailsById.value?.let {
                repository.removeFromFavourite(it.idMeal)
                _isFavourite.postValue(false)
            }
        }
    }

    private fun checkIfFavourite(mealId: String) {
        viewModelScope.launch {
            val meal = repository.getMealById(mealId)
            _isFavourite.postValue(meal != null)
        }
    }

    fun observeGetRecipeByIdLiveData(): LiveData<MealDB> { //Mohammed
        return recipeDetailsById
    }

    fun observeSaveMeal(): LiveData<List<MealDB>> { //Mohammed
        return favourites
    }
}