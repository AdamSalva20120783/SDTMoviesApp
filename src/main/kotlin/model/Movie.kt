package ie.setu.model

import kotlinx.serialization.Serializable
import java.time.LocalDate

/**
 * `Movie` class represents a single Movie
 *
 * @constructor Creates an instance of the [Movie]
 */
@Serializable
data class Movie(
    var id: Int,
    var title: String,
    var year: Int,
    var genres: ArrayList<String>,
    var country: String,
) {
    init {
        if (year !in YEAR_RANGE) {
            // fallback value in case an inputted year isn't in the valid range
            this.year = year.coerceIn(YEAR_RANGE)
        }
    }

    companion object {
        val YEAR_RANGE = 1888..LocalDate.now().year + 1

        fun create(
            id: Int,
            title: String,
            year: Int,
            genres: ArrayList<String>,
            country: String,
        ): Movie? = if (year in YEAR_RANGE) Movie(id, title, year, genres, country) else null
    }

    override fun toString(): String = "ID: $id; Title: $title; Release year: $year ; Country : $country; Genres: $genres"
}
