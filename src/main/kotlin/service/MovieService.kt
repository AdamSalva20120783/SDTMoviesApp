package ie.setu.service

import ie.setu.model.Database
import ie.setu.model.Movie

class MovieService {
    private var movies = arrayListOf<Movie>()
    private var lastId = 0
    fun getId() = lastId++

    /**
     * Adds a [Movie] to the [MovieService]
     *
     * Checks for duplicates (movies with the same title AND release year)
     * @param movie [Movie] object
     */
    fun addMovie(movie: Movie): Boolean {
        // Duplicate check
        if (movies.any { it.title == movie.title && it.year == movie.year }) {
            return false
        }

        //movie.id = getId()
        movies.add(movie)
        return true
    }

    /**
     * Returns a list of all movies stored in the [MovieService]
     * @return `List<Movie>`
     */
    fun getMovies(): ArrayList<Movie> = movies

    /**
     * Returns a single movie corresponding to the inputted [Int] id
     * @return `Movie` or `null` if none found
     */
    fun getMovieById(id: Int): Movie? = movies.find { it.id == id }

    /**
     * Deletes the movie with the corresponding ID
     * @param id [Integer] of the [Movie] to delete
     */
    fun deleteMovieById(id: Int): Boolean {
        return movies.removeIf { it.id == id }
    }

    /**
     * Updates the selected [Movie]
     *
     * *IMPORTANT*, ID of the input [Movie] must stay the same, otherwise no update will be made
     * @param updatedMovie the modified [Movie] object
     * @return `true` if the update was successful, and `false` if it wasn't
     */
    fun updateMovie(updatedMovie: Movie): Boolean {
        if (movies.isEmpty()) return false
        val index = movies.indexOfFirst { it.id == updatedMovie.id }

        if (index < 0) return false

        movies[index] = updatedMovie
        return true
    }

    /**
     * Returns a list of movies belonging to the *user-specified category*
     *
     * Filter is **not** case-sensitive
     * @param country  [String]
     * @return `List<Movie>`
     */
    fun getMoviesByCountry(country: String): List<Movie> =
        movies.filter { it.country.equals(country, ignoreCase = true) }

    /**
     * ***Irreversibly clears*** all movies in the [MovieService]
     *
     * Primarily for **testing**
     */
    fun clearMovies() {
        movies.clear()
    }

    /**
     * Sets the internal **movies** collection to the one in the inputted **database**, and adjusts [lastId] accordingly
     *
     * **Warning**: ***WILL remove any movies already present***
     *
     * Primarily to be used at *app initialization*
     *
     * @param sourceDatabase the [Database] object containing the *required [Movie] array*
     */
    fun set(sourceDatabase: Database) {
        if (sourceDatabase.movies.isEmpty()) return

        movies = sourceDatabase.movies

        lastId = movies.last().id + 1
    }
}