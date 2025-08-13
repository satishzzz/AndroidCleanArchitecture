package com.example.composecleanarchitecture.data.repository

import com.example.composecleanarchitecture.data.local.dao.CartDao
import com.example.composecleanarchitecture.data.local.entity.CartItemEntity
import com.example.composecleanarchitecture.domain.model.CartItem
import com.example.composecleanarchitecture.domain.model.Product
import com.example.composecleanarchitecture.domain.repository.CartRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class CartRepositoryImpl @Inject constructor(
    private val cartDao: CartDao
) : CartRepository {

    override suspend fun getCartItems(): Flow<List<CartItem>> {
        return cartDao.getAllCartItems().map { entities ->
            entities.map { entity ->
                CartItem(
                    product = Product(
                        id = entity.productId,
                        title = entity.title,
                        price = entity.price,
                        description = "", // Not stored in cart
                        category = "", // Not stored in cart
                        image = entity.image,
                        rating = Product.Rating(0.0, 0) // Not stored in cart
                    ),
                    quantity = entity.quantity
                )
            }
        }
    }

    override suspend fun addToCart(product: Product, quantity: Int) {
        val existingItem = cartDao.getCartItemById(product.id)
        val newQuantity = existingItem?.quantity?.plus(quantity) ?: quantity
        
        val cartItem = CartItemEntity(
            productId = product.id,
            title = product.title,
            price = product.price,
            image = product.image,
            quantity = newQuantity
        )
        
        cartDao.insertCartItem(cartItem)
    }

    override suspend fun removeFromCart(productId: Int) {
        cartDao.deleteCartItemById(productId)
    }

    override suspend fun updateQuantity(productId: Int, quantity: Int) {
        val existingItem = cartDao.getCartItemById(productId)
        existingItem?.let {
            val updatedItem = it.copy(quantity = quantity)
            cartDao.insertCartItem(updatedItem)
        }
    }

    override suspend fun clearCart() {
        cartDao.clearCart()
    }

    override suspend fun getCartTotal(): Flow<Double> {
        return cartDao.getCartTotal().map { it ?: 0.0 }
    }

    override suspend fun getCartItemCount(): Flow<Int> {
        return cartDao.getCartItemCount()
    }
} 