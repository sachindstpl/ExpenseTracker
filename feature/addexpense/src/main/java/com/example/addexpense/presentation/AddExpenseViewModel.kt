package com.example.addexpense.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.expense.model.Expense
import com.example.expense.usecase.AddExpenseUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

@HiltViewModel
class AddExpenseViewModel @Inject constructor(
    private val addExpenseUseCase: AddExpenseUseCase
) : ViewModel() {

    private val _events = Channel<AddExpenseEvent>()
    val event = _events.receiveAsFlow()
    fun addExpense(expense: Expense) {
        viewModelScope.launch {
            addExpenseUseCase(expense = expense)
            _events.send(AddExpenseEvent.ExpenseSaved)
        }
    }
}

// AddExpenseViewModel.kt
sealed interface AddExpenseEvent {
    data object ExpenseSaved : AddExpenseEvent
}