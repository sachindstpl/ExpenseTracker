package com.example.data.datasource

import com.example.database.ExpenseDao
import com.example.database.ExpenseEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ExpenseLocalDataSource @Inject constructor(
    private val expenseDao: ExpenseDao
) {
    fun getExpenses(): Flow<List<ExpenseEntity>> {
        return expenseDao.getExpenses()
    }
    suspend fun saveExpense(expense: ExpenseEntity) {
        expenseDao.insertExpense(expense)
    }
}