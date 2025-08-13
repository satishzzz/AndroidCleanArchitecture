package com.example.composecleanarchitecture.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.composecleanarchitecture.data.paging.ProductPagingSource
import com.example.composecleanarchitecture.data.remote.FakeStoreApi
import com.example.composecleanarchitecture.domain.model.Product
import com.example.composecleanarchitecture.domain.model.Category
import com.example.composecleanarchitecture.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ProductRepositoryImpl @Inject constructor(
    private val api: FakeStoreApi
) : ProductRepository {

    override fun getProducts(): Flow<PagingData<Product>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                enablePlaceholders = false
            ),
            pagingSourceFactory = {
                ProductPagingSource(api)
            }
        ).flow
    }

    override fun getProductsByCategory(category: String): Flow<PagingData<Product>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                enablePlaceholders = false
            ),
            pagingSourceFactory = {
                ProductPagingSource(api, category = category)
            }
        ).flow
    }

    override fun getProductById(id: Int): Flow<Product?> {
        return kotlinx.coroutines.flow.flow {
            try {
                val product = api.getProductById(id).toProduct()
                emit(product)
            } catch (e: Exception) {
                emit(null)
            }
        }
    }

    override fun getCategories(): Flow<List<Category>> {
        return kotlinx.coroutines.flow.flow {
            try {
                val categoryNames = api.getCategories()
                val categories = categoryNames.mapIndexed { index, name ->
                    Category(
                        id = index + 1,
                        name = name,
                        image = "https://via.placeholder.com/150?text=${name.firstOrNull()?.uppercase()}"
                    )
                }
                emit(categories)
            } catch (e: Exception) {
                emit(emptyList())
            }
        }
    }

    override fun searchProducts(query: String): Flow<PagingData<Product>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                enablePlaceholders = false
            ),
            pagingSourceFactory = {
                ProductPagingSource(api, searchQuery = query)
            }
        ).flow
    }
} 