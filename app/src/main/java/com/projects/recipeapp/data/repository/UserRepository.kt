package com.projects.recipeapp.data.repository

import com.projects.recipeapp.data.source.local.UserDao
import com.projects.recipeapp.data.source.local.UserEntity

class UserRepository(private val userDao: UserDao) {

    suspend fun insert(user: UserEntity) {
        userDao.insertUser(user)
    }

    suspend fun findUser(userEmail: String, userPassword: String): UserEntity? {
        return userDao.getUser(userEmail, userPassword)
    }

}