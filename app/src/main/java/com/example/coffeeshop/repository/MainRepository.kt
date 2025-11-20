package com.example.coffeeshop.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.coffeeshop.domain.CategoryModel
import com.example.coffeeshop.domain.ItemList
import com.example.coffeeshop.domain.Popular
import com.example.coffeeshop.domain.TodaySpecial
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.Query
import com.google.firebase.database.ValueEventListener

class MainRepository {
    private val database = FirebaseDatabase.getInstance();

    fun loadCategory() : LiveData<MutableList<CategoryModel>>{
        val listdata = MutableLiveData<MutableList<CategoryModel>>()
        val ref = database.getReference("Category")
        ref.addValueEventListener(object : ValueEventListener{
            override fun onDataChange(snapshot: DataSnapshot) {
                val list = mutableListOf<CategoryModel>()
                for (child in snapshot.children){
                    val item = child.getValue(CategoryModel::class.java)
                    item?.let { list.add(it) }
                }
                listdata.value = list
            }

            override fun onCancelled(error: DatabaseError) {
            }
        })
        return listdata
    }

    fun loadPopular() : LiveData<MutableList<Popular>>{
        val listdata = MutableLiveData<MutableList<Popular>>()
        val ref = database.getReference("Popular")
        ref.addValueEventListener(object : ValueEventListener{
            override fun onDataChange(snapshot: DataSnapshot) {
                val list = mutableListOf<Popular>()
                for (child in snapshot.children){
                    val item = child.getValue(Popular::class.java)
                    item?.let { list.add(it) }
                }
                listdata.value = list
            }

            override fun onCancelled(error: DatabaseError) {
            }
        })
        return listdata
    }

    fun loadSpecials() : LiveData<MutableList<Popular>>{
        val listdata = MutableLiveData<MutableList<Popular>>()
        val ref = database.getReference("Special")
        ref.addValueEventListener(object : ValueEventListener{
            override fun onDataChange(snapshot: DataSnapshot) {
                val list = mutableListOf<Popular>()
                for (child in snapshot.children){
                    val item = child.getValue(Popular::class.java)
                    item?.let { list.add(it) }
                }
                listdata.value = list
            }

            override fun onCancelled(error: DatabaseError) {
            }
        })
        return listdata
    }

    fun loadCategoryItems(id : String) : LiveData<MutableList<ItemList>>{
        val itemLiveData = MutableLiveData<MutableList<ItemList>>()
        val ref = database.getReference("Items")
        val query : Query = ref.orderByChild("categoryId").equalTo(id)
        query.addListenerForSingleValueEvent(object : ValueEventListener{
            override fun onDataChange(snapshot: DataSnapshot) {
                val list = mutableListOf<ItemList>()
                for (child in snapshot.children){
                    val item = child.getValue(ItemList::class.java)
                    item?.let { list.add(it) }
                }
                itemLiveData.value = list
            }

            override fun onCancelled(error: DatabaseError) {
                TODO("Not yet implemented")
            }

        })
        return itemLiveData
    }

    fun loadTodaySpecial() : LiveData<MutableList<TodaySpecial>>{
        val listdata = MutableLiveData<MutableList<TodaySpecial>>()
        val ref = database.getReference("Today")
        ref.addValueEventListener(object : ValueEventListener{
            override fun onDataChange(snapshot: DataSnapshot) {
                var todays = mutableListOf<TodaySpecial>()
                for (child in snapshot.children){
                    val item = child.getValue(TodaySpecial::class.java)
                    item?.let { todays.add(it) }
                }
                listdata.value = todays
            }

            override fun onCancelled(error: DatabaseError) {
            }
        })

        return listdata
    }
}