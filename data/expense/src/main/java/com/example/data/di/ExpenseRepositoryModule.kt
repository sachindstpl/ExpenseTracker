package com.example.data.di

import com.example.data.repository.ExpenseRepositoryImpl
import com.example.expense.repository.ExpenseRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class ExpenseRepositoryModule {

    @Binds
    @Singleton
    abstract fun bindRepositoryToImpl(
        expenseRepositoryImpl: ExpenseRepositoryImpl
    ): ExpenseRepository
}