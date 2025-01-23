package com.example.foodapp.model.response

data class UserResponse(
    val token: String = "",
    val success: Boolean = false,
    val statusCode: Int = 0
)