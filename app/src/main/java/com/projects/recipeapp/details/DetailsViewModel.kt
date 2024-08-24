package com.projects.recipeapp.details

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.projects.recipeapp.data.repository.MainRepository
import com.projects.recipeapp.data.source.local.MealDB
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class DetailsViewModel() : ViewModel() { //Mohammed
    private val repository = MainRepository()
    private var _recipeDetailsById = MutableLiveData<MealDB>()
    val recipeDetailsById: LiveData<MealDB> = _recipeDetailsById

    private var _favourite = MutableLiveData<List<MealDB>>()
     val favourite: LiveData<List<MealDB>> get() = _favourite

    fun getRecipeDetailsById(id: String) { //Mohammed
        viewModelScope.launch {
            val recipeDetailsById = repository.getRecipeDetailsById(id)
            recipeDetailsById?.let {
                _recipeDetailsById.postValue(it)
            }
        }
    }

    fun addRecipeToFavorites() { //Mohammed
        viewModelScope.launch(Dispatchers.IO) {
            _recipeDetailsById.value?.let {
                repository.saveToFavourite(it)


            }
        }
    }


    fun removeRecipeFromFavorites() { //Mohammed
        viewModelScope.launch(Dispatchers.IO) {
            _recipeDetailsById.value?.let { it.idMeal?.let { it1 ->
                repository.removeFromFavourite(
                    it1
                )
            } }
        }

    }

    suspend fun getAllFavourite() { //Mohammed
        _favourite = repository.getFavouriteMeals() as MutableLiveData
    }

    fun observeGetRecipeByIdLiveData(): LiveData<MealDB> { //Mohammed
        return recipeDetailsById
    }



}



