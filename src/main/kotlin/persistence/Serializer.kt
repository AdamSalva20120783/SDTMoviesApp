package ie.setu.persistence

import ie.setu.model.Database
import kotlinx.serialization.json.Json
import java.io.File

class Serializer(
    private val file: File = File("data/data.json"),
) {
    private val json = Json { prettyPrint = true }

    fun write(database: Database) {
        file.writeText(json.encodeToString(database))
    }

    fun read(): Database {
        if (!file.exists()) {
            return Database()
        }
        return json.decodeFromString(file.readText())
    }
}
