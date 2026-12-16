package com.example.dashboard

import com.example.common.CommonUtils

object DashboardMessage {

    fun getMessage(): String {
        return "Welcome to ${CommonUtils.getAppName()}"
    }
}