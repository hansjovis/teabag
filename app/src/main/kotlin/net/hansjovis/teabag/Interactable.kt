package net.hansjovis.teabag

typealias Object = String

/**
 * An [Interactable] is a thing in a [Room] that can be interacted with using a [Verb] (e.g. opened, picked up, talked to).
 */
open class Interactable(val name: String) {
    var commandHandlers = mutableMapOf<Pair<Verb, Object?>, CommandHandler>()

    val flags = mutableSetOf<String>()

    private var description: Interactable.() -> String = { "A non-descript room." }

    /**
     * Build and return this interactable's description.
     *
     * @return The text produced by the configured description builder.
     */
    fun describe(): String {
        return description()
    }

    /**
     * Configure how this interactable's description is built.
     *
     * The builder runs with this room as its receiver.
     *
     * @param build The builder that produces the room description.
     */
    fun description(build: Interactable.() -> String) {
        description = build
    }

    /**
     * Execute the command handler for a verb and optional object.
     *
     * If no matching handler is registered, attempts the command using a default handler.
     *
     * @param game The [Game] in which the command is executed.
     * @param verb The [Verb] describing the attempted interaction.
     * @param object The [Interactable] used with the verb, or `null`.
     */
    fun doCommand(
        game: Game,
        verb: Verb,
        `object`: Interactable?,
    ): List<String> {
        val objectName = `object`?.name

        val defaultHandler =
            CommandHandler(verb, objectName) {
                    game, obj, tell ->
                tell("You try to $verb the $name, but it does not work.")
            }

        val handler = commandHandlers.getOrDefault(Pair(verb, objectName), defaultHandler)
        return handler.execute(game, `object`)
    }

    /**
     * Register actions to handle a verb and optional object.
     *
     * @param verb The [Verb] that triggers the actions.
     * @param object The object name that triggers the actions, or `null`.
     * @param actions The actions to execute when the command matches.
     */
    fun on(
        verb: Verb,
        `object`: String? = null,
        actions: Actions,
    ) {
        commandHandlers[Pair(verb, `object`)] = CommandHandler(verb, `object`, actions)
    }

    /**
     * Register actions to handle a verb identified by a string.
     *
     * @param verbId The string representation of the [Verb] that triggers the actions.
     * @param object The object name that triggers the actions, or `null`.
     * @param actions The actions to execute when the command matches.
     */
    fun on(
        verbId: String,
        `object`: String? = null,
        actions: Actions,
    ) {
        val verb = Verb.parse(verbId)
        commandHandlers[Pair(verb, `object`)] = CommandHandler(verb, `object`, actions)
    }

    /**
     * Set a boolean flag on this [Interactable].
     *
     * Useful for saving the state of this [Interactable] after interaction by the player.
     *
     * @param flag The name of the flag to set.
     * @param value The value to set the flag to.
     */
    fun setFlag(
        flag: String,
        value: Boolean,
    ) {
        if (value) {
            flags.add(flag)
        } else {
            flags.remove(flag)
        }
    }

    /**
     * Set a boolean flag on this [Interactable] to `true`.
     *
     * Useful for saving the state of this [Interactable] after interaction by the player.
     *
     * @param flag The name of the flag to set.
     */
    fun setFlag(flag: String) = setFlag(flag, true)

    /**
     * Remove a boolean flag from this [Interactable].
     *
     * @param flag The name of the flag to remove.
     */
    fun removeFlag(flag: String) = setFlag(flag, false)

    /**
     * Check whether this [Interactable] has a boolean flag set.
     *
     * @param flag The name of the flag to check.
     * @return `true` if the flag is set; `false` otherwise.
     */
    fun hasFlag(flag: String): Boolean {
        return flags.contains(flag)
    }
}

/**
 * Register actions to handle the [Verb.OPEN] verb for this [Interactable].
 *
 * @param object The object name that triggers the actions, or `null`.
 * @param actions The actions to execute when the open command matches.
 */
fun Interactable.onOpen(
    `object`: String? = null,
    actions: Actions,
) {
    commandHandlers[Pair(Verb.OPEN, `object`)] = CommandHandler(Verb.OPEN, `object`, actions)
}

/**
 * Register actions to handle the [Verb.USE] verb for this [Interactable].
 *
 * @param object The object name that triggers the actions, or `null`.
 * @param actions The actions to execute when the use command matches.
 */
fun Interactable.onUse(
    `object`: String? = null,
    actions: Actions,
) {
    commandHandlers[Pair(Verb.USE, `object`)] = CommandHandler(Verb.USE, `object`, actions)
}
