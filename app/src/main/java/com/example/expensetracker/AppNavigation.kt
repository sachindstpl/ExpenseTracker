package com.example.expensetracker

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

import androidx.navigation.compose.rememberNavController
import com.example.dashboard.DashboardScreen
import com.example.transactions.TransactionScreen

@Composable
fun AppNavigation(){
    val navController = rememberNavController()
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        NavHost(
            navController = navController,
            startDestination = "dashboard"
        ) {
            composable("dashboard") {
                DashboardScreen {
                    navController.navigate("transaction")
                }
            }
            composable("transaction") {
                TransactionScreen()
            }

        }
    }
}