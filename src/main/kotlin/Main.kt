package ie.setu

import ie.setu.model.*
import ie.setu.service.AssignmentsService
import ie.setu.service.DatabaseService
import ie.setu.service.MovieService
import ie.setu.service.PersonService
import ie.setu.utils.*

val movieService: MovieService = MovieService()
val personService: PersonService = PersonService()
val assignmentsService: AssignmentsService = AssignmentsService()

val databaseService: DatabaseService = DatabaseService()

fun main() {
    print(databaseService.read())

    initialize()

    runMainMenu()
}

fun onExit() {
    manualSave()
}

// Menus
fun runMainMenu() {
    var input: Int = -1

    while (input != 0) {
        input = mainMenu()
        when (input) {
            1 -> addMovie()
            2 -> listMovies()
            3 -> updateMovie()
            4 -> deleteMovie()
            5 -> getMovieById()
            6 -> listMoviesByCountry()
            7 -> runPersonMenu()
            8 -> runAssignmentMenu()
            9 -> runDatabaseMenu()
            else -> println("Invalid choice!")
        }
    }

    onExit()
}

fun runPersonMenu() {
    var input: Int = -1

    while (input != 0) {
        input = personMenu()
        when (input) {
            1 -> addPerson()
            2 -> listPeople()
            3 -> updatePerson()
            4 -> deletePerson()
            5 -> getPersonById()
            6 -> listPeopleByNationality()
            else -> println("Invalid choice!")
        }
    }
}


fun runAssignmentMenu() {
    var input: Int = -1

    while (input != 0) {
        input = assignmentsMenu()
        when (input) {
            1 -> addAssignment()
            2 -> listAssignments()
            3 -> deleteAssignment()
            else -> println("Invalid choice!")
        }
    }
}

fun runDatabaseMenu() {
    var input: Int = -1

    while (input != 0) {
        input = databaseMenu()
        when (input) {
            1 -> manualSave()
            2 -> manualLoad()
            3 -> getDbDetails()
            else -> println("Invalid choice!")
        }
    }
}

fun mainMenu(): Int {
    print(
        """ 
         ----------------------------------------
         MOVIE APP - Main Menu
         ----------------------------------------
         1) Add a movie
         2) List all movies
         3) Update a movie
         4) Delete a movie
         5) Get a movie by it's ID
         6) List all movies by release country
         ----------------------------------------
         7) Enter person menu
         8) Enter assignment menu
         9) Enter database menu
         ----------------------------------------
         0) Exit
         ----------------------------------------
         > """.trimMargin(">")
    )
    return readNextInteger("Input")
}

fun personMenu(): Int {
    print(
        """ 
         ----------------------------------------
         MOVIE APP - Person Menu
         ----------------------------------------
         1) Add a person
         2) List all people
         3) Update a person
         4) Delete a person
         5) Get a person by his/her ID
         6) List all people by nationality
         ----------------------------------------
         0) Back to main menu
         ----------------------------------------
         > """.trimMargin(">")
    )
    return readNextInteger("Input")
}

fun assignmentsMenu(): Int {
    print(
        """ 
         ----------------------------------------
         MOVIE APP - Assignment Menu
         ----------------------------------------
         1) Add assignment
         2) List all assignments
         3) Delete an assignment
         ----------------------------------------
         0) Back to main menu
         ----------------------------------------
         > """.trimMargin(">")
    )
    return readNextInteger("Input")
}

fun databaseMenu(): Int {
    print(
        """ 
         ----------------------------------------
         MOVIE APP - Database menu
         ----------------------------------------
         1) Manual save
         2) Manual load
         3) Database details
         ----------------------------------------
         0) Back to main menu
         ----------------------------------------
         > """.trimMargin(">")
    )
    return readNextInteger("Input")
}

// Movie functions
fun addMovie() {
    val title: String = readNextString("Enter title", canExit = true, requireConfirmation = true)
    val year: Int = readNextInteger("Enter year of release", canExit = true, requireConfirmation = true)
    val genres: ArrayList<String> = ArrayList() // TODO: finish
    val country: String = readNextString("Enter country of origin", canExit = true, requireConfirmation = true)

    val newMovie = Movie(movieService.getId(), title, year, genres, country)

    if (movieService.addMovie(newMovie)) {
        println("Successfully added movie: ${newMovie.title}")
    } else println("Movie ${newMovie.title}-${newMovie.year} already exists, nothing has been added")
}

fun listMovies() {
    val movies = movieService.getMovies()

    if (movies.isEmpty()) {
        println("No movies found")
        return
    }

    println("Found ${movies.size} movies. Listing:")
    for (movie in movies) {
        println(movie)
    }
}

fun updateMovie() {
    val idToUpdate: Int =
        readNextInteger("Enter id of the movie to update", canExit = false, requireConfirmation = true)

    if (movieService.getMovieById(idToUpdate) == null) {
        println("No movie with id $idToUpdate found")
        return
    }

    val title: String = readNextString("Enter new title", canExit = false, requireConfirmation = true)
    val year: Int = readNextInteger("Enter new year of release", canExit = false, requireConfirmation = true)
    val genres: ArrayList<String> = ArrayList() // TODO: finish
    val country: String = readNextString("Enter new country of origin", canExit = false, requireConfirmation = true)

    val updatedMovie = Movie(idToUpdate, title, year, genres, country)

    if (movieService.updateMovie(updatedMovie)) {
        println("Movie $idToUpdate updated successfully")
    } else {
        println("Issue while updating movie $idToUpdate")
    }
}

fun deleteMovie() {
    val idToDelete = readNextInteger("Enter id of the movie to delete", canExit = false, requireConfirmation = false)

    val movieToDelete: Movie? = movieService.getMovieById(idToDelete)
    if (movieToDelete == null) {
        println("No movie with id $idToDelete found")
        return
    } else {
        println("Are you sure you want to delete movie ${movieToDelete.title}-${movieToDelete.year}")

        if (!readYesOrNo("Y/N")) {
            return
        }
    }

    if (movieService.deleteMovieById(idToDelete)) {
        println("Movie $idToDelete deleted successfully")
    } else {
        println("Issue while deleting movie $idToDelete, nothing has been removed")
    }
}

fun getMovieById() {
    val id = readNextInteger("Enter movie ID", canExit = true, requireConfirmation = false)

    val foundMovie: Movie? = movieService.getMovieById(id)
    if (foundMovie == null) {
        println("No movie with id $id found")
        return
    } else {
        println(foundMovie.toString())
    }
}

fun listMoviesByCountry() {
    val selectedCountry: String =
        readNextString("Enter country of origin", canExit = false, requireConfirmation = false)
    val movies = movieService.getMoviesByCountry(selectedCountry)

    if (movies.isEmpty()) {
        println("No movies released in $selectedCountry found")
        return
    }

    println("Found ${movies.size} movies released in $selectedCountry. Listing:")
    for (movie in movies) {
        println(movie)
    }
}

// People functions
fun addPerson() {
    val firstName: String = readNextString("Enter first name", canExit = false, requireConfirmation = true)
    val lastName: String = readNextString("Enter last name", canExit = false, requireConfirmation = true)
    val birthDate: Date = readNextDate(requireConfirmation = true)
    val nationality: String = readNextString("Enter nationality", canExit = false, requireConfirmation = true)

    val newPerson = Person(personService.getId(), firstName, lastName, birthDate, nationality)

    if (personService.addPerson(newPerson)) {
        println("Successfully added person: ${newPerson.getFullName()}")
    } else println("Person ${newPerson.getFullName()}-${newPerson.birthDate} already exists, nothing has been added")
}

fun listPeople() {
    val people = personService.getPeople()

    if (people.isEmpty()) {
        println("No people found")
        return
    }

    println("Found ${people.size} people. Listing:")
    for (person in people) {
        println(person)
    }
}

fun updatePerson() {
    val idToUpdate: Int =
        readNextInteger("Enter id of the person to update", canExit = false, requireConfirmation = true)

    if (personService.getPersonById(idToUpdate) == null) {
        println("No movie with id $idToUpdate found")
        return
    }

    val firstName: String = readNextString("Enter first name", canExit = false, requireConfirmation = true)
    val lastName: String = readNextString("Enter last name", canExit = false, requireConfirmation = true)
    val birthDate: Date = readNextDate(requireConfirmation = true)
    val nationality: String = readNextString("Enter nationality", canExit = false, requireConfirmation = true)

    val updatedPerson = Person(idToUpdate, firstName, lastName, birthDate, nationality)

    if (personService.updatePerson(updatedPerson)) {
        println("Person $idToUpdate updated successfully")
    } else {
        println("Issue while updating person $idToUpdate")
    }
}

fun deletePerson() {
    val idToDelete = readNextInteger("Enter id of the person to delete", canExit = false, requireConfirmation = false)

    val personToDelete: Person? = personService.getPersonById(idToDelete)
    if (personToDelete == null) {
        println("No person with id $idToDelete found")
        return
    } else {
        println("Are you sure you want to delete movie ${personToDelete.getFullName()}-${personToDelete.birthDate}")

        if (!readYesOrNo("Y/N")) {
            return
        }
    }

    if (personService.deletePersonById(idToDelete)) {
        println("Person $idToDelete deleted successfully")
    } else {
        println("Issue while deleting person $idToDelete, nothing has been removed")
    }
}

fun getPersonById() {
    val searchId = readNextInteger("Enter person id", canExit = false, requireConfirmation = false)

    val foundPerson: Person? = personService.getPersonById(searchId)
    if (foundPerson == null) {
        println("No person with id $searchId found")
        return
    } else {
        println(foundPerson.toString())
    }
}

fun listPeopleByNationality() {
    val selectedCountry: String = readNextString("Enter nationality", canExit = false, requireConfirmation = true)
    val foundPeople = personService.getPeopleByNationality(selectedCountry)

    if (foundPeople.isEmpty()) {
        println("No people from $selectedCountry found")
        return
    }

    println("Found ${foundPeople.size} people from $selectedCountry. Listing:")
    for (person in foundPeople) {
        println(person)
    }
}

// Assignments
fun addAssignment() {
    if (movieService.getMovies().isEmpty() || personService.getPeople().isEmpty()) {
        println("Either no movies, or no people found, unable to create an assignment!")
        return
    }

    var movieId: Int
    while (true) {
        movieId = readNextInteger("Enter movie id", requireConfirmation = true)
        if (movieService.getMovieById(movieId) == null) {
            println("No movie with id $movieId found!")
            continue
        }
        break
    }

    var personId: Int
    while (true) {
        personId = readNextInteger("Enter person id", requireConfirmation = true)
        if (personService.getPersonById(personId) == null) {
            println("No person with id $personId found!")
            continue
        }
        break
    }

    val personRole: PersonRole = readNextPersonRole("Enter person role", requireConfirmation = true)
    val roleName: String = readNextString("Enter person role name (optional)", requireConfirmation = true)

    val newAssignment: MoviePerson = MoviePerson(movieId, personId, personRole, roleName)

    if (assignmentsService.addAssignment(newAssignment)) {
        println("Successfully added assignment ${newAssignment.roleName}")
    } else println("Assignment $newAssignment already exists, nothing has been added")
}

fun listAssignments() {
    val assignments = assignmentsService.getAllAssignments()

    if (assignments.isEmpty()) {
        println("No assignments found")
        return
    }

    println("Found ${assignments.size} assignments. Listing:")
    for (assignment in assignments) {
        println(assignment)
    }
}

fun deleteAssignment() {
    val movieId = readNextInteger("Enter id of the movie", requireConfirmation = true)
    val personId = readNextInteger("Enter id of the person", requireConfirmation = true)
    val role = readNextPersonRole("Enter person role", requireConfirmation = true)

    if (assignmentsService.getAllAssignments()
            .firstOrNull { it.movieId == movieId && it.personId == personId && it.role == role } == null
    ) {
        println("No assignment of person $personId to movie $movieId with role ${role.name} found!")
        return
    } else {
        println("Are you sure you want to unassign person $personId from movie $movieId with role ${role.name}?")

        if (!readYesOrNo("Y/N")) {
            return
        }
    }

    if (assignmentsService.removeAssignment(movieId, personId, role)) {
        println("Assignment of person $personId to movie $movieId with role ${role.name} cancelled successfully")
    } else {
        println("Issue while deleting assignment of person $personId to movie $movieId with role ${role.name}, nothing has been removed")
    }
}

// DB menu functions

// TODO: RENAME!
// TODO: Make into one function maybe?
fun manualSave() {
    databaseService.update(movieService.getMovies(), personService.getPeople(), assignmentsService.getAllAssignments())

    if (databaseService.write()) {
        println("Successfully saved all data")
    } else {
        println("Issue while saving data, nothing has been written to file")
    }
}

fun manualLoad() {
    print("WARNING! By loading data from file, this will OVERWRITE any newly created data. Do you wish to proceed?: ")
    if (readYesOrNo()) {
        print(databaseService.read())
        initialize()
        return
    }
    println("Loading cancelled")
}

fun getDbDetails() {
    throw NotImplementedError()
}

fun initialize() {
    val currentDatabase = databaseService.getDatabase()
    movieService.set(currentDatabase)
    personService.set(currentDatabase)
    assignmentsService.set(currentDatabase)
}