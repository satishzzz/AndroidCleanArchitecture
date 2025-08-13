package com.example.composecleanarchitecture.domain.usecase

import com.example.composecleanarchitecture.domain.model.CartItem
import com.example.composecleanarchitecture.domain.repository.CartRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetCartItemsUseCase @Inject constructor(
    private val repository: CartRepository
) {
    suspend operator fun invoke(): Flow<List<CartItem>> {
        return repository.getCartItems()
    }
} 