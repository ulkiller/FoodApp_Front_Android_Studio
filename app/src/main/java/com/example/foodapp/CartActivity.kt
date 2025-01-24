package com.example.foodapp

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.foodapp.dto.CartManager
import com.example.foodapp.dto.OrderDto
import com.example.foodapp.model.response.ApiDataResponse
import com.example.foodapp.retrofit.RetrofitService
import com.example.foodapp.service.ApiService
import com.example.foodapp.token.TokenManager
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class CartActivity : AppCompatActivity() {

    private lateinit var tvTotal: TextView
    private lateinit var tvProductName: TextView
    private lateinit var tvProductPrice: TextView
    private lateinit var tvProductQuantity: TextView
    private lateinit var txtEmptyCart: TextView
    private lateinit var btnOrder: Button
    private lateinit var imgEmptyCart: ImageView
    private lateinit var cartLinear: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.cart_activity)

        tvTotal = findViewById(R.id.total)
        tvProductName = findViewById(R.id.productName)
        tvProductPrice = findViewById(R.id.productPrice)
        tvProductQuantity = findViewById(R.id.productQuantity)
        txtEmptyCart = findViewById(R.id.txtEmptyCart)
        imgEmptyCart = findViewById(R.id.imgEmptyCart)
        btnOrder = findViewById(R.id.btnOrder)
        cartLinear = findViewById(R.id.cartLinear)

        loadCartData()

        btnOrder.setOnClickListener {
            val context = this
            createOrder(context)
        }
    }

    private fun loadCartData() {
        val cartDto = CartManager.getCartData()

        if (cartDto != null) {
            tvTotal.text = "${cartDto.totalAmount}$"
            val product = cartDto.items.firstOrNull()?.productDto
            val quantity = cartDto.items.firstOrNull()?.quantity ?: 1
            val price = cartDto.items.firstOrNull()?.unitPrice ?: 0.0

            tvProductName.text = product?.name ?: "Unknown"
            tvProductPrice.text = "$$price"
            tvProductQuantity.text = "$quantity"

            cartLinear.visibility = View.VISIBLE
            txtEmptyCart.text = "Add more item to cart"
            imgEmptyCart.visibility = View.GONE
        } else {
            cartLinear.visibility = View.GONE
            txtEmptyCart.visibility = View.VISIBLE
            imgEmptyCart.visibility = View.VISIBLE
        }
    }

    private fun createOrder(context: Context) {
        val token = TokenManager.getToken(context)

        if (token != null) {
            val retrofitService = RetrofitService().getRetrofit()
            val apiService = retrofitService.create(ApiService::class.java)

            apiService.createOrder("Bearer $token")
                .enqueue(object : Callback<ApiDataResponse<OrderDto>> {
                    override fun onResponse(
                        call: Call<ApiDataResponse<OrderDto>>,
                        response: Response<ApiDataResponse<OrderDto>>
                    ) {
                        if (response.isSuccessful && response.body()?.data != null) {
                            Toast.makeText(
                                context,
                                response.body()?.message ?: "Order created successfully!",
                                Toast.LENGTH_SHORT
                            ).show()
                        } else {
                            val errorMessage = response.body()?.message ?: "Order creation failed!"
                            Toast.makeText(context, errorMessage, Toast.LENGTH_SHORT).show()
                        }
                    }

                    override fun onFailure(call: Call<ApiDataResponse<OrderDto>>, t: Throwable) {
                        Toast.makeText(context, "Connection Error: ${t.message}", Toast.LENGTH_SHORT).show()
                        Log.e(ProductDetailActivity::class.java.simpleName, "Error occurred", t)
                    }
                })
        } else {
            Toast.makeText(context, "Please log in!", Toast.LENGTH_SHORT).show()
            val intent = Intent(context, LoginActivity::class.java)
            context.startActivity(intent)
        }
    }

}


