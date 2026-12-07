package ie.setu.service

import ie.setu.model.Database
import ie.setu.model.Movie
import ie.setu.model.Movie.Companion.YEAR_RANGE
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test

class MovieServiceTest {
    private lateinit var emptyService: MovieService
    private lateinit var populatedService: MovieService

    private lateinit var inception: Movie
    private lateinit var parasite: Movie
    private lateinit var darkKnight: Movie
    private lateinit var amelie: Movie
    private lateinit var oldboy: Movie

    private lateinit var database: Database

    @BeforeEach
    fun setUp() {
        emptyService = MovieService()

        inception = Movie(0, "Inception", 2010, arrayListOf("Action", "Sci-Fi", "Thriller"), "USA")
        parasite = Movie(1, "Parasite", 2019, arrayListOf("Drama", "Thriller"), "South Korea")
        darkKnight = Movie(2, "The Dark Knight", 2008, arrayListOf("Action", "Crime", "Drama"), "USA")
        amelie = Movie(3, "Amelie", 2001, arrayListOf("Comedy", "Romance"), "France")
        oldboy = Movie(4, "Oldboy", 2003, arrayListOf("Action", "Mystery", "Thriller"), "South Korea")

        populatedService = MovieService()
        populatedService.addMovie(inception)
        populatedService.addMovie(parasite)
        populatedService.addMovie(darkKnight)
        populatedService.addMovie(amelie)
        populatedService.addMovie(oldboy)

        database = Database(populatedService.getMovies())
    }

    @Nested
    inner class GetId {
        @Test
        fun `getId returns 0 on the first call`() {
            assertEquals(0, emptyService.getId())
        }

        @Test
        fun `getId increments by one on each successive call`() {
            assertEquals(0, emptyService.getId())
            assertEquals(1, emptyService.getId())
            assertEquals(2, emptyService.getId())
        }

        @Test
        fun `getId keeps a separate counter for each service instance`() {
            emptyService.getId()
            emptyService.getId()

            // populatedService has never had getId() called, so it should start at 0
            assertEquals(0, populatedService.getId())
        }

        @Test
        fun `getId returns the correct id after set`() {
            emptyService.set(database)

            assertEquals(database.movies.last().id + 1, emptyService.getId())
        }
    }

    @Nested
    inner class AddMovie {
        @Test
        fun `addMovie adds a movie to an empty service and returns true`() {
            assertTrue(emptyService.addMovie(inception))

            assertEquals(1, emptyService.getMovies().size)
            assertEquals(inception, emptyService.getMovies()[0])
        }

        @Test
        fun `addMovie rejects a movie with the same title and year and returns false`() {
            // Different id, genres and country, but same title AND year as an existing movie
            val duplicate = Movie(99, "Inception", 2010, arrayListOf("Drama"), "UK")

            assertFalse(populatedService.addMovie(duplicate))

            assertEquals(5, populatedService.getMovies().size)
            assertNull(populatedService.getMovieById(99))
        }

        @Test
        fun `addMovie accepts a movie with the same title but a different year`() {
            val laterVersion = Movie(6, "Inception", 2011, arrayListOf("Action"), "USA")

            assertTrue(populatedService.addMovie(laterVersion))

            assertEquals(6, populatedService.getMovies().size)
            assertEquals(laterVersion, populatedService.getMovieById(6))
        }

        @Test
        fun `addMovie accepts a movie with the same year but a different title`() {
            val sameYear = Movie(6, "Shrek 2", 2010, arrayListOf("Animation", "Comedy"), "USA")

            assertTrue(populatedService.addMovie(sameYear))

            assertEquals(6, populatedService.getMovies().size)
            assertEquals(sameYear, populatedService.getMovieById(6))
        }
    }

    @Nested
    inner class GetMovie {
        @Test
        fun `getMovies returns an empty list for an empty service`() {
            assertTrue(emptyService.getMovies().isEmpty())
        }

        @Test
        fun `getMovies returns all stored movies in insertion order`() {
            val movies = populatedService.getMovies()

            assertEquals(5, movies.size)
            assertEquals(listOf(inception, parasite, darkKnight, amelie, oldboy), movies)
        }

        @Test
        fun `getMovies reflects a movie added after construction`() {
            val newMovie = Movie(6, "Spirited Away", 2001, arrayListOf("Animation", "Fantasy"), "Japan")

            populatedService.addMovie(newMovie)

            assertEquals(6, populatedService.getMovies().size)
            assertTrue(populatedService.getMovies().contains(newMovie))
        }
    }

    @Nested
    inner class GetMovieById {
        @Test
        fun `getMovieById returns the matching movie`() {
            val foundMovie = populatedService.getMovieById(3)

            assertNotNull(foundMovie)
            assertEquals(amelie, foundMovie)
        }

        @Test
        fun `getMovieById returns the first and the last movie correctly`() {
            assertEquals(inception, populatedService.getMovieById(0))
            assertEquals(oldboy, populatedService.getMovieById(4))
        }

        @Test
        fun `getMovieById returns null when no movie has that id`() {
            assertNull(populatedService.getMovieById(99))
        }

        @Test
        fun `getMovieById returns null for an empty service`() {
            assertNull(emptyService.getMovieById(1))
        }
    }

    @Nested
    inner class DeleteMovieById {
        @Test
        fun `deleteMovieById removes an existing movie and returns true`() {
            assertTrue(populatedService.deleteMovieById(2))

            assertEquals(4, populatedService.getMovies().size)
            assertNull(populatedService.getMovieById(2))
        }

        @Test
        fun `deleteMovieById leaves the other movies untouched`() {
            populatedService.deleteMovieById(1)

            assertEquals(listOf(inception, darkKnight, amelie, oldboy), populatedService.getMovies())
        }

        @Test
        fun `deleteMovieById returns false and changes nothing when the id does not exist`() {
            assertFalse(populatedService.deleteMovieById(99))

            assertEquals(5, populatedService.getMovies().size)
        }

        @Test
        fun `deleteMovieById returns false for an empty service`() {
            assertFalse(emptyService.deleteMovieById(1))

            assertTrue(emptyService.getMovies().isEmpty())
        }
    }

    @Nested
    inner class UpdateMovie {
        @Test
        fun `updateMovie replaces the stored movie and returns true`() {
            val updatedMovie = Movie(2, "Parasite", 2019, arrayListOf("Comedy", "Drama", "Thriller"), "South Korea")

            assertTrue(populatedService.updateMovie(updatedMovie))

            assertEquals(updatedMovie, populatedService.getMovieById(2))
            assertEquals(5, populatedService.getMovies().size)
        }

        @Test
        fun `updateMovie keeps the movie in the same position in the list`() {
            val updatedMovie = Movie(2, "The Dark Knight Rises", 2012, arrayListOf("Action", "Drama"), "USA")

            populatedService.updateMovie(updatedMovie)

            assertEquals(updatedMovie, populatedService.getMovies()[2])
            assertEquals(inception, populatedService.getMovies()[0])
            assertEquals(oldboy, populatedService.getMovies()[4])
        }

        @Test
        fun `updateMovie returns false and changes nothing when the id does not exist`() {
            val unknown = Movie(99, "Unknown", 2000, arrayListOf("Drama"), "Ireland")

            assertFalse(populatedService.updateMovie(unknown))

            assertEquals(listOf(inception, parasite, darkKnight, amelie, oldboy), populatedService.getMovies())
            assertNull(populatedService.getMovieById(99))
        }

        @Test
        fun `updateMovie returns false for an empty service`() {
            assertFalse(emptyService.updateMovie(inception))

            assertTrue(emptyService.getMovies().isEmpty())
        }
    }

    @Nested
    inner class GetMoviesByCountry {
        @Test
        fun `getMoviesByCountry returns all movies from the given country`() {
            val result = populatedService.getMoviesByCountry("USA")

            assertEquals(listOf(inception, darkKnight), result)
        }

        @Test
        fun `getMoviesByCountry is not case-sensitive`() {
            val lower = populatedService.getMoviesByCountry("usa")
            val mixed = populatedService.getMoviesByCountry("SoUtH kOrEa")

            assertEquals(listOf(inception, darkKnight), lower)
            assertEquals(listOf(parasite, oldboy), mixed)
        }

        @Test
        fun `getMoviesByCountry returns an empty list when no movie matches`() {
            assertTrue(populatedService.getMoviesByCountry("Germany").isEmpty())
        }

        @Test
        fun `getMoviesByCountry returns an empty list for an empty service`() {
            assertTrue(emptyService.getMoviesByCountry("USA").isEmpty())
        }
    }

    @Nested
    inner class ClearMovies {
        @Test
        fun `clearMovies removes every stored movie`() {
            populatedService.clearMovies()

            assertTrue(populatedService.getMovies().isEmpty())
        }
    }

    @Nested
    inner class Set {
        @Test
        fun `set replaces the stored movies with the movies from the database`() {
            val dbMovies =
                arrayListOf(
                    Movie(10, "Spirited Away", 2001, arrayListOf("Animation", "Fantasy"), "Japan"),
                    Movie(11, "City of God", 2002, arrayListOf("Crime", "Drama"), "Brazil"),
                )
            val database = Database(movies = dbMovies)

            populatedService.set(database)

            assertEquals(2, populatedService.getMovies().size)
            assertEquals(dbMovies, populatedService.getMovies())
            assertNull(populatedService.getMovieById(1))
        }
    }

    // Not technically part of the Movie service, but I don't wanna have a separate file for just one test
    @Nested
    inner class MovieYear {
        @Test
        fun `movie year range coalescing works as intended`() {
            val movieWithYearBellowRange = Movie(0, "Title", 1800, ArrayList(), "Country")

            assertEquals(YEAR_RANGE.first, movieWithYearBellowRange.year)

            val movieWithYearAboveRange = Movie(0, "Title", 2100, ArrayList(), "Country")

            assertEquals(YEAR_RANGE.last, movieWithYearAboveRange.year)
        }
    }
}
