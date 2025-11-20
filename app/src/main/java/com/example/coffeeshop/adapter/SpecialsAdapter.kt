package com.example.coffeeshop.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.coffeeshop.databinding.ViewholderSpecialBinding
import com.example.coffeeshop.domain.Popular

class SpecialsAdapter(val items: MutableList<Popular>) :
    RecyclerView.Adapter<SpecialsAdapter.ViewHolder>() {
        private lateinit var binding: ViewholderSpecialBinding
        private lateinit var context: Context

    class ViewHolder(val binding: ViewholderSpecialBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        context = parent.context
        binding = ViewholderSpecialBinding.inflate(LayoutInflater.from(context),parent,false)

        return ViewHolder(binding)
    }

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.binding.title.text = item.title
        holder.binding.priceTv.text= "MWK" + item.price
        holder.binding.ratingBar.rating = item.rating.toFloat()

        Glide.with(context)
            .load(item.picUrl[0])
            .into(holder.binding.image1)
    }
}