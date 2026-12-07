package ie.setu.utils

import ie.setu.model.Date
import ie.setu.model.Movie.Companion.YEAR_RANGE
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
fun readNextInteger(
    prompt: String = "",
    canExit: Boolean = false,
    requireConfirmation: Boolean = false,
): Int {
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

        if (readYesOrNo("You've entered [$inputString] Proceed? Y/N")) {
            break
        } else {
            continue
        }
    }

    return returnValue
}

/**
 * Reads user input until a **valid year** that is within the set values is received
 *
 * @param prompt the prompt the function prints before receiving the user input. Appends ': ' at the end.
 *
 * ***Optional***, default is *Enter valid year ($YEAR_RANGE):*
 * @param requireConfirmation determines whether the function asks for confirmation after the value is inputted
 *
 * ***Optional***, default is **`false`**
 *
 *@param isOptional determines whether a blank value can be entered
 *
 * ***Optional***, default is **`false`**
 *
 * @return [Int] the received year
 */
fun readNextYear(
    prompt: String = "Enter valid year ($YEAR_RANGE): ",
    requireConfirmation: Boolean = false,
    isOptional: Boolean = false,
): Int {
    var returnValue: Int = 0
    while (true) {
        print("$prompt: ")

        var inputString = readlnOrNull() ?: ""
        inputString = inputString.trim()

        if (inputString.isEmpty() && !isOptional) {
            println("Enter non-empty value")
            continue
        }

        if (!isOptional) {
            try {
                returnValue = inputString.toInt()
            } catch (_: NumberFormatException) {
                println("Invalid value, enter again")
                continue
            }

            if (returnValue !in YEAR_RANGE) {
                println("Year not in valid range (${YEAR_RANGE}), enter again")
                continue
            }
        }

        if (!requireConfirmation) {
            break
        }

        if (readYesOrNo("You've entered [$returnValue] Proceed? Y/N")) {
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
 *
 * @param requireConfirmation determines whether the function asks for confirmation after the value is inputted
 *
 * ***Optional***, default is **`false`**
 *
 * @param isOptional determines whether a blank value can be entered
 *
 * ***Optional***, default is **`false`**
 *
 * @return [String] the received integer
 */
fun readNextString(
    prompt: String,
    canExit: Boolean = false,
    requireConfirmation: Boolean = false,
    isOptional: Boolean = false,
): String {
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

        if (inputString.isEmpty() && !isOptional) {
            println("Enter non-empty string")
            continue
        }

        if (!requireConfirmation) {
            break
        }

        if (readYesOrNo("You've entered [$inputString] Proceed? Y/N")) {
            break
        } else {
            continue
        }
    }

    return inputString
}

/**
 * Prints either the default, or the supplied prompt, then waits for ***ENTER***
 *
 * Default prompts is: *Press ENTER to continue...*
 * @param prompt the prompt the function prints
 */
fun readNextLine(prompt: String = ""): String {
    if (prompt.isEmpty()) {
        println("Press ENTER to continue...")
    } else {
        print(prompt)
    }
    return readln()
}

@Deprecated(
    "Probably redundant, use readNextString or readYesOrNo instead",
    ReplaceWith("readNextString()"),
    DeprecationLevel.WARNING
)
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
 * Reads user input until a **valid, [Date] value** is received
 *
 * Default format is dd-mm-yyyy
 *
 * @param prompt the prompt the function prints before receiving the user input. Appends ': ' at the end.
 *
 * ***Optional***, default is *Enter date in format dd-mm-yyyy:*
 *
 * @param requireConfirmation determines whether the function asks for confirmation after the value is inputted
 *
 * ***Optional***, default is **`false`**
 * @return [LocalDate] the received date
 */
fun readNextDate(
    prompt: String = "Enter date in format dd-mm-yyyy: ",
    requireConfirmation: Boolean = false,
): Date {
    var returnValue: Date
    while (true) {
        print(prompt)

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

        if (readYesOrNo("You've entered [$returnValue] Proceed? Y/N")) {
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
fun readNextPersonRole(
    prompt: String = "",
    requireConfirmation: Boolean = false,
): PersonRole {
    var returnValue: PersonRole
    val roleOptions: String = PersonRole.rolesToString()

    while (true) {
        print("$prompt [$roleOptions]: ")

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

/**
 * Reads user input until a **valid List of strings** is received
 *
 * @param prompt the prompt the function prints before receiving the user input. Appends ': ' at the end.
 *
 * ***Optional***, default is *Enter set of values separated by ';':*
 *
 * @param separator the character used to separate the input string into the separate values
 *
 * ***Optional***, default is **;**
 *
 * @param requireConfirmation determines whether the function asks for confirmation after the value is inputted
 *
 * ***Optional***, default is **`false`**
 *
 * @param isOptional determines whether a blank value can be entered
 *
 * ***Optional***, default is **`false`**
 *
 * @return `List<String>` the received List of strings
 */
fun readNextStringArray(
    prompt: String = "Enter set of values separated by ';':",
    separator: Char = ';',
    requireConfirmation: Boolean = false,
    isOptional: Boolean = false,
): List<String> {
    var returnValue: List<String>
    while (true) {
        print("$prompt: ")

        var inputString: String = readlnOrNull() ?: ""
        inputString = inputString.trim()

        if (inputString.isEmpty() && !isOptional) {
            println("Enter non-empty string")
            continue
        }

        returnValue = inputString.split(separator)

        returnValue = returnValue.filter { it.isNotBlank() }

        if (returnValue.isEmpty() && !isOptional) {
            println("No valid values entered")
            continue
        }

        if (!requireConfirmation) {
            break
        }

        if (readYesOrNo("You've entered ${returnValue.count()} values $returnValue Proceed? Y/N")) {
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
