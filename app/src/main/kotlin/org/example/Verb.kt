package org.example

/**
 * Something that the [Player] can do to/with an [Interactable].
 */
enum class Verb {
    OPEN,
    EAT,
    PICKUP,
    DROP,
    USE;
    
    override fun toString(): String = this.name.lowercase()
    
    companion object {
        fun parse(value: String): Verb {
            val normalized = value.uppercase()
            try {
                return Verb.valueOf(normalized)
            } catch (exception: IllegalArgumentException) {
                throw IllegalArgumentException("$value is not a valid verb, choose one of ${Verb.entries.joinToString(", ")}.")
            }
        }
    }
}