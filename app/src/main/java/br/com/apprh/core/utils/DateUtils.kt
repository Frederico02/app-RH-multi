package br.com.apprh.core.utils

import java.time.LocalDate
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit

object DateUtils {

    private val displayFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")
    private val apiFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")

    fun formatBirthDate(input: String): String {
        val digits = input.filter { it.isDigit() }.take(8)
        return buildString {
            digits.forEachIndexed { index, char ->
                append(char)
                when (index) {
                    1 -> if (digits.length > 2) append('/')
                    3 -> if (digits.length > 4) append('/')
                }
            }
        }
    }

    fun isValidDate(date: String): Boolean {
        val digits = date.filter { it.isDigit() }
        if (digits.length != 8) return false
        return try {
            val day = digits.substring(0, 2).toInt()
            val month = digits.substring(2, 4).toInt()
            val year = digits.substring(4, 8).toInt()
            LocalDate.of(year, month, day)
            true
        } catch (e: Exception) {
            false
        }
    }

    fun displayDateToApi(displayDate: String): String {
        val digits = displayDate.filter { it.isDigit() }
        if (digits.length != 8) return displayDate
        return "${digits.substring(4, 8)}-${digits.substring(2, 4)}-${digits.substring(0, 2)}"
    }

    fun timeAgo(dateTime: LocalDateTime): String {
        val now = LocalDateTime.now()
        val minutes = ChronoUnit.MINUTES.between(dateTime, now)
        val hours = ChronoUnit.HOURS.between(dateTime, now)
        val days = ChronoUnit.DAYS.between(dateTime, now)

        return when {
            minutes < 1 -> "Agora"
            minutes < 60 -> "${minutes}min atrás"
            hours < 24 -> "${hours}h atrás"
            days == 1L -> "Ontem"
            days < 7 -> "${days} dias atrás"
            else -> dateTime.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
        }
    }

    fun yearsAndMonths(startDate: LocalDate): String {
        val now = LocalDate.now()
        val years = ChronoUnit.YEARS.between(startDate, now)
        val months = ChronoUnit.MONTHS.between(startDate.plusYears(years), now)
        return when {
            years == 0L && months == 0L -> "Menos de 1 mês"
            years == 0L -> "$months ${if (months == 1L) "mês" else "meses"}"
            months == 0L -> "$years ${if (years == 1L) "ano" else "anos"}"
            else -> "$years ${if (years == 1L) "ano" else "anos"} e $months ${if (months == 1L) "mês" else "meses"}"
        }
    }
}
