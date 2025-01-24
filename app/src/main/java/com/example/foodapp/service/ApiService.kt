package com.example.foodapp.service

import com.example.foodapp.dto.CartDto
import com.example.foodapp.dto.OrderDto
import com.example.foodapp.model.request.LoginRequest
import com.example.foodapp.model.request.RegisterRequest
import com.example.foodapp.model.response.ApiDataResponse
import com.example.foodapp.model.response.UserResponse
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.Headers
import retrofit2.http.POST
import retrofit2.http.Query

interface ApiService {

    @POST("/login/auth")
    fun login(@Body loginRequest: LoginRequest): Call<UserResponse>

    @POST("/login/save")
    fun signup(@Body registerRequest: RegisterRequest): Call<UserResponse>

    @POST("api/v1/cartItem/add")
    @Headers("Content-Type: application/json")
    fun addItemToCart(
        @Header("Authorization") token: String,
        @Query("productId") productId: Long,
        @Query("quantity") quantity: Int
    ): Call<ApiDataResponse<CartDto>>

    @POST("api/v1/order/checkout")
    @Headers("Content-Type: application/json")
    fun createOrder(
        @Header("Authorization") token: String
    ): Call<ApiDataResponse<OrderDto>>


}