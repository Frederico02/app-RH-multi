package br.com.apprh.core.utils

import java.text.NumberFormat
import java.util.Locale

fun Int.formatCount(): String = when {
    this >= 1_000_000 -> "${this / 1_000_000}M"
    this >= 1_000 -> "${this / 1_000}K"
    else -> toString()
}

fun Double.toCurrency(): String =
    NumberFormat.getCurrencyInstance(Locale("pt", "BR")).format(this)

fun Double.toPercent(): String = "${(this * 100).toInt()}%"

fun String.initials(): String {
    val parts = trim().split(" ").filter { it.isNotBlank() }
    return when {
        parts.isEmpty() -> ""
        parts.size == 1 -> parts[0].take(2).uppercase()
        else -> "${parts.first()[0]}${parts.last()[0]}".uppercase()
    }
}

fun String.maskCpf(): String {
    val digits = filter { it.isDigit() }
    return if (digits.length == 11) {
        "***.***.${digits.substring(6, 9)}-**"
    } else this
}
