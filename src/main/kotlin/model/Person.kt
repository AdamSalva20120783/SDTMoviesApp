package ie.setu.model

import kotlinx.serialization.Serializable
import java.time.LocalDate

@Serializable
data class Person(
    var id: Int,
    var firstName: String,
    var lastName: String,
    var birthDate: Date,
    var nationality: String
) {
    fun getFullName() = "$firstName $lastName"

    fun getAge(): Int {
        val today = LocalDate.now()
        val todayDate = Date(today.dayOfMonth, today.monthValue, today.year)
        val earlier = if (birthDate <= birthDate) birthDate else todayDate
        val later = if (birthDate <= todayDate) todayDate else birthDate

        var years = later.year - earlier.year

        // The last year isn't complete if the later date hasn't reached the earlier one's month/day yet
        if (later.month < earlier.month ||
            (later.month == earlier.month && later.day < earlier.day)
        ) {
            years--
        }
        return years
    }

    override fun toString(): String {
        return "ID: $id; Name: ${getFullName()}; Birth date: ${birthDate.day}-${birthDate.month} ${birthDate.year} (${getAge()}); Nationality: $nationality"
    }
}

@Serializable
class Date(
    val day: Int,
    val month: Int,
    val year: Int
) : Comparable<Date> {
    // TODO: Remove hard-coded values
    init {
        require(year in 1900..2027) { "Year out of range: $year" }
        require(month in 1..12) { "Month out of range: $month" }
        require(day in 1..31) { "Day out of range: $day" }
    }

    constructor(date: String) : this(date.split("-")[0].toInt(), date.split("-")[1].toInt(), date.split("-")[2].toInt())

    override fun toString(): String {
        return "$day-$month-$year"
    }

    override fun compareTo(other: Date): Int = compareValuesBy(this, other, Date::year, Date::month, Date::day)

    companion object {
        fun isLeapYear(year: Int) =
            (year % 4 == 0 && year % 100 != 0) || year % 400 == 0

        fun daysInMonth(month: Int, year: Int) = when (month) {
            2 -> if (isLeapYear(year)) 29 else 28
            4, 6, 9, 11 -> 30
            else -> 31
        }
    }
}