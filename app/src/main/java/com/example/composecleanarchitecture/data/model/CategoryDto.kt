package com.example.composecleanarchitecture.data.model

import com.example.composecleanarchitecture.domain.model.Category

data class CategoryDto(
    val id: Int,
    val name: String,
    val image: String
) {
    fun toCategory(): Category {
        return Category(
            id = id,
            name = name,
            image = image
        )
    }
} 