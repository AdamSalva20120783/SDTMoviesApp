package ie.setu.model

import java.time.LocalDate
import java.time.temporal.ChronoUnit

class Person(
    var id: Int,
    var firstName: String,
    var lastName: String,
    var birthDate: LocalDate,
    var nationality: String
) {
    fun getFullName() = "$firstName $lastName"

    fun getAge(): Int {
        return ChronoUnit.YEARS.between(birthDate, LocalDate.now()).toInt()
    }

    override fun toString(): String {
        return "ID: $id; Name: ${getFullName()}; Birth date: ${birthDate.dayOfMonth}-${birthDate.month} ${birthDate.year} (${getAge()}); Nationality: $nationality"
    }
}