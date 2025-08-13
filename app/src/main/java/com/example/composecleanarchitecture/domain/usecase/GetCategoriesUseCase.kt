package com.example.composecleanarchitecture.domain.usecase

import com.example.composecleanarchitecture.domain.model.Category
import com.example.composecleanarchitecture.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetCategoriesUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    operator fun invoke(): Flow<List<Category>> {
        return repository.getCategories()
    }
} 