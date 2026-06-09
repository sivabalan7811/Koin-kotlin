package com.example.demo.userui.uimodels

import com.example.demo.repository.model.User


data class UserListUIModels (
   val user: List<User> = mutableListOf()
)