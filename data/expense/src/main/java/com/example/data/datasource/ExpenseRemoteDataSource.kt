package com.example.data.datasource

import com.example.expense.model.Expense

class ExpenseRemoteDataSource {

    suspend fun getExpenses(): List<Expense> {

        return listOf(

            Expense(
                id = 1,
                title = "Food",
                amount = 500.0,
                category = "Food",
                date = System.currentTimeMillis()
            ),

            Expense(
                id = 2,
                title = "Travel",
                amount = 200.0,
                category = "Travel",
                date = System.currentTimeMillis()
            )

        )
    }

}