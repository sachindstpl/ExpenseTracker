package com.example.data.repository

import com.example.data.datasource.ExpenseLocalDataSource
import com.example.data.mapper.toExpense
import com.example.data.mapper.toExpenseEntity
import com.example.expense.model.Expense
import com.example.expense.repository.ExpenseRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ExpenseRepositoryImpl @Inject constructor(
   // private val remoteDataSource: ExpenseRemoteDataSource,
    private val localDataSource: ExpenseLocalDataSource
) : ExpenseRepository {
    override fun getExpenses(): Flow<List<Expense>> =
       localDataSource.getExpenses()
          .map { entities ->
              entities.map {
                  it.toExpense()
              }
          }

    override suspend fun addExpense(expense: Expense) {
        localDataSource.saveExpense(expense.toExpenseEntity())
    }
}