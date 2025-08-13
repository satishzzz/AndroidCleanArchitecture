package com.example.composecleanarchitecture.domain.repository

import com.example.composecleanarchitecture.domain.model.CartItem
import com.example.composecleanarchitecture.domain.model.Product
import kotlinx.coroutines.flow.Flow

interface CartRepository {
    suspend fun getCartItems(): Flow<List<CartItem>>
    suspend fun addToCart(product: Product, quantity: Int = 1)
    suspend fun removeFromCart(productId: Int)
    suspend fun updateQuantity(productId: Int, quantity: Int)
    suspend fun clearCart()
    suspend fun getCartTotal(): Flow<Double>
    suspend fun getCartItemCount(): Flow<Int>
}