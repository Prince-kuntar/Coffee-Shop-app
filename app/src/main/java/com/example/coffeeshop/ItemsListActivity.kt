package com.example.coffeeshop

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.GridLayoutManager
import com.example.coffeeshop.adapter.ItemListAdapter
import com.example.coffeeshop.databinding.ActivityItemsListBinding
import com.example.coffeeshop.viewModel.MainViewModel

class ItemsListActivity : AppCompatActivity() {
    private lateinit var binding:ActivityItemsListBinding
    private val viewModel = MainViewModel()
    private var id: String = ""
    private var title: String = ""
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityItemsListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        getBundle()

        initList()
    }

    private fun initList() {
        val adapter = ItemListAdapter(ArrayList()) // Create an empty adapter

        // 2. Set up the RecyclerView's structure. This only needs to be done once.
        binding.recycler.layoutManager = GridLayoutManager(this, 2)
        binding.recycler.adapter = adapter // Assign the empty adapter

        // 3. Show the progress bar while we wait for data.
        binding.progressBar.visibility = View.VISIBLE

        viewModel.loadCategoryItems(id).observe(this, Observer { lists ->
            // This block will execute when the data is ready.

            binding.progressBar.visibility = View.GONE

            adapter.updateData(lists)
        })

        binding.backBtn.setOnClickListener {
            finish()
        }
    }

    private fun getBundle(){

        id = intent.getStringExtra("id") ?: ""
        title = intent.getStringExtra("title") ?: ""

        binding.categoryName.text = title
    }
}