package com.projects.recipeapp.data.repository

import android.util.Log
import androidx.lifecycle.LiveData
import com.projects.recipeapp.data.source.local.UserDao
import com.projects.recipeapp.data.source.local.UserEntity

class UserRepository(private val userDao: UserDao) {
    val allUsers: LiveData<List<UserEntity>> = userDao.getAllUsers()
    suspend fun insert(user: UserEntity) {
        Log.e("TAG", "before insert: repository ")
        userDao.insertUser(user)
        Log.e("TAG", "after insert: repository ")
    }

    suspend fun findUser(userEmail: String, userPassword: String): UserEntity? {
        return userDao.getUser(userEmail, userPassword)
    }

}