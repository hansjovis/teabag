package org.example

class InvalidInput(msg: String): Throwable("Invalid input: $msg")

data class Input(
    val verb: Verb,
    val subject: String,
    val preposition: String?,
    val `object`: String?
) {
    companion object {
        fun parse(input: String): Input {
            val p = input.split(" ")

            val verbId = p.getOrNull(0) ?: throw InvalidInput("Your input is missing a verb.")
            
            val verb = Verb.parse(verbId)
            
            val subject = p.getOrNull(1) ?: throw InvalidInput("Missing subject")
            val preposition = p.getOrNull(2)
            val `object` = p.getOrNull(3)

            return Input(verb, subject, preposition, `object`)
        }
    }
}
