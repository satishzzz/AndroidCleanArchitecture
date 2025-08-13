package com.example.composecleanarchitecture.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.composecleanarchitecture.domain.usecase.GetCartItemsUseCase
import com.example.composecleanarchitecture.presentation.ui.state.CartState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CartViewModel @Inject constructor(
    private val getCartItemsUseCase: GetCartItemsUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(CartState())
    val state: StateFlow<CartState> = _state

    init {
        loadCartItems()
    }

    private fun loadCartItems() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, error = null)
            
            try {
                getCartItemsUseCase().collect { cartItems ->
                    val totalPrice = cartItems.sumOf { it.totalPrice }
                    val itemCount = cartItems.sumOf { it.quantity }
                    
                    _state.value = _state.value.copy(
                        cartItems = cartItems,
                        totalPrice = totalPrice,
                        itemCount = itemCount,
                        isLoading = false
                    )
                }
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    isLoading = false,
                    error = e.message ?: "An error occurred"
                )
            }
        }
    }

    fun clearError() {
        _state.value = _state.value.copy(error = null)
    }
} 