package com.example.foodapp.model.response

data class UserResponse(
    val success: Boolean,
    val accessToken: String,
    val statusCode: Int
)