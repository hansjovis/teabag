package net.hansjovis.teabag

/**
 * Something that the [Player] can do to/with an [Interactable].
 */
enum class Verb {
    OPEN,
    EAT,
    PICKUP,
    DROP,
    TRAVEL,
    USE,
    INVESTIGATE,
    ;

    override fun toString(): String = this.name.lowercase()

    companion object {
        /**
         * Parse's a string value to a [Verb].
         *
         * Note that parsing is case insensitive.
         */
        fun parse(value: String): Verb {
            val normalized = value.uppercase()
            try {
                return valueOf(normalized)
            } catch (exception: IllegalArgumentException) {
                throw IllegalArgumentException(
                    "$value is not a valid verb, choose one of ${entries.joinToString(", ")}.",
                    exception,
                )
            }
        }
    }
}
