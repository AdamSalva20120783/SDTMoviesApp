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
    // TODO: Maybe change return type to just bool? String feels wrong
    override fun toString(): String {
        return "Movie ID: $movieId; Person ID: $personId; Role: ${role}; Rolename: $roleName"
    }
}

enum class PersonRole(normalName: String) {
    ACTOR("Actor"),
    PRODUCER("Producer"),
    DIRECTOR("Director"),
    OTHER("Other")
}