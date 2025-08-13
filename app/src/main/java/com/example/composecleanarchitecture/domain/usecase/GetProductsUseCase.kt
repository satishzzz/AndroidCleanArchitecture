package com.example.composecleanarchitecture.domain.usecase

import androidx.paging.PagingData
import com.example.composecleanarchitecture.domain.model.Product
import com.example.composecleanarchitecture.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetProductsUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    operator fun invoke(): Flow<PagingData<Product>> {
        return repository.getProducts()
    }
} 