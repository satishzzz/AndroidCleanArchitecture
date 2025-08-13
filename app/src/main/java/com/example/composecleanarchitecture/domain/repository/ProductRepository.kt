package com.example.composecleanarchitecture.domain.repository

import androidx.paging.PagingData
import com.example.composecleanarchitecture.domain.model.Product
import com.example.composecleanarchitecture.domain.model.Category
import kotlinx.coroutines.flow.Flow

interface ProductRepository {
    fun getProducts(): Flow<PagingData<Product>>
    fun getProductsByCategory(category: String): Flow<PagingData<Product>>
    fun getProductById(id: Int): Flow<Product?>
    fun getCategories(): Flow<List<Category>>
    fun searchProducts(query: String): Flow<PagingData<Product>>
} 