package com.example.dashboard

import com.example.common.CommonUtils
import com.example.common.CurrencyFormatter

object DashboardMessage {

    fun getMessage(): String {
        return "Welcome to ${CommonUtils.getAppName()}"
    }
    val formattedAmount = CurrencyFormatter.format(2500.0)
}