package com.example.coffeeshop.adapter

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.coffeeshop.ItemsListActivity
import com.example.coffeeshop.R
import com.example.coffeeshop.databinding.ViewholderCategoryBinding
import com.example.coffeeshop.domain.CategoryModel

class CategoryAdapter(val items: MutableList<CategoryModel>) :
    RecyclerView.Adapter<CategoryAdapter.ViewHolder>() {
        private lateinit var context: Context
        private var selectedPosition = -1
        private var lastSelectedPosition = -1

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryAdapter.ViewHolder {
            context = parent.context
            val binding = ViewholderCategoryBinding.inflate(LayoutInflater.from(context),parent,false)
            return ViewHolder(binding)
        }

        override fun onBindViewHolder(holder: CategoryAdapter.ViewHolder, @SuppressLint("RecyclerView") position: Int) {
            val  item = items[position]

            holder.binding.categoryTitle.text = item.title

            holder.binding.root.setOnClickListener{
                lastSelectedPosition = selectedPosition
                selectedPosition= position
                notifyItemChanged(lastSelectedPosition)
                notifyItemChanged(selectedPosition)

                Handler(Looper.getMainLooper()).postDelayed({
                    val intent = Intent(context,ItemsListActivity::class.java).apply {
                        putExtra("id",item.id.toString())
                        putExtra("title",item.title)
                    }

                    ContextCompat.startActivity(context,intent,null)

                },500)
            }

            if (selectedPosition == position){
                holder.binding.categoryTitle.setBackgroundResource(R.drawable.brown_bg)
            }
            else{
                holder.binding.categoryTitle.setBackgroundResource(R.drawable.darkbrown_bg)
            }


        }

        override fun getItemCount(): Int = items.size

        class ViewHolder(val binding : ViewholderCategoryBinding) : RecyclerView.ViewHolder(binding.root)
}