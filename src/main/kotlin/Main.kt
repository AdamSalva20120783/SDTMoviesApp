package ie.setu

import ie.setu.model.Movie
import ie.setu.model.Person
import ie.setu.service.MovieService
import ie.setu.service.PersonService
import ie.setu.utils.readNextDate
import ie.setu.utils.readNextInteger
import ie.setu.utils.readNextString
import ie.setu.utils.readYesOrNo
import java.time.LocalDate

val movieService: MovieService = MovieService()
val personService: PersonService = PersonService()

fun main() {
    runMainMenu()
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
            //8 -> runBindingMenu()
            else -> println("Invalid choice!")
        }
    }
    // TODO: Automatic save on program exit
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
         8) Enter binding menu
         ----------------------------------------
         0) Exit
         ----------------------------------------
         > """.trimMargin(">")
    )
    return readNextInteger("Input", canExit = false, requireConfirmation = false)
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
    return readNextInteger("Input", canExit = false, requireConfirmation = false)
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
    val birthDate: LocalDate = readNextDate(requireConfirmation = true)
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
    val birthDate: LocalDate = readNextDate(requireConfirmation = true)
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