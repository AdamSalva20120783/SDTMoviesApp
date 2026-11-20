package ie.setu.model

import java.time.LocalDate
import java.time.temporal.ChronoUnit

class Person(
    val firstName: String,
    val lastName: String,
    val birthDate: LocalDate,
    val nationality: String
) {
    fun getFullName() = "$firstName $lastName"

    fun getAge(): Int {
        return ChronoUnit.YEARS.between(birthDate, LocalDate.now()).toInt()
    }
}