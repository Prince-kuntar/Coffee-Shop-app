package com.example.coffeeshop.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.coffeeshop.databinding.ViewholderItemlistBinding
import com.example.coffeeshop.domain.ItemList

class ItemListAdapter(var lists: MutableList<ItemList>) :
    RecyclerView.Adapter<ItemListAdapter.ViewHolder>() {

        private lateinit var binding: ViewholderItemlistBinding
        private lateinit var context: Context

    class ViewHolder (val binding: ViewholderItemlistBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemListAdapter.ViewHolder {
        context = parent.context
        binding = ViewholderItemlistBinding.inflate(LayoutInflater.from(context),parent,false)

        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ItemListAdapter.ViewHolder, position: Int) {
        val item = lists[position]
        holder.binding.titleTvItem.text = item.title
        holder.binding.extraItem.text = item.extra
        holder.binding.priceTxtItem.text = "K" + item.price.toString()
        Glide.with(context)
            .load(item.picUrl[0])
            .into(holder.binding.imageItem)
    }

    fun updateData(newItems: MutableList<ItemList>) {
        lists.clear()
        lists.addAll(newItems)
        notifyDataSetChanged() // This tells the RecyclerView to refresh itself
    }

    override fun getItemCount(): Int = lists.size
}