package com.example.coffeeshop.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.coffeeshop.databinding.ViewholderPopularBinding
import com.example.coffeeshop.domain.Popular

class PopularAdapter(val items: MutableList<Popular>):
    RecyclerView.Adapter<PopularAdapter.ViewHolder>() {
        private lateinit var binding: ViewholderPopularBinding
        private lateinit var context: Context

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PopularAdapter.ViewHolder {
        context = parent.context
        binding = ViewholderPopularBinding.inflate(LayoutInflater.from(context),parent,false)

        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PopularAdapter.ViewHolder, position: Int) {

        val item = items[position]
        holder.binding.titleTv.text = item.title
        holder.binding.extra.text = item.extra
        holder.binding.priceTxt.text = "K" + item.price.toString()
        Glide.with(context)
            .load(item.picUrl[0])
            .into(holder.binding.image)
    }

    fun updateData(newItems: List<Popular>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged() // This tells the RecyclerView to refresh itself
    }

    override fun getItemCount(): Int = items.size

    class ViewHolder(val binding: ViewholderPopularBinding) : RecyclerView.ViewHolder(binding.root)

}