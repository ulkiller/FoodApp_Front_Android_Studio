package com.example.foodapp.model.response

data class ApiDataResponse<T>(
    val message: String,
    val data: T?
)
