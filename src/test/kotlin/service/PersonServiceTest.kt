package ie.setu.service

import ie.setu.model.Database
import ie.setu.model.Date
import ie.setu.model.Person
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class PersonServiceTest {
    private lateinit var emptyService: PersonService
    private lateinit var populatedService: PersonService

    // Hard-coded people (ids 1-5)
    private lateinit var alice: Person
    private lateinit var bob: Person
    private lateinit var carla: Person
    private lateinit var david: Person
    private lateinit var emma: Person

    @BeforeEach
    fun setUp() {
        emptyService = PersonService()

        alice = Person(1, "Alice", "Murphy", Date(15, 3, 1990), "Irish")
        bob = Person(2, "Bob", "Smith", Date(2, 7, 1985), "British")
        carla = Person(3, "Carla", "Gomez", Date(21, 11, 1995), "Spanish")
        david = Person(4, "David", "Murphy", Date(8, 1, 2000), "Irish")
        emma = Person(5, "Emma", "Dubois", Date(30, 9, 1978), "French")

        populatedService = PersonService()
        populatedService.addPerson(alice)
        populatedService.addPerson(bob)
        populatedService.addPerson(carla)
        populatedService.addPerson(david)
        populatedService.addPerson(emma)
    }

    @Nested
    inner class GetId {
        @Test
        fun `returns 0 on the first call`() {
            assertEquals(0, emptyService.getId())
        }

        @Test
        fun `increments by one on each successive call`() {
            assertEquals(0, emptyService.getId())
            assertEquals(1, emptyService.getId())
            assertEquals(2, emptyService.getId())
        }

        @Test
        fun `keeps a separate counter for each service instance`() {
            emptyService.getId()
            emptyService.getId()

            // populatedService has never had getId() called, so it should start at 0
            assertEquals(0, populatedService.getId())
        }
    }

    @Nested
    inner class AddPerson {
        @Test
        fun `adds a person to an empty service and returns true`() {
            assertTrue(emptyService.addPerson(alice))

            assertEquals(1, emptyService.getPeople().size)
            assertSame(alice, emptyService.getPeople()[0])
        }

        @Test
        fun `rejects a person with the same full name and birth date and returns false`() {
            // Different id and nationality, but same full name AND the same birth date
            val duplicate = Person(99, "Alice", "Murphy", alice.birthDate, "Canadian")

            assertFalse(populatedService.addPerson(duplicate))

            assertEquals(5, populatedService.getPeople().size)
            assertNull(populatedService.getPersonById(99))
        }

        @Test
        fun `accepts a person with the same full name but a different birth date`() {
            val namesake = Person(6, "Alice", "Murphy", Date(1, 1, 1970), "Irish")

            assertTrue(populatedService.addPerson(namesake))

            assertEquals(6, populatedService.getPeople().size)
            assertSame(namesake, populatedService.getPersonById(6))
        }

        @Test
        fun `accepts a person with the same birth date but a different name`() {
            val sameBirthDate = Person(6, "Zoe", "Walsh", alice.birthDate, "Irish")

            assertTrue(populatedService.addPerson(sameBirthDate))

            assertEquals(6, populatedService.getPeople().size)
            assertSame(sameBirthDate, populatedService.getPersonById(6))
        }
    }

    @Nested
    inner class GetPeople {
        @Test
        fun `returns an empty list for an empty service`() {
            assertTrue(emptyService.getPeople().isEmpty())
        }

        @Test
        fun `returns all stored people in insertion order`() {
            val people = populatedService.getPeople()

            assertEquals(5, people.size)
            assertEquals(listOf(alice, bob, carla, david, emma), people)
        }

        @Test
        fun `reflects a person added after construction`() {
            val newPerson = Person(6, "Frank", "Walsh", Date(12, 5, 1988), "Irish")

            populatedService.addPerson(newPerson)

            assertEquals(6, populatedService.getPeople().size)
            assertTrue(populatedService.getPeople().contains(newPerson))
        }
    }

    @Nested
    inner class GetPersonById {
        @Test
        fun `returns the matching person`() {
            val found = populatedService.getPersonById(3)

            assertNotNull(found)
            assertSame(carla, found)
        }

        @Test
        fun `returns the first and the last person correctly`() {
            assertSame(alice, populatedService.getPersonById(1))
            assertSame(emma, populatedService.getPersonById(5))
        }

        @Test
        fun `returns null when no person has that id`() {
            assertNull(populatedService.getPersonById(99))
        }

        @Test
        fun `returns null for an empty service`() {
            assertNull(emptyService.getPersonById(1))
        }
    }

    @Nested
    inner class DeletePersonById {
        @Test
        fun `removes an existing person and returns true`() {
            assertTrue(populatedService.deletePersonById(2))

            assertEquals(4, populatedService.getPeople().size)
            assertNull(populatedService.getPersonById(2))
        }

        @Test
        fun `leaves the other people untouched`() {
            populatedService.deletePersonById(2)

            assertEquals(listOf(alice, carla, david, emma), populatedService.getPeople())
        }

        @Test
        fun `returns false and changes nothing when the id does not exist`() {
            assertFalse(populatedService.deletePersonById(99))

            assertEquals(5, populatedService.getPeople().size)
        }

        @Test
        fun `returns false for an empty service`() {
            assertFalse(emptyService.deletePersonById(1))

            assertTrue(emptyService.getPeople().isEmpty())
        }
    }

    @Nested
    inner class UpdatePerson {
        @Test
        fun `replaces the stored person and returns true`() {
            val updated = Person(2, "Robert", "Smith", bob.birthDate, "Irish")

            assertTrue(populatedService.updatePerson(updated))

            val stored = populatedService.getPersonById(2)
            assertSame(updated, stored)
            assertEquals("Robert Smith", stored?.getFullName())
            assertEquals("Irish", stored?.nationality)
            assertEquals(5, populatedService.getPeople().size)
        }

        @Test
        fun `keeps the person in the same position in the list`() {
            val updated = Person(3, "Carla", "Gomez-Lopez", carla.birthDate, "Spanish")

            populatedService.updatePerson(updated)

            assertSame(updated, populatedService.getPeople()[2])
            assertSame(alice, populatedService.getPeople()[0])
            assertSame(emma, populatedService.getPeople()[4])
        }

        @Test
        fun `returns false and changes nothing when the id does not exist`() {
            val unknown = Person(99, "Unknown", "Person", Date(1, 1, 2000), "Irish")

            assertFalse(populatedService.updatePerson(unknown))

            assertEquals(listOf(alice, bob, carla, david, emma), populatedService.getPeople())
            assertNull(populatedService.getPersonById(99))
        }

        @Test
        fun `returns false for an empty service`() {
            assertFalse(emptyService.updatePerson(alice))

            assertTrue(emptyService.getPeople().isEmpty())
        }
    }

    @Nested
    inner class GetPeopleByNationality {
        @Test
        fun `returns all people with the given nationality`() {
            val result = populatedService.getPeopleByNationality("Irish")

            assertEquals(listOf(alice, david), result)
        }

        @Test
        fun `is not case-sensitive`() {
            val lower = populatedService.getPeopleByNationality("irish")
            val upper = populatedService.getPeopleByNationality("FRENCH")

            assertEquals(listOf(alice, david), lower)
            assertEquals(listOf(emma), upper)
        }

        @Test
        fun `returns an empty list when no person matches`() {
            assertTrue(populatedService.getPeopleByNationality("German").isEmpty())
        }

        @Test
        fun `returns an empty list for an empty service`() {
            assertTrue(emptyService.getPeopleByNationality("Irish").isEmpty())
        }
    }

    @Nested
    inner class ClearPeople {
        @Test
        fun `removes every stored person`() {
            populatedService.clearPeople()

            assertTrue(populatedService.getPeople().isEmpty())
        }
    }

    @Nested
    inner class SetDatabase {
        @Test
        fun `replaces the stored people with the people from the database`() {
            val dbPeople = arrayListOf(
                Person(10, "Grace", "Hopper", Date(9, 12, 1906), "American"),
                Person(11, "Alan", "Turing", Date(23, 6, 1912), "British")
            )
            val database = Database(people = dbPeople)

            populatedService.set(database)

            assertEquals(2, populatedService.getPeople().size)
            assertEquals(dbPeople, populatedService.getPeople())
            assertNull(populatedService.getPersonById(1))
        }
    }

    @Nested
    inner class Date {
        @Test
        fun `passing an invalid value into the constructor throws the appropriate exception`() {
            assertThrows<IllegalArgumentException> {
                Date("This is not a valid string!")
            }

            assertThrows<IllegalArgumentException> {
                Date("69-01-1999")
            }

            assertThrows<IllegalArgumentException> {
                Date("01-14-1999")
            }

            assertThrows<IllegalArgumentException> {
                Date("01-01-2069")
            }

            assertThrows<IllegalArgumentException> {
                Date(69, 1, 1999)
            }

            assertThrows<IllegalArgumentException> {
                Date(1, 14, 1999)
            }

            assertThrows<IllegalArgumentException> {
                Date(1, 1, 2069)
            }

            assertThrows<IllegalArgumentException> {
                Date("")
            }
        }

        @Test
        fun `passing a valid value into the constructor successfully creates an instance`() {
            val testDate = Date(1, 1, 1999)

            assertEquals(testDate, Date(1, 1, 1999))

            assertEquals(testDate, Date("01-01-1999"))
        }

        @Test
        fun `equals override function works as intended`() {
            val date1 = Date(1, 1, 1999)
            val date2 = Date(2, 1, 1999)
            val date1Duplicate = Date(1, 1, 1999)

            assertNotEquals(date1, date2)

            assertEquals(date1, date1Duplicate)

            assertEquals(date1, date1)
        }
    }
}
