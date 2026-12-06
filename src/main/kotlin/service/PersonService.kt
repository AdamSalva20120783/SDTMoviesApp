package ie.setu.service

import ie.setu.model.Database
import ie.setu.model.Person

class PersonService {
    private var people: ArrayList<Person> = arrayListOf()
    private var lastId = 0
    fun getId() = lastId++

    /**
     * Adds a [Person] to the [PersonService]
     *
     * Checks for duplicates (people with the same title AND release year)
     * @param person [Person] object
     */
    fun addPerson(person: Person): Boolean {
        // Duplicate check
        if (people.any { it.getFullName() == person.getFullName() && it.birthDate == person.birthDate }) {
            return false
        }

        people.add(person)
        return true
    }

    /**
     * Returns a list of all people stored in the [PersonService]
     * @return `List<Person>`
     */
    fun getPeople(): ArrayList<Person> = people

    /**
     * Returns a single person corresponding to the inputted [Int] id
     * @return `Person` or `null` if none found
     */
    fun getPersonById(id: Int): Person? = people.find { it.id == id }

    /**
     * Deletes the person with the corresponding ID
     * @param id [Integer] of the [Person] to delete
     */
    fun deletePersonById(id: Int): Boolean {
        return people.removeIf { it.id == id }
    }

    /**
     * Updates the selected [Person]
     *
     * *IMPORTANT*, ID of the input [Person] must stay the same, otherwise no update will be made
     * @param updatedPerson the modified [Person] object
     * @return `true` if the update was successful, and `false` if it wasn't
     */
    fun updatePerson(updatedPerson: Person): Boolean {
        if (people.isEmpty()) return false
        val index = people.indexOfFirst { it.id == updatedPerson.id }

        if (index < 0) return false

        people[index] = updatedPerson
        return true
    }

    /**
     * Returns a list of people belonging to the *user-specified category*
     *
     * Filter is **not** case-sensitive
     * @param nationality  [String]
     * @return `List<Person>`
     */
    fun getPeopleByNationality(nationality: String): List<Person> =
        people.filter { it.nationality.equals(nationality, ignoreCase = true) }

    /**
     * Irreversibly clears all people in the [PersonService]
     *
     * Primarily for **testing**
     */
    fun clearPeople() {
        people.clear()
    }

    /**
     * Sets the internal **people** collection to the one in the inputted **database**
     *
     * **Warning**: ***WILL remove any poeple already present***
     *
     * Primarily to be used at *app initialization*
     *
     * @param sourceDatabase the [Database] object containing the *required [Person] array*
     */
    fun set(sourceDatabase: Database) {
        if (sourceDatabase.people.isEmpty()) return

        people = sourceDatabase.people

        lastId = people.last().id + 1
    }
}