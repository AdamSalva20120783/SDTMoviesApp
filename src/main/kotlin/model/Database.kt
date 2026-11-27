package ie.setu.model

import kotlinx.serialization.Serializable

@Serializable
data class Database(
    var movies: ArrayList<Movie> = arrayListOf(),
    var people: ArrayList<Person> = arrayListOf(),
    var assignments: ArrayList<MoviePerson> = arrayListOf(),
) {
    fun isEmpty(): Boolean {
        return movies.isEmpty() && people.isEmpty() && assignments.isEmpty()
    }
}