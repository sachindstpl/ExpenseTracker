package com.example.expense.usecase

import com.example.expense.model.Expense
import com.example.expense.repository.ExpenseRepository

class AddExpenseUseCase(
    private val repository: ExpenseRepository
) {

    suspend operator fun invoke(expense: Expense) {
        repository.addExpense(expense)
    }

}