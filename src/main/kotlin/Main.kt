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

private var changesMade: Boolean = false

fun main() {
    print(databaseService.read())

    initialize()

    runMainMenu()
}

fun onExit() {
    if (changesMade) {
        manualSave()
        print("Exiting application...")
    } else {
        print("No changes have been made, exiting application...")
    }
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
            5 -> getMovieDetails()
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
         5) Movie details
         6) List all movies by release country
         ----------------------------------------
         7) Enter person menu
         8) Enter assignment menu
         9) Enter database menu
         ----------------------------------------
         0) Exit
         ----------------------------------------
         > """.trimMargin(">"),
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
         > """.trimMargin(">"),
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
         > """.trimMargin(">"),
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
         > """.trimMargin(">"),
    )
    return readNextInteger("Input")
}

// Movie functions
fun addMovie() {
    val title: String = readNextString("Enter title", canExit = false, requireConfirmation = true)
    val year: Int = readNextYear("Enter year of release", requireConfirmation = true)
    val genres: ArrayList<String> =
        ArrayList(
            readNextStringArray(
                prompt = "Enter set of genres, separated by `;`",
                requireConfirmation = true,
                isOptional = true,
            ),
        )
    val country: String = readNextString("Enter country of origin", canExit = false, requireConfirmation = true)

    val newMovie = Movie(movieService.getId(), title, year, genres, country)

    if (movieService.addMovie(newMovie)) {
        println("Successfully added movie: ${newMovie.title}")
        changesMade = true
    } else {
        println("Movie ${newMovie.title}-${newMovie.year} already exists, nothing has been added")
    }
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

    val movieToUpdate = movieService.getMovieById(idToUpdate)
    if (movieToUpdate == null) {
        println("No movie with id $idToUpdate found")
        return
    }
    println("Updating movie ${movieToUpdate.title} (${movieToUpdate.year}):")

    var title: String =
        readNextString(
            "Enter new title (current is: ${movieToUpdate.title})",
            canExit = false,
            requireConfirmation = true,
            isOptional = true,
        )
    if (title.isBlank()) {
        println("No changes to title made")
        title = movieToUpdate.title
    }

    var year: Int =
        readNextYear(
            "Enter new year of release (current is: ${movieToUpdate.year})",
            requireConfirmation = true,
            isOptional = true,
        )
    if (year == 0) {
        println("No changes to year of release made")
        year = movieToUpdate.year
    }

    var genres: ArrayList<String> =
        ArrayList(
            readNextStringArray(
                prompt = "Enter new set of genres, separated by `;` (current are: ${movieToUpdate.genres})",
                requireConfirmation = true,
                isOptional = true,
            ),
        )
    if (genres.isEmpty()) {
        println("No changes to genres made")
        genres = movieToUpdate.genres
    }

    var country: String =
        readNextString(
            "Enter new country of origin (current is: ${movieToUpdate.country})",
            canExit = false,
            requireConfirmation = true,
            isOptional = true,
        )
    if (country.isBlank()) {
        println("No changes to country made")
        country = movieToUpdate.country
    }

    val updatedMovie = Movie(idToUpdate, title, year, genres, country)

    if (updatedMovie == movieToUpdate) {
        println("No changes to movie ${updatedMovie.title} (${updatedMovie.year}) made")
        return
    }

    if (movieService.updateMovie(updatedMovie)) {
        println("Movie $idToUpdate updated successfully")
        changesMade = true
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
        if (!readYesOrNo("Are you sure you want to delete movie ${movieToDelete.title}-${movieToDelete.year} Y/N")) {
            return
        }
    }

    if (movieService.deleteMovieById(idToDelete)) {
        println("Movie $idToDelete deleted successfully")
        changesMade = true
    } else {
        println("Issue while deleting movie $idToDelete, nothing has been removed")
    }
}

fun getMovieDetails() {
    val id = readNextInteger("Enter movie ID", canExit = false, requireConfirmation = false)

    val foundMovie: Movie? = movieService.getMovieById(id)
    if (foundMovie == null) {
        println("No movie with id $id found")
        return
    }

    print(
        """ 
         ----------------------------------------
         Movie details
         ----------------------------------------
         Title: ${foundMovie.title}
         Year: ${foundMovie.year}
         Country: ${foundMovie.country}
         Genres: ${foundMovie.genres}
         ----------------------------------------
         > """.trimMargin(">"),
    )

    val movieAssignments = assignmentsService.getAssignmentsByMovieId(foundMovie.id)
    println("Count: ${movieAssignments.count()}")
    if (movieAssignments.isEmpty()) {
        return
    }

    println("Cast and crew:")
    // Can afford the null-coalescing, cause there's a null check on the same variable four lines up
    for ((_, personId, role, roleName) in movieAssignments) {
        val assignmentPerson = personService.getPersonById(personId) ?: continue
        println("${assignmentPerson.getFullName()} (${assignmentPerson.getAge()}): $role ($roleName)")
    }
    println("----------------------------------------")
    readNextLine()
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
        changesMade = true
    } else {
        println("Person ${newPerson.getFullName()}-${newPerson.birthDate} already exists, nothing has been added")
    }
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

    val personToUpdate = personService.getPersonById(idToUpdate)
    if (personToUpdate == null) {
        println("No person with id $idToUpdate found")
        return
    }
    println("Updating person ${personToUpdate.getFullName()} (${personToUpdate.birthDate}):")

    var firstName: String =
        readNextString("Enter first name", canExit = false, requireConfirmation = true, isOptional = true)
    if (firstName.isBlank()) {
        println("No changes to title made")
        firstName = personToUpdate.firstName
    }

    var lastName: String =
        readNextString("Enter last name", canExit = false, requireConfirmation = true, isOptional = true)
    if (lastName.isBlank()) {
        println("No changes to title made")
        lastName = personToUpdate.lastName
    }

    // cannot really be made optional, without making the function return nullable....and breaking everything
    val birthDate: Date =
        readNextDate(
            prompt = "Enter new date in format dd-mm-yyyy (current is: ${personToUpdate.birthDate}): ",
            requireConfirmation = true,
        )

    var nationality: String =
        readNextString("Enter nationality", canExit = false, requireConfirmation = true, isOptional = true)
    if (nationality.isBlank()) {
        println("No changes to nationality made")
        nationality = personToUpdate.nationality
    }

    val updatedPerson = Person(idToUpdate, firstName, lastName, birthDate, nationality)

    if (updatedPerson == personToUpdate) {
        println("No changes to person ${personToUpdate.getFullName()} (${personToUpdate.getAge()}) made")
        return
    }

    if (personService.updatePerson(updatedPerson)) {
        println("Person $idToUpdate updated successfully")
        changesMade = true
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
        println("Are you sure you want to delete person: ${personToDelete.getFullName()}-${personToDelete.birthDate}")

        if (!readYesOrNo("Y/N")) {
            return
        }
    }

    if (personService.deletePersonById(idToDelete)) {
        println("Person $idToDelete deleted successfully")
        changesMade = true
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
    // Safe to call, since we already know the movie exists
    println("Chosen movie: ${movieService.getMovieById(movieId)?.title}")

    var personId: Int
    while (true) {
        personId = readNextInteger("Enter person id", requireConfirmation = true)
        if (personService.getPersonById(personId) == null) {
            println("No person with id $personId found!")
            continue
        }
        break
    }
    println("Chosen person: ${personService.getPersonById(personId)?.getFullName()}")

    val personRole: PersonRole = readNextPersonRole("Enter person role", requireConfirmation = true)
    val roleName: String =
        readNextString("Enter person role name (optional)", requireConfirmation = true, isOptional = true)

    val newAssignment = MoviePerson(movieId, personId, personRole, roleName)

    if (assignmentsService.addAssignment(newAssignment)) {
        println("Successfully added assignment ${newAssignment.roleName}")
        changesMade = true
    } else {
        println("Assignment $newAssignment already exists, nothing has been added")
    }
}

fun listAssignments() {
    val assignments = assignmentsService.getAllAssignments().sortedWith(
        compareBy<MoviePerson> { it.movieId }.thenBy { it.personId }
    )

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
    val movieId = readNextInteger("Enter ID of the movie", requireConfirmation = true)
    val assignmentMovie = movieService.getMovieById(movieId)
    if (assignmentMovie == null) {
        println("No movie with id $movieId found")
        return
    }
    println("Chosen movie: ${assignmentMovie.title}")

    val personId = readNextInteger("Enter ID of the person", requireConfirmation = true)
    val assignmentPerson = personService.getPersonById(personId)
    if (assignmentPerson == null) {
        println("No person with id $personId found")
        return
    }
    println("Chosen person: ${assignmentPerson.getFullName()}")

    val role = readNextPersonRole("Enter person role", requireConfirmation = true)

    if (assignmentsService
            .getAllAssignments()
            .firstOrNull { it.movieId == movieId && it.personId == personId && it.role == role } == null
    ) {
        println("No assignment of person $personId to movie $movieId with role ${role.name} found!")
        return
    } else {
        println("Are you sure you want to unassign person ${assignmentPerson.getFullName()} from movie ${assignmentMovie.title} with role ${role.normalName}?")

        if (!readYesOrNo("Y/N")) {
            return
        }
    }

    if (assignmentsService.removeAssignment(movieId, personId, role)) {
        println("Assignment of person $personId to movie $movieId with role ${role.name} cancelled successfully")
        changesMade = true
    } else {
        println("Issue while deleting assignment of person $personId to movie $movieId with role ${role.name}, nothing has been removed")
    }
}

// DB menu functions
// TODO: Rename, and make into one function maybe?
fun manualSave() {
    databaseService.update(movieService.getMovies(), personService.getPeople(), assignmentsService.getAllAssignments())

    if (databaseService.write()) {
        println("Successfully saved all data")
    } else {
        println("Issue while saving data, nothing has been written to file")
    }
}

// TODO: Rename, and maybe split into 2 functions?
fun manualLoad() {
    if (readYesOrNo("WARNING! By loading data from file, this will OVERWRITE any newly created data. Do you wish to proceed?")) {
        print(databaseService.read())
        initialize()
        return
    }
    println("Loading cancelled")
}

fun getDbDetails() {
    println(
        "The internal database currently contains ${databaseService.getDatabase().movies.size} movies, ${databaseService.getDatabase().people.size} people and ${databaseService.getDatabase().assignments.size} assignments ",
    )
}

fun initialize() {
    val currentDatabase = databaseService.getDatabase()
    movieService.set(currentDatabase)
    personService.set(currentDatabase)
    assignmentsService.set(currentDatabase)
}
