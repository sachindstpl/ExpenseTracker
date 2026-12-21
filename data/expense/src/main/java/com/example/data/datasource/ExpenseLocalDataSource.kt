package com.example.data.datasource

import com.example.expense.model.Expense

class ExpenseLocalDataSource {
    private val expenses = mutableListOf<Expense>()

    fun getExpenses(): List<Expense> {
        return expenses.toList()
    }

    fun saveExpense(expense: Expense) {
        expenses.add(expense)
    }

}