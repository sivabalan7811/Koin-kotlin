package com.example.demo.repository.repo

import android.app.Application
import com.example.core.network.BaseResponse
import com.example.demo.core.di.KtorNetworkLib
import com.example.demo.repository.model.User
import io.ktor.client.call.body
import io.ktor.client.request.get

class AuthRepo internal constructor(application: Application){
    val client = KtorNetworkLib.getKtorClient()


    suspend fun getUsers() : BaseResponse<List<User>> {
        try {
            val httpResponse = client.httpClient.get("users")
            return BaseResponse.Success(httpResponse.body())
        }catch (e: Exception){
            return BaseResponse.Error("Error")
        }
    }
}