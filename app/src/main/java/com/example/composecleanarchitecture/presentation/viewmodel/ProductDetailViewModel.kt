package com.example.composecleanarchitecture.presentation.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.composecleanarchitecture.domain.usecase.GetProductByIdUseCase
import com.example.composecleanarchitecture.domain.usecase.AddToCartUseCase
import com.example.composecleanarchitecture.presentation.ui.state.ProductDetailState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductDetailViewModel @Inject constructor(
    private val getProductByIdUseCase: GetProductByIdUseCase,
    private val addToCartUseCase: AddToCartUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _state = MutableStateFlow(ProductDetailState())
    val state: StateFlow<ProductDetailState> = _state

    init {
        val productId = savedStateHandle.get<String>("productId")?.toIntOrNull()
        productId?.let { loadProduct(it) }
    }

    private fun loadProduct(productId: Int) {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, error = null)
            
            try {
                getProductByIdUseCase(productId).collect { product ->
                    _state.value = _state.value.copy(
                        product = product,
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

    fun addToCart(quantity: Int = 1) {
        val product = _state.value.product ?: return
        
        viewModelScope.launch {
            try {
                addToCartUseCase(product, quantity)
                _state.value = _state.value.copy(
                    isInCart = true,
                    cartQuantity = _state.value.cartQuantity + quantity
                )
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    error = e.message ?: "Failed to add to cart"
                )
            }
        }
    }

    fun clearError() {
        _state.value = _state.value.copy(error = null)
    }
} 