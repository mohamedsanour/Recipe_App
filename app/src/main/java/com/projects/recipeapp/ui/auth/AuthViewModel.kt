package com.projects.recipeapp.ui.auth

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.projects.recipeapp.data.repository.UserRepository
import com.projects.recipeapp.data.source.local.UserEntity
import kotlinx.coroutines.launch

class AuthViewModel(private val repository: UserRepository) : ViewModel() {
    private val _userData = MutableLiveData<List<UserEntity?>>()
    private val userData: LiveData<List<UserEntity?>> = _userData
    val allUsers: LiveData<List<UserEntity>> = repository.allUsers
    fun insetUser(userEntity: UserEntity) = viewModelScope.launch {
        repository.insert(userEntity)
        _userData.value = listOf(userEntity)
        Log.e("TAG", "findUser: ${userData.value}")
    }


    fun findUser(userEmail: String, userPassword: String): LiveData<List<UserEntity?>> {
        viewModelScope.launch {
            _userData.postValue(listOf(repository.findUser(userEmail, userPassword)))
        }
        Log.e("TAG", "findUser: ${userData.value}")
        return userData
    }


}