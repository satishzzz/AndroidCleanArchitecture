package com.example.composecleanarchitecture.data.model

import com.example.composecleanarchitecture.domain.model.Product
import com.google.gson.annotations.SerializedName

data class ProductDto(
    val id: Int,
    val title: String,
    val price: Double,
    val description: String,
    val category: String,
    val image: String,
    val rating: RatingDto
) {
    data class RatingDto(
        val rate: Double,
        val count: Int
    )
    
    fun toProduct(): Product {
        return Product(
            id = id,
            title = title,
            price = price,
            description = description,
            category = category,
            image = image,
            rating = Product.Rating(
                rate = rating.rate,
                count = rating.count
            )
        )
    }
} 