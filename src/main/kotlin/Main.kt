package ie.setu

import java.time.LocalDate
import kotlin.reflect.typeOf

fun main() {
    val date = LocalDate.now()

    println(date::class)
}