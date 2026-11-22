package ie.setu.model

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

enum class PersonRole(normalName: String) {
    ACTOR("Actor"),
    PRODUCER("Producer"),
    DIRECTOR("Director"),
    OTHER("Other")
}