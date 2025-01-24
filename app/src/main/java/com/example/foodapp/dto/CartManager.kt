package com.example.foodapp.dto

object CartManager {
    private var cartDto: CartDto? = null

    fun getCartData(): CartDto? {
        return cartDto
    }

    fun setCartData(cart: CartDto) {
        cartDto = cart
    }
}
