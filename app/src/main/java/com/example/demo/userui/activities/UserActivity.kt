package com.example.demo.userui.activities

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.lifecycle.lifecycleScope
import com.example.core.network.BaseResponse
import com.example.demo.ui.theme.DemoTheme
import com.example.demo.userui.compose.UserListScreen
import com.example.demo.userui.uimodels.UserListUIModels
import com.example.demo.userui.viewmodels.UserViewModel
import kotlinx.coroutines.launch

class UserActivity : ComponentActivity() {
    var userUIModels = mutableStateOf(UserListUIModels())
    val authViewModel by viewModels<UserViewModel>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DemoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    UserListScreen(
                        users = userUIModels.value.user,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
        lifecycleScope.launch {
            authViewModel.userList.collect{
                when (val state = it) {

                    is BaseResponse.Init -> {

                        Log.d("Data : ","Init")
                    }

                    is BaseResponse.Loading -> {

                        Log.d("Data : ","Loading")
                    }

                    is BaseResponse.Success -> {
                        val data = state.data
                       Log.d("Data : ","Dats ${data}")
                        userUIModels.value = userUIModels.value.copy(
                            user = data
                        )

                    }

                    is BaseResponse.Error -> {
                        val message = state.message
                        Log.d("Data : ","Error")
                        // Show error message
                    }
                }
            }
        }
        authViewModel.getUser()
    }
}
