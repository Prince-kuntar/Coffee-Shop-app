package com.example.coffeeshop.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.example.coffeeshop.domain.CategoryModel
import com.example.coffeeshop.domain.ItemList
import com.example.coffeeshop.domain.Popular
import com.example.coffeeshop.domain.TodaySpecial
import com.example.coffeeshop.repository.MainRepository

class MainViewModel : ViewModel(){
    private val repository = MainRepository()

    fun loadCategory() : LiveData<MutableList<CategoryModel>>{
        return repository.loadCategory()
    }

    fun loadPopular() : LiveData<MutableList<Popular>>{
        return repository.loadPopular()
    }

    fun loadSpecials() : LiveData<MutableList<Popular>>{
        return repository.loadSpecials()
    }

    fun loadCategoryItems( id : String) : LiveData<MutableList<ItemList>>{
        return repository.loadCategoryItems(id)
    }

    fun loadTodaySpecial() : LiveData<MutableList<TodaySpecial>>{
        return repository.loadTodaySpecial()
    }
}