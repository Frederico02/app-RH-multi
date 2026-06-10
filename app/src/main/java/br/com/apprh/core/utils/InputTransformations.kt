package br.com.apprh.core.utils

import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation

class CpfVisualTransformation : VisualTransformation {
    override fun filter(text: AnnotatedString): TransformedText {
        val digits = text.text
        val formatted = buildString {
            digits.forEachIndexed { i, c ->
                append(c)
                when (i) {
                    2 -> if (digits.length > 3) append('.')
                    5 -> if (digits.length > 6) append('.')
                    8 -> if (digits.length > 9) append('-')
                }
            }
        }
        return TransformedText(
            AnnotatedString(formatted),
            object : OffsetMapping {
                override fun originalToTransformed(offset: Int): Int {
                    var r = offset
                    if (offset >= 3 && digits.length > 3) r++
                    if (offset >= 6 && digits.length > 6) r++
                    if (offset >= 9 && digits.length > 9) r++
                    return r.coerceAtMost(formatted.length)
                }
                override fun transformedToOriginal(offset: Int): Int {
                    var r = offset
                    if (digits.length > 3 && offset > 3) r--
                    if (digits.length > 6 && offset > 7) r--
                    if (digits.length > 9 && offset > 11) r--
                    return r.coerceIn(0, digits.length)
                }
            }
        )
    }
}

class DateVisualTransformation : VisualTransformation {
    override fun filter(text: AnnotatedString): TransformedText {
        val digits = text.text
        val formatted = buildString {
            digits.forEachIndexed { i, c ->
                append(c)
                when (i) {
                    1 -> if (digits.length > 2) append('/')
                    3 -> if (digits.length > 4) append('/')
                }
            }
        }
        return TransformedText(
            AnnotatedString(formatted),
            object : OffsetMapping {
                override fun originalToTransformed(offset: Int): Int {
                    var r = offset
                    if (offset >= 2 && digits.length > 2) r++
                    if (offset >= 4 && digits.length > 4) r++
                    return r.coerceAtMost(formatted.length)
                }
                override fun transformedToOriginal(offset: Int): Int {
                    var r = offset
                    if (digits.length > 2 && offset > 2) r--
                    if (digits.length > 4 && offset > 5) r--
                    return r.coerceIn(0, digits.length)
                }
            }
        )
    }
}
