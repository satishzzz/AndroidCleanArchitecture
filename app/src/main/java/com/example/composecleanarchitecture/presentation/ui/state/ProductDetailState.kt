package com.example.composecleanarchitecture.presentation.ui.state

import com.example.composecleanarchitecture.domain.model.Product

data class ProductDetailState(
    val product: Product? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val isInCart: Boolean = false,
    val cartQuantity: Int = 0
) 