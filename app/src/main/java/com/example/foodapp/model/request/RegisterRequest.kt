package com.example.foodapp.model.request

data class RegisterRequest(
    val nameSurname: String,
    val username: String,
    val password: String,
    val repassword: String
)