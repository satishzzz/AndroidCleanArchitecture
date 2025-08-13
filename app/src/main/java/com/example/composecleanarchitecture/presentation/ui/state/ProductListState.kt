package com.example.composecleanarchitecture.presentation.ui.state

import androidx.paging.PagingData
import com.example.composecleanarchitecture.domain.model.Product
import kotlinx.coroutines.flow.Flow

data class ProductListState(
    val products: Flow<PagingData<Product>>? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val searchQuery: String = "",
    val selectedCategory: String? = null
) 