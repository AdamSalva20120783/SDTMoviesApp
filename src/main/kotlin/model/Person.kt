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
    // 1888 for the first motion picture ever, current year +1 potentially for *upcoming* movies
    init {
        require(year in 1888..LocalDate.now().year + 1) { "Year out of range: $year" }
        require(month in 1..12) { "Month out of range: $month" }
        require(day in 1..daysInMonth(month, year)) { "Day out of range: $day" }
    }

    constructor(date: String) : this(date.split("-")[0].toInt(), date.split("-")[1].toInt(), date.split("-")[2].toInt())

    override fun toString(): String {
        return "$day-$month-$year"
    }

    // Is not actively used by anything AFAIK, but has to be included
    override fun compareTo(other: Date): Int = compareValuesBy(this, other, Date::year, Date::month, Date::day)

    override fun equals(other: Any?): Boolean {
        if (other !is Date) return false

        if (day != other.day) return false
        if (month != other.month) return false
        if (year != other.year) return false

        return true
    }

    override fun hashCode(): Int {
        var result = day
        result = 31 * result + month
        result = 31 * result + year
        return result
    }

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