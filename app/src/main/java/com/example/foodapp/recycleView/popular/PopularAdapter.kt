package com.example.foodapp.recycleView.popular

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.foodapp.ProductDetailActivity
import com.example.foodapp.R

class PopularAdapter(
    private val context: Context,
    private val products: List<PopularProduct>
) : RecyclerView.Adapter<PopularAdapter.PopularViewHolder>() {

    class PopularViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvProductName: TextView = itemView.findViewById(R.id.tvProductName)
        val tvPrice: TextView = itemView.findViewById(R.id.tvPrice)
        val ivProductImage: ImageView = itemView.findViewById(R.id.ivProductImage)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PopularViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.item_popular, parent, false)
        return PopularViewHolder(view)
    }

    override fun onBindViewHolder(holder: PopularViewHolder, position: Int) {
        val product = products[position]
        holder.tvProductName.text = product.productName
        holder.tvPrice.text = "$${product.price}"
        holder.ivProductImage.setImageResource(product.imageResId)

        holder.itemView.setOnClickListener {
            val intent = Intent(context, ProductDetailActivity::class.java).apply {
                putExtra("productName", product.productName)
                putExtra("productPrice", product.price)
                putExtra("productImage", product.imageResId)
            }
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = products.size
}