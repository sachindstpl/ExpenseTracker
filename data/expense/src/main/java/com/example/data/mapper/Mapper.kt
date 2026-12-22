package com.example.data.mapper

import com.example.database.ExpenseEntity
import com.example.expense.model.Expense

fun ExpenseEntity.toExpense(): Expense {
    return Expense(
        id = this.id,
        title = this.title,
        amount = this.amount,
        category = this.category,
        date = this.date
    )
}
fun Expense.toExpenseEntity(): ExpenseEntity {
    return ExpenseEntity(
        id = this.id,
        title = this.title,
        amount = this.amount,
        category = this.category,
        date = this.date
    )
}
