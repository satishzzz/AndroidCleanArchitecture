package com.example.composecleanarchitecture.domain.usecase

import androidx.paging.PagingData
import com.example.composecleanarchitecture.domain.model.Product
import com.example.composecleanarchitecture.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetProductsByCategoryUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    operator fun invoke(category: String): Flow<PagingData<Product>> {
        return repository.getProductsByCategory(category)
    }
} 