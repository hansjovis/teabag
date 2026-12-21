package net.hansjovis.teabag

/**
 * Exception thrown when the entered command input is invalid.
 */
class InvalidCommandInput(msg: String) : Throwable("Invalid input: $msg")

/**
 * A command input, used to interact with an [Interactable].
 */
data class CommandInput(
    val verb: Verb,
    val subject: String,
    val preposition: String?,
    val `object`: String?,
) {
    companion object {
        const val VERB_INDEX = 0
        const val SUBJECT_INDEX = 1
        const val PREPOSITION_INDEX = 2
        const val OBJECT_INDEX = 3

        fun parse(input: String): CommandInput {
            val p = input.split(" ")

            val verbId = p.getOrNull(VERB_INDEX) ?: throw InvalidCommandInput("Your input is missing a verb.")

            val verb = Verb.parse(verbId)

            val subject = p.getOrNull(SUBJECT_INDEX) ?: throw InvalidCommandInput("Missing subject")
            val preposition = p.getOrNull(PREPOSITION_INDEX)
            val obj = p.getOrNull(OBJECT_INDEX)

            return CommandInput(verb, subject, preposition, obj)
        }
    }

    override fun toString(): String {
        if (`object` != null) {
            return "${verb.name.lowercase()} $subject $preposition $`object`"
        }
        return "${verb.name.lowercase()} $subject"
    }
}
