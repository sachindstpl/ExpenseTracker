package com.example.expense.repository

import com.example.expense.model.Expense
import kotlinx.coroutines.flow.Flow

interface ExpenseRepository {

    fun getExpenses(): Flow<List<Expense>>

    suspend fun addExpense(expense: Expense)

}