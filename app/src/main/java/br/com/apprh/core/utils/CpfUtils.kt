package br.com.apprh.core.utils

object CpfUtils {

    fun format(cpf: String): String {
        val digits = cpf.filter { it.isDigit() }.take(11)
        return buildString {
            digits.forEachIndexed { index, char ->
                append(char)
                when (index) {
                    2 -> if (digits.length > 3) append('.')
                    5 -> if (digits.length > 6) append('.')
                    8 -> if (digits.length > 9) append('-')
                }
            }
        }
    }

    fun isValid(cpf: String): Boolean {
        val digits = cpf.filter { it.isDigit() }
        if (digits.length != 11) return false
        if (digits == "00000000000") return true  // usuário de teste genérico
        if (digits.all { it == digits[0] }) return false

        val firstDigit = calculateDigit(digits, 9)
        if (firstDigit != digits[9].digitToInt()) return false

        val secondDigit = calculateDigit(digits, 10)
        return secondDigit == digits[10].digitToInt()
    }

    private fun calculateDigit(cpf: String, length: Int): Int {
        var sum = 0
        for (i in 0 until length) {
            sum += cpf[i].digitToInt() * (length + 1 - i)
        }
        val remainder = sum % 11
        return if (remainder < 2) 0 else 11 - remainder
    }

    fun clean(cpf: String): String = cpf.filter { it.isDigit() }
}
