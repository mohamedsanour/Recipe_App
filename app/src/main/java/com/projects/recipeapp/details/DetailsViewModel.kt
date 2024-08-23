package com.projects.recipeapp.details

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.projects.recipeapp.data.repository.MainRepository
import com.projects.recipeapp.data.source.local.MealDB
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class DetailsViewModel : ViewModel() {
    private val repository = MainRepository()

    private var _recipeDetailsById = MutableLiveData<MealDB>()
    private val recipeDetailsById: LiveData<MealDB> = _recipeDetailsById

    private var _recipeAddedToFavourite = MutableLiveData<MealDB>()
    private val recipeAddedToFavourite: LiveData<MealDB> = _recipeAddedToFavourite

    fun getRecipeDetailsById(id: String) {
        viewModelScope.launch {
            val recipeDetailsById = repository.getRecipeDetailsById(id)
            recipeDetailsById?.let {
                _recipeDetailsById.postValue(it)
                Log.e("TAG", "getRecipeDetailsById:$recipeDetailsById ")
            }

        }
    }

    fun addRecipeToFavorites() {
        viewModelScope.launch(Dispatchers.IO) {
            _recipeDetailsById.value?.let { repository.saveToFavourite(it) }

        }

    }
    fun removeRecipeFromFavorites() {
        viewModelScope.launch(Dispatchers.IO) {
            _recipeDetailsById.value?.let { repository.removeFromFavourite(it) }
        }

    }


    fun observeGetRecipeByIdLiveData(): LiveData<MealDB> {
        return recipeDetailsById
    }
}

