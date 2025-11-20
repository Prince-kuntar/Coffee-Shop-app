package com.example.coffeeshop.domain

import android.icu.text.CaseMap.Title
import java.io.Serializable

data class CategoryModel(val title: String = "" , val id : Int = 0): Serializable
