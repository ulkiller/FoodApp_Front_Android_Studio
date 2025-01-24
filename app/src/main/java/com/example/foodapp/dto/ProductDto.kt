package com.example.foodapp.dto

import java.math.BigDecimal

data class ProductDto(
    var name: String? = null,
    var star: Double = 5.0,
    var price: BigDecimal? = null,
    var quantity: Int = 1,
    var description: String? = null,
    var categoryName: String? = null
)
