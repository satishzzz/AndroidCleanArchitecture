package com.example.composecleanarchitecture.data.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.composecleanarchitecture.data.remote.FakeStoreApi
import com.example.composecleanarchitecture.domain.model.Product

class ProductPagingSource(
    private val api: FakeStoreApi,
    private val category: String? = null,
    private val searchQuery: String? = null
) : PagingSource<Int, Product>() {

    override fun getRefreshKey(state: PagingState<Int, Product>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            val anchorPage = state.closestPageToPosition(anchorPosition)
            anchorPage?.prevKey?.plus(1) ?: anchorPage?.nextKey?.minus(1)
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Product> {
        return try {
            val page = params.key ?: 1
            val pageSize = params.loadSize
            
            val products = when {
                category != null -> api.getProductsByCategory(category)
                searchQuery != null -> api.searchProducts(searchQuery)
                else -> api.getProducts()
            }
            
            // Since Fake Store API doesn't support pagination, we'll simulate it
            val startIndex = (page - 1) * pageSize
            val endIndex = minOf(startIndex + pageSize, products.size)
            val pagedProducts = if (startIndex < products.size) {
                products.subList(startIndex, endIndex).map { it.toProduct() }
            } else {
                emptyList()
            }
            
            val prevKey = if (page > 1) page - 1 else null
            val nextKey = if (endIndex < products.size) page + 1 else null
            
            LoadResult.Page(
                data = pagedProducts,
                prevKey = prevKey,
                nextKey = nextKey
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }
} 