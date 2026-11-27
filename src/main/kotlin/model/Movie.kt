package ie.setu.model

import kotlinx.serialization.Serializable

@Serializable
data class Movie(
    var id: Int,
    var title: String,
    var year: Int,
    var genres: ArrayList<String>,
    var country: String
)
