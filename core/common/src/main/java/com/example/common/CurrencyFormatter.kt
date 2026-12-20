package com.example.common

import java.text.NumberFormat
import java.util.Locale

object CurrencyFormatter {
    fun format(amount: Double): String {

        return NumberFormat
            .getCurrencyInstance(Locale("en", "IN"))
            .format(amount)

    }
}