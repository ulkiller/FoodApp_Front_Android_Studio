package com.example.foodapp

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.foodapp.dto.CartDto
import com.example.foodapp.dto.CartManager
import com.example.foodapp.model.response.ApiDataResponse
import com.example.foodapp.recycleView.addOns.AddOnAdapter
import com.example.foodapp.retrofit.RetrofitService
import com.example.foodapp.service.ApiService
import com.example.foodapp.token.TokenManager
import com.google.gson.Gson
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ProductDetailActivity : AppCompatActivity() {

    private lateinit var tvProductName: TextView
    private lateinit var tvProductDescription: TextView
    private lateinit var tvPrice: TextView
    private lateinit var tvRating: TextView
    private lateinit var btnAddToCart: Button
    private lateinit var btnIncrease: ImageButton
    private lateinit var btnDecrease: ImageButton
    private lateinit var tvQuantity: TextView
    private lateinit var productImage: ImageView
    private lateinit var rvAddOns: RecyclerView

    private var quantity: Int = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.product_detail)

        // View Binding
        tvProductName = findViewById(R.id.tvProductName)
        tvProductDescription = findViewById(R.id.productDescription)
        tvPrice = findViewById(R.id.tvBurgerPrice)
        tvRating = findViewById(R.id.star)
        btnAddToCart = findViewById(R.id.addCartBtn)
        btnIncrease = findViewById(R.id.btnIncrease)
        btnDecrease = findViewById(R.id.btnDecrease)
        tvQuantity = findViewById(R.id.tvQuantity)
        productImage = findViewById(R.id.productImg)
        rvAddOns = findViewById(R.id.rvAddOns)

        val name = intent.getStringExtra("productName")
        val price = intent.getDoubleExtra("productPrice", 0.0)
        val imageRes = intent.getIntExtra("productImage", 0)

        tvProductName.text = name
        tvPrice.text = "$price$"
        productImage.setImageResource(imageRes)

        // Set product details (simulate API response)
        tvProductDescription.text = "Big juicy beef burger with cheese, lettuce, tomato, onions and special sauce!"
        tvRating.text = "⭐ 4.8"

        // Handle quantity increase/decrease
        btnIncrease.setOnClickListener {
            quantity++
            tvQuantity.text = quantity.toString()
        }

        btnDecrease.setOnClickListener {
            if (quantity > 1) {
                quantity--
                tvQuantity.text = quantity.toString()
            }
        }

        // Setup RecyclerView for Add Ons
        rvAddOns.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        rvAddOns.adapter = AddOnAdapter(getSampleAddOns())

        // Handle Add to Cart button click
        btnAddToCart.setOnClickListener {
            val productId = 1L
            val context = this
            addItemToCart(context, productId, quantity)
        }
    }

    private fun getSampleAddOns(): List<Int> {
        return listOf(
            R.drawable.cheese,
            R.drawable.ketcap,
            R.drawable.sous
        )
    }

    private fun addItemToCart(context: Context, productId: Long, quantity: Int) {
        val token = TokenManager.getToken(context)

        if (token != null) {
            val retrofitService = RetrofitService().getRetrofit()
            val apiService = retrofitService.create(ApiService::class.java)

            apiService.addItemToCart("Bearer $token", productId, quantity)
                .enqueue(object : Callback<ApiDataResponse<CartDto>> {
                    override fun onResponse(
                        call: Call<ApiDataResponse<CartDto>>,
                        response: Response<ApiDataResponse<CartDto>>
                    ) {
                        if (response.isSuccessful && response.body()?.data != null) {

                            val cartDto = response.body()?.data!!
                            CartManager.setCartData(cartDto)

                            Toast.makeText(
                                context,
                                response.body()?.message ?: "Product's added to cart successfully!",
                                Toast.LENGTH_SHORT
                            ).show()
                        } else {
                            val errorMessage = response.body()?.message ?: "Product's not added to cart!"
                            Toast.makeText(context, errorMessage, Toast.LENGTH_SHORT).show()
                        }
                    }

                    override fun onFailure(call: Call<ApiDataResponse<CartDto>>, t: Throwable) {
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
