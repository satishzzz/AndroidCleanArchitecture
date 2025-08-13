package com.example.composecleanarchitecture.di

import com.example.composecleanarchitecture.data.repository.CartRepositoryImpl
import com.example.composecleanarchitecture.data.repository.ProductRepositoryImpl
import com.example.composecleanarchitecture.domain.repository.CartRepository
import com.example.composecleanarchitecture.domain.repository.ProductRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindProductRepository(
        productRepositoryImpl: ProductRepositoryImpl
    ): ProductRepository

    @Binds
    abstract fun bindCartRepository(
        cartRepositoryImpl: CartRepositoryImpl
    ): CartRepository
} 