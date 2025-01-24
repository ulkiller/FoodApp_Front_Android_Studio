package com.example.foodapp.dto

import java.math.BigDecimal

data class CartDto(
    var totalAmount: BigDecimal = BigDecimal.ZERO,
    var items: MutableSet<CartItemDto> = mutableSetOf()
)