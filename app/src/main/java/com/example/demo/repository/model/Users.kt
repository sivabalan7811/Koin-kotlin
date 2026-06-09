package com.example.demo.repository.model


import kotlinx.serialization.Serializable


@Serializable
data class User(
    val id: Int,
    val name: String,
    val email: String,
    val phone: String,
    val company: Company
)
@Serializable
data class Company(
    val name: String
)