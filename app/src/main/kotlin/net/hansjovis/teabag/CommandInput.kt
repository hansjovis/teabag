package net.hansjovis.teabag

/**
 * Exception thrown when the entered command input is invalid.
 */
class InvalidCommandInput(msg: String): Throwable("Invalid input: $msg")

/**
 * A command input, used to interact with an [Interactable].
 */
data class CommandInput(
    val verb: Verb,
    val subject: String,
    val preposition: String?,
    val `object`: String?
) {
    companion object {
        fun parse(input: String): CommandInput {
            val p = input.split(" ")

            val verbId = p.getOrNull(0) ?: throw InvalidCommandInput("Your input is missing a verb.")
            
            val verb = Verb.parse(verbId)
            
            val subject = p.getOrNull(1) ?: throw InvalidCommandInput("Missing subject")
            val preposition = p.getOrNull(2)
            val `object` = p.getOrNull(3)

            return CommandInput(verb, subject, preposition, `object`)
        }
    }
}
