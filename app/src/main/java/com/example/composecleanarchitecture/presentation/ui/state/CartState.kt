package com.example.composecleanarchitecture.presentation.ui.state

import com.example.composecleanarchitecture.domain.model.CartItem

data class CartState(
    val cartItems: List<CartItem> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val totalPrice: Double = 0.0,
    val itemCount: Int = 0
) 