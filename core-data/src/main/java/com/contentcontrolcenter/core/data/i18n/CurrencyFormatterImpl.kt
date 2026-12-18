package com.contentcontrolcenter.core.data.i18n

import com.contentcontrolcenter.core.domain.i18n.CurrencyFormatter
import com.contentcontrolcenter.core.domain.model.AppCurrency
import java.text.NumberFormat
import java.util.Locale

class CurrencyFormatterImpl : CurrencyFormatter {

    override fun formatAmount(amount: Double, currency: AppCurrency, showSymbol: Boolean): String {
        val formatter = NumberFormat.getNumberInstance(Locale.US).apply {
            maximumFractionDigits = if (currency == AppCurrency.DOLLAR) 2 else 0
        }
        val formattedNumber = formatter.format(amount)
        if (!showSymbol) return formattedNumber

        return when (currency) {
            AppCurrency.RIAL -> "$formattedNumber ${currency.symbol}"
            AppCurrency.TOMAN -> "$formattedNumber ${currency.symbol}"
            AppCurrency.DOLLAR -> "${currency.symbol}$formattedNumber"
        }
    }

    override fun convertCurrency(amount: Double, from: AppCurrency, to: AppCurrency, exchangeRate: Double): Double {
        if (from == to) return amount
        // Example base conversions: 1 Toman = 10 Rials
        val amountInToman = when (from) {
            AppCurrency.TOMAN -> amount
            AppCurrency.RIAL -> amount / 10.0
            AppCurrency.DOLLAR -> amount * exchangeRate
        }
        return when (to) {
            AppCurrency.TOMAN -> amountInToman
            AppCurrency.RIAL -> amountInToman * 10.0
            AppCurrency.DOLLAR -> if (exchangeRate > 0) amountInToman / exchangeRate else amountInToman
        }
    }
}
