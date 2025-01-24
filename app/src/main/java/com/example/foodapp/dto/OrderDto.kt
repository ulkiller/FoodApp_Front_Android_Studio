package com.example.foodapp.dto

import java.math.BigDecimal
import java.time.LocalDateTime

data class OrderDto(
    val totalAmount: BigDecimal = BigDecimal.ZERO,
    val status: String = "",
    val orderDate: String,
    val items: MutableList<OrderItemDto> = mutableListOf()
)