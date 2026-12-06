package ie.setu.service

import ie.setu.model.*

class AssignmentsService {
    private var assignments = arrayListOf<MoviePerson>()

    /**
     * Links a [Movie] to a [Person] by creating a [MoviePerson] object and adding it to the [AssignmentsService]
     *
     * Checks for duplicates
     * @param assignment [Person] object
     */
    fun addAssignment(assignment: MoviePerson): Boolean {
        // Duplicate check, will allow the same person being assigned to the same movie more than once, but only with a different role
        if (assignments.any { it.movieId == assignment.movieId && it.personId == assignment.personId && it.role == assignment.role }) {
            return false
        }

        assignments.add(assignment)
        return true
    }

    /**
     * Removes a bind between [Movie] and a [Person] by removing the appropriate [MoviePerson] object
     * @param movieId [Int] ID of the *movie*
     * @param personId [Int] ID of the *person*
     * @param personRole [PersonRole]
     * @return [Boolean] `True` if the operation was successful, `False` if it wasn't
     */
    fun removeAssignment(
        movieId: Int,
        personId: Int,
        personRole: PersonRole,
    ): Boolean {
        if (!assignments.any { it.movieId == movieId && it.personId == personId && it.role == personRole }) {
            return false
        }
        val elementsToRemove =
            assignments.filter { it.movieId == movieId && it.personId == personId && it.role == personRole }
        assignments.removeAll(elementsToRemove.toSet())
        return true
    }

    fun getAllAssignments() = assignments

    fun getAssignmentsByMovieId(movieId: Int): List<MoviePerson> = assignments.filter { it.movieId == movieId }

    fun set(currentDatabase: Database) {
        assignments = currentDatabase.assignments
    }
}
