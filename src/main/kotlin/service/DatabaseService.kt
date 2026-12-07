package ie.setu.service

import ie.setu.model.Database
import ie.setu.model.Movie
import ie.setu.model.MoviePerson
import ie.setu.model.Person
import ie.setu.persistence.Serializer
import kotlinx.serialization.SerializationException

class DatabaseService(
    private var database: Database = Database(),
    private val serializer: Serializer = Serializer(),
) {
    /**
     * Loads the data from the three other separate services into this instance
     * @param movies
     * @param people
     * @param assignments
     */
    fun update(
        movies: ArrayList<Movie>,
        people: ArrayList<Person>,
        assignments: ArrayList<MoviePerson>,
    ) {
        database = Database(movies, people, assignments)
    }

    /**
     * Writes the data into the JSON file
     *
     * Running it when the file is not empty **WILL OVERWRITE** any data already there
     * @return [Boolean] `true` if the write operation was successful, `false` if it wasn't
     */
    fun write(): Boolean {
        if (!database.isEmpty()) {
            try {
                serializer.write(database)
                return true
            } catch (e: SerializationException) {
                print("ERROR!: ${e.message} ${e.stackTraceToString()}")
                return false
            }
        }
        return false
    }

    /**
     * Reads data from the default JSON file, and saves it in the internal [database] collection
     *
     * @return [String] The message stating how many records were loaded
     *
     * *to be changed*
     */
    fun read(): String {
        database = serializer.read()
        if (database.isEmpty()) {
            return "No saved data found"
        }
        return "Loaded ${database.movies.size} movies, ${database.people.size} people and ${database.assignments.size} assignments"
    }

    fun getDatabase(): Database = database
}
