package com.example.userslistapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.userslistapp.data.model.User
import com.example.userslistapp.data.repository.UserRepository
import kotlinx.coroutines.launch

class UserViewModel : ViewModel() {
    private val repository = UserRepository()
    private val _users = MutableLiveData<List<User>>()
    val users: LiveData<List<User>> = _users


    private val _error  = MutableLiveData<String>()
    val error :MutableLiveData<String> = _error

    init {

    }

    private fun fetchUsers(){
        viewModelScope.launch {
            try {
                val userlist = repository.getUsers()
                _users.value= userlist
            }
            catch (e: Exception){
                _error.value= e.message
            }
        }
    }



}