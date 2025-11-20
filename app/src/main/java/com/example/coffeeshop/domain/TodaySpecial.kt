package com.example.coffeeshop.domain

import java.io.Serializable

data class TodaySpecial(val title: String = "",
                        val description: String = "",
                        val picUrl : ArrayList<String> = ArrayList(),
                        val price : Double = 0.0,
                        val rating : Double = 0.0,
                        var numberInCart: Int = 0,
                        var extra : String = "") : Serializable
