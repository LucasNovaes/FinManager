package com.example.finmanager.utils.format

import java.math.BigDecimal
import java.text.NumberFormat
import java.util.Locale

class MoneyFormat {
    companion object {
        fun formatAsCurrency(amount: BigDecimal, locale: Locale = Locale.getDefault()): String {
            val numberFormat = NumberFormat.getCurrencyInstance(locale)
            return numberFormat.format((amount))
        }
    }
}