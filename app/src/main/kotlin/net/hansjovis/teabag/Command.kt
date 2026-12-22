package net.hansjovis.teabag

/**
 * Exception thrown when the entered command input is invalid.
 */
class InvalidCommand(msg: String) : Throwable("Invalid input: $msg")

/**
 * A command input, used to interact with an [Interactable].
 */
data class Command(
    val verb: Verb,
    val subject: String,
    val preposition: String?,
    val `object`: String?,
) {
    init {
        if (`object` == null) {
            require(preposition == null) {
                "Command should have no preposition when object is null, " + 
                        "but the command was \"$verb $subject $preposition $`object`\""
            }
        }
    }

    companion object {
        const val VERB_INDEX = 0
        const val SUBJECT_INDEX = 1
        const val PREPOSITION_INDEX = 2
        const val OBJECT_INDEX = 3

        fun parse(input: String): Command {
            val p = input.split(" ")

            val verbId = p.getOrNull(VERB_INDEX) ?: throw InvalidCommand("Your input is missing a verb.")

            val verb = Verb.parse(verbId)

            val subject = p.getOrNull(SUBJECT_INDEX) ?: throw InvalidCommand("Missing subject")
            val preposition = p.getOrNull(PREPOSITION_INDEX)
            val obj = p.getOrNull(OBJECT_INDEX)

            return Command(verb, subject, preposition, obj)
        }
    }

    override fun toString(): String {
        if (`object` != null) {
            return "${verb.name.lowercase()} $subject $preposition $`object`"
        }
        return "${verb.name.lowercase()} $subject"
    }
}
