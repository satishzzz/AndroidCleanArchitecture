package com.example.composecleanarchitecture.domain.usecase

import com.example.composecleanarchitecture.domain.model.Product
import com.example.composecleanarchitecture.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetProductByIdUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    operator fun invoke(id: Int): Flow<Product?> {
        return repository.getProductById(id)
    }
} 