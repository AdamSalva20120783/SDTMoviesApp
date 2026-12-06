package ie.setu.model

import kotlinx.serialization.Serializable

@Serializable
data class MoviePerson(
    var movieId: Int,
    var personId: Int,
    var role: PersonRole,
    // For actor's role name
    var roleName: String? = ""
) {
    override fun toString(): String {
        return "Movie ID: $movieId; Person ID: $personId; Role: ${role}; Rolename: $roleName"
    }
}

enum class PersonRole(val normalName: String) {
    ACTOR("Actor"),
    PRODUCER("Producer"),
    DIRECTOR("Director"),
    OTHER("Other");

    companion object {
        fun rolesToString(): String =
            entries.joinToString("/") { it.normalName }
    }
}