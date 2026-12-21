package com.example.data.repository

import com.example.data.datasource.ExpenseLocalDataSource
import com.example.data.datasource.ExpenseRemoteDataSource
import com.example.expense.model.Expense
import com.example.expense.repository.ExpenseRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class ExpenseRepositoryImpl(
    private val remoteDataSource: ExpenseRemoteDataSource,
    private val localDataSource: ExpenseLocalDataSource
) : ExpenseRepository {
    override fun getExpenses(): Flow<List<Expense>> = flow {
        val expenses = remoteDataSource.getExpenses()

        expenses.forEach {
            localDataSource.saveExpense(it)
        }

        emit(localDataSource.getExpenses())
    }

    override suspend fun addExpense(expense: Expense) {
        localDataSource.saveExpense(expense)
    }
}