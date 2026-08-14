package com.example.miboletaapp.utils

import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

object LessonDateProvider {

    private val lessonDates = mapOf(
        // Clase 1
        "cmqbs9525000004l7imjusv6t" to LocalDate.of(2026, 5, 20),

        // Clase 2
        "cmqbsof8y000404l8cdzf5sq8" to LocalDate.of(2026, 5, 27),

        // Clase 3
        "cmqr52nmz000004l2oine66sz" to LocalDate.of(2026, 6, 24),

        // Primer Parcial
        "cmqbuk8ta000004l71dtc418k" to LocalDate.of(2026, 6, 17)
    )

    private val formatter = DateTimeFormatter.ofPattern(
        "EEEE, d 'de' MMMM 'de' yyyy",
        Locale("es", "ES")
    )

    fun getDate(lessonId: String?): LocalDate? {
        return lessonId?.let { lessonDates[it] }
    }

    fun getFormattedDate(lessonId: String?): String? {
        return getDate(lessonId)
            ?.format(formatter)
            ?.replaceFirstChar {
                if (it.isLowerCase()) {
                    it.titlecase(Locale("es", "ES"))
                } else {
                    it.toString()
                }
            }
    }
}
