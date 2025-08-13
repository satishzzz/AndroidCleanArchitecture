package com.example.composecleanarchitecture.data.remote

import com.example.composecleanarchitecture.data.model.ProductDto
import com.example.composecleanarchitecture.data.model.CategoryDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface FakeStoreApi {
    @GET("products")
    suspend fun getProducts(): List<ProductDto>
    
    @GET("products/{id}")
    suspend fun getProductById(@Path("id") id: Int): ProductDto
    
    @GET("products/categories")
    suspend fun getCategories(): List<String>
    
    @GET("products/category/{category}")
    suspend fun getProductsByCategory(@Path("category") category: String): List<ProductDto>
    
    @GET("products")
    suspend fun searchProducts(@Query("title") query: String): List<ProductDto>
} 