package com.example.foodapp.recycleView.addOns

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.example.foodapp.R

class AddOnAdapter(private val items: List<Int>) :
    RecyclerView.Adapter<AddOnAdapter.AddOnViewHolder>() {

    inner class AddOnViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val image: ImageView = view.findViewById(R.id.ivaddProduct)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AddOnViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_ads, parent, false)
        return AddOnViewHolder(view)
    }

    override fun onBindViewHolder(holder: AddOnViewHolder, position: Int) {
        holder.image.setImageResource(items[position])
    }

    override fun getItemCount(): Int = items.size
}
