package ie.setu.utils

import ie.setu.model.Date
import ie.setu.model.PersonRole
import java.time.LocalDate

/**
 * Reads user input until a **valid integer** is received
 *
 * @param prompt the prompt the function prints before receiving the user input. Appends ': ' at the end.
 *
 * ***Optional***, default is **"" (empty string)**
 * @param requireConfirmation determines whether the function asks for confirmation after the value is inputted
 *
 * ***Optional***, default is **`false`**
 * @return [Int] the received integer
 */
fun readNextInteger(prompt: String = "", canExit: Boolean = false, requireConfirmation: Boolean = false): Int {
    var returnValue: Int
    while (true) {
        if (canExit) {
            print("$prompt (or 'exit' to exit): ")
        } else {
            print("$prompt: ")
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

/**
 * Reads user input until a **valid, non-empty string** is received
 *
 * @param prompt the prompt the function prints before receiving the user input. Appends ': ' at the end.
 *
 * ***Optional***, default is **"" (empty string)**
 * @param requireConfirmation determines whether the function asks for confirmation after the value is inputted
 *
 * ***Optional***, default is **`false`**
 * @return [String] the received integer
 */
fun readNextString(prompt: String, canExit: Boolean = false, requireConfirmation: Boolean = false): String {
    var inputString: String
    while (true) {
        if (canExit) {
            print("$prompt (or 'exit' to exit): ")
        } else {
            print("$prompt: ")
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

        if (readYesOrNo("Proceed? Y/N")) {
            break
        } else {
            continue
        }
    }

    return inputString
}

// TODO: remove?
fun readNextLine(prompt: String = ""): String {
    print(prompt)
    return readln()
}

// TODO: remove?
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

/**
 * Reads user input until either **'Y' or 'N'** is received
 *
 * The input is **non-case-sensitive**
 * @param prompt the prompt the function prints before receiving the user input. Appends ': ' at the end.
 *
 * ***Optional***, default is **"" (empty string)**
 * @return [Boolean] `true` if **'Y'** was received, `false` if **'N'** was received
 */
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

/**
 * Reads user input until a **valid, [LocalDate] value** is received
 *
 * Default format is dd-mm-yyyy
 * @param requireConfirmation determines whether the function asks for confirmation after the value is inputted
 *
 * ***Optional***, default is **`false`**
 * @return [LocalDate] the received date
 */
fun readNextDate(requireConfirmation: Boolean = false): Date {
    var returnValue: Date
    while (true) {
        print("Enter date in format dd-mm-yyyy: ")

        var inputString = readlnOrNull() ?: ""
        inputString = inputString.trim()

        try {
            returnValue = Date(inputString)
        } catch (_: IndexOutOfBoundsException) {
            println("Invalid date format, enter again ")
            continue
        } catch (_: IllegalArgumentException) {
            println("Invalid date format, enter again ")
            continue
        }

        if (!requireConfirmation) {
            break
        }

        if (readYesOrNo("Proceed? Y/N")) {
            break
        } else {
            continue
        }
    }

    return returnValue
}

/**
 * Reads user input until a **valid, [PersonRole] enum value** is received.
 *
 * The input is **non-case-sensitive**
 * @param prompt the prompt the function prints before receiving the user input. Appends ': ' at the end.
 *
 * ***Optional***, default is **"" (empty string)**
 * @param requireConfirmation determines whether the function asks for confirmation after the value is inputted
 *
 * ***Optional***, default is **`false`**
 * @return [String] the received integer
 */
fun readNextPersonRole(prompt: String = "", requireConfirmation: Boolean = false): PersonRole {
    var returnValue: PersonRole
    while (true) {
        print("$prompt: ")

        var inputString = readlnOrNull() ?: ""
        inputString = inputString.trim().uppercase()

        try {
            returnValue = PersonRole.valueOf(inputString)
        } catch (_: IllegalArgumentException) {
            println("No such role exists")
            continue
        }

        if (!requireConfirmation) {
            break
        }

        if (readYesOrNo("Proceed? Y/N")) {
            break
        } else {
            continue
        }
    }

    return returnValue
}

// TODO: KDoc
fun clearConsole() {
    for (i in 1..50) {
        println()
    }
}

