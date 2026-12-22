package com.example.expensetracker

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.addexpense.presentation.AddExpenseScreen
import com.example.dashboard.DashboardScreen
import com.example.transactions.TransactionScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        NavHost(
            navController = navController,
            startDestination = "dashboard"
        ) {
            composable("dashboard") { backStackEntry ->
                val snackBarMessage by backStackEntry.savedStateHandle
                    .getStateFlow<String?>("snackbar_message", null)
                    .collectAsStateWithLifecycle()
                DashboardScreen(
                    snackbarMessage = snackBarMessage,
                    onSnackBarShown = {
                        backStackEntry.savedStateHandle["snackbar_message"] = null
                    },
                ) {
                    navController.navigate("addexpense")
                }
            }
            composable("transaction") {
                TransactionScreen()
            }

            composable("addexpense") {
                AddExpenseScreen(
                    onExpenseSaved = {
                        navController.previousBackStackEntry
                            ?.savedStateHandle
                            ?.set("snackbar_message", "Expense Added successfully")
                        navController.popBackStack()
                    }
                ) {
                    navController.navigateUp()
                }
            }

        }
    }
}