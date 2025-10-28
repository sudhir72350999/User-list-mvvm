package com.example.userslistapp.data.repository

import com.example.userslistapp.data.model.User
import com.example.userslistapp.data.remote.RetrofitInstance

class UserRepository {
    suspend fun getUsers() : List<User>{
        return RetrofitInstance.api.getUsers()
    }
}