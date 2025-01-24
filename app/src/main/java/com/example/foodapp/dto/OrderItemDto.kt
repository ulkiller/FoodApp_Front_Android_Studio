package com.example.foodapp.dto

import java.math.BigDecimal

data class OrderItemDto(
    val quantity: Int = 0,

    val price: BigDecimal = BigDecimal.ZERO,

    val productDto: ProductDto = ProductDto(),
)