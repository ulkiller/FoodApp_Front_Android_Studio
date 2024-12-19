package com.example.foodapp.service

import com.example.foodapp.model.request.LoginRequest
import com.example.foodapp.model.request.RegisterRequest
import com.example.foodapp.model.response.UserResponse
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {

    @POST("/login/auth")
    fun login(@Body loginRequest: LoginRequest): Call<UserResponse>

    @POST("/login/save")
    fun signup(@Body registerRequest: RegisterRequest): Call<UserResponse>

}