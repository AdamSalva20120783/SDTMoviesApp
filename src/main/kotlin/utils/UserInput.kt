package ie.setu.utils

import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException

fun readNextInt(prompt: String = ""): Int {
    while (true) {
        print(prompt)

        val value = readln().trim().toIntOrNull()
        if (value != null) {
            return value
        }

        println("Please enter a valid integer.")
    }
}

/**
 * Bigger and better input reading function with more options
 * TODO: Finish this damn KDoc
 */
fun readNextInteger(inputName: String, canExit: Boolean, requireConfirmation: Boolean): Int {
    var returnValue: Int
    while (true) {
        if (canExit) {
            print("$inputName (or 'exit' to exit): ")
        } else {
            print("$inputName: ")
        }

        var inputString = readlnOrNull() ?: ""
        inputString = inputString.trim()

        if (inputString.lowercase() == "exit") return 0 // TODO: improve

        try {
            returnValue = inputString.toInt()
        } catch (_: NumberFormatException) {
            println("Invalid value, enter again")
            continue
        }

        if (!requireConfirmation) {
            break
        }

        print("Proceed? Y/N:")
        val chosenNoteString = readlnOrNull() ?: ""
        if (chosenNoteString.lowercase() == "y") {
            break
        } else {
            continue
        }
    }

    return returnValue
}

fun readNextString(inputName: String, canExit: Boolean, requireConfirmation: Boolean): String {
    var inputString: String
    while (true) {
        if (canExit) {
            print("$inputName (or 'exit' to exit): ")
        } else {
            print("$inputName: ")
        }

        inputString = readlnOrNull() ?: ""
        inputString = inputString.trim()

        if (inputString.lowercase() == "exit" && canExit) return "" // TODO: improve

        if (inputString.isEmpty()) {
            println("Enter non-empty string")
            continue
        }

        if (!requireConfirmation) {
            break
        }

        print("Proceed? Y/N: ")
        val chosenNoteString = readlnOrNull() ?: ""
        if (chosenNoteString.lowercase() == "y") {
            break
        } else {
            continue
        }
    }

    return inputString
}

fun readNextLine(prompt: String = ""): String {
    print(prompt)
    return readln()
}

fun readNextChar(prompt: String = ""): Char {
    while (true) {
        print("$prompt: ")
        val input = readln().trim()

        if (input.length == 1) {
            return input[0]
        }

        println("Please enter exactly one character.")
    }
}

fun readYesOrNo(prompt: String = ""): Boolean {
    while (true) {
        print("$prompt: ")
        val input = readln().trim()

        if (input.lowercase() == "y") {
            return true
        } else if (input.lowercase() == "n") {
            return false
        }

        println("Please enter either 'Y' or 'N'")
    }
}

fun readNextDate(requireConfirmation: Boolean): LocalDate {
    var returnValue: LocalDate
    while (true) {
        print("Enter date in format dd-mm-yyyy: ")

        var inputString = readlnOrNull() ?: ""
        inputString = inputString.trim()

        try {
            returnValue = LocalDate.parse(inputString, DateTimeFormatter.ofPattern("dd-MM-yyyy"))
        } catch (_: DateTimeParseException) {
            println("Invalid date format, enter again")
            continue
        }

        if (!requireConfirmation) {
            break
        }

        print("Proceed? Y/N:")
        val chosenNoteString = readlnOrNull() ?: ""
        if (chosenNoteString.lowercase() == "y") {
            break
        } else {
            continue
        }
    }

    return returnValue
}

