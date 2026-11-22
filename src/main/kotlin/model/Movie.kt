package ie.setu.model

data class Movie(
    var id: Int,
    var title: String,
    var year: Int,
    var genres: ArrayList<String>,
    var country: String
)
