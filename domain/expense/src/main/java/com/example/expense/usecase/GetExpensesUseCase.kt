package com.example.expense.usecase

import com.example.expense.model.Expense
import com.example.expense.repository.ExpenseRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetExpensesUseCase @Inject constructor(
    private val repository: ExpenseRepository
) {
    operator fun invoke(): Flow<List<Expense>> {
        val res =  repository.getExpenses()
        return res
    }
}