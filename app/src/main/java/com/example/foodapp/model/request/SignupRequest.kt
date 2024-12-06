package com.example.foodapp.model.request

data class SignupRequest(
    val name: String,
    val email: String,
    val password: String,
    val repassword: String
)