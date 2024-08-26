package com.projects.recipeapp.ui.recipe.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.projects.recipeapp.data.repository.MainRepository

class DetailsViewModelFactory(private val repository: MainRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(DetailsViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return DetailsViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}