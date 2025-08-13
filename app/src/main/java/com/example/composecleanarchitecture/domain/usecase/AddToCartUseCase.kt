package com.example.composecleanarchitecture.domain.usecase

import com.example.composecleanarchitecture.domain.model.Product
import com.example.composecleanarchitecture.domain.repository.CartRepository
import javax.inject.Inject

class AddToCartUseCase @Inject constructor(
    private val repository: CartRepository
) {
    suspend operator fun invoke(product: Product, quantity: Int = 1) {
        repository.addToCart(product, quantity)
    }
} 