package com.example.core.network

sealed class BaseResponse<out T> {

    object Init : BaseResponse<Nothing>()

    object Loading : BaseResponse<Nothing>()

    data class Success<T>(
        val data: T
    ) : BaseResponse<T>()

    data class Error(
        val message: String,
        val throwable: Throwable? = null
    ) : BaseResponse<Nothing>()
}