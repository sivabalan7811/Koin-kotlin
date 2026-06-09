package com.example.demo.userui.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.core.network.BaseResponse
import com.example.demo.repository.di.AuthLib
import com.example.demo.repository.model.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class UserViewModel (val application1: Application) : AndroidViewModel(application1) {
    val authRepo = AuthLib.getAuthRepo()

    private var _userList = MutableStateFlow<BaseResponse<List<User>>>(BaseResponse.Init)
    var userList: StateFlow<BaseResponse<List<User>>> = _userList.asStateFlow()

     fun getUser(){

        viewModelScope.launch {
            _userList.value = BaseResponse.Loading

            try {
                val response=  authRepo.getUsers()
                _userList.value = response
            } catch (e: Exception) {
                _userList.value =
                    BaseResponse.Error(e.message ?: "Unknown Error")
            }

        }
    }


}