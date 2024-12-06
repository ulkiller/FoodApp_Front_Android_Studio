package com.example.foodapp.service

import com.example.foodapp.model.request.LoginRequest
import com.example.foodapp.model.request.SignupRequest
import com.example.foodapp.model.response.LoginResponse
import com.example.foodapp.model.response.SignupResponse
import retrofit2.Call
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {

    @POST("/api/auth/login")
    fun login(@Body loginRequest: LoginRequest): Call<LoginResponse>

    @POST("/api/auth/signup")
    fun signup(@Body signupRequest: SignupRequest): Call<SignupResponse>

}