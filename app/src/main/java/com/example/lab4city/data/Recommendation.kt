package com.example.lab4city.data

import androidx.annotation.DrawableRes

data class Recommendation(
    val id: Int,
    val name: String,
    val description: String,
    @DrawableRes val imageRes: Int,
    val categoryId: String
)