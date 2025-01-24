package com.example.foodapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.foodapp.recycleView.category.Category
import com.example.foodapp.recycleView.category.CategoryAdapter
import com.example.foodapp.recycleView.popular.PopularAdapter
import com.example.foodapp.recycleView.popular.PopularProduct
import com.google.android.material.bottomnavigation.BottomNavigationView

class DashboardActivity : AppCompatActivity() {

    private lateinit var rvCategories: RecyclerView
    private lateinit var rvPopular: RecyclerView
    private lateinit var categoryAdapter: CategoryAdapter
    private lateinit var popularAdapter: PopularAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.dashboard)

        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottomNavigation)

        bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.home -> {
                    startActivity(Intent(this, DashboardActivity::class.java))
                    true
                }
                R.id.cart -> {
                    startActivity(Intent(this, CartActivity::class.java))
                    true
                }
                else -> false
            }
        }

        rvCategories = findViewById(R.id.rvCategories)

        val categoryList = listOf(
            Category(1, "All", R.drawable.salad),
            Category(2, "Burgers", R.drawable.burger2),
            Category(3, "Pizza", R.drawable.pizza),
            Category(4, "Desserts", R.drawable.desserts)
        )

        categoryAdapter = CategoryAdapter(categoryList)
        rvCategories.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        rvCategories.adapter = categoryAdapter

        rvPopular = findViewById(R.id.rvPopular)

        val popularList = listOf(
            PopularProduct("Cheese Burger", 12.99, R.drawable.burger2),
            PopularProduct("Cheese Salad", 14.49, R.drawable.cheese_salad),
            PopularProduct("Pepperoni Pizza ", 16.19, R.drawable.pizza),
            PopularProduct("Vanilla Cake", 9.99, R.drawable.desserts)
        )

        popularAdapter = PopularAdapter(this, popularList)
        rvPopular.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        rvPopular.adapter = popularAdapter
    }
}
