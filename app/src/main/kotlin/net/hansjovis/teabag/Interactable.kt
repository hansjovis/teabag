package net.hansjovis.teabag

typealias Object = String

/**
 * An [Interactable] is a thing in a [Room] that can be interacted with using
 * a [Verb] (e.g. opened, picked up, talked to).
 */
open class Interactable(val name: String) {
    /** Command handlers registered for this interactable. */
    val commandHandlers = mutableMapOf<Command, CommandHandler>()

    /** Boolean flags recording this interactable's state. */
    val flags = mutableSetOf<String>()

    private var description: Interactable.() -> String = { "a non-descript object" }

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
     * The builder runs with this interactable as its receiver.
     *
     * @param build The builder that produces the interactable's description.
     */
    fun description(build: Interactable.() -> String) {
        description = build
    }

    /**
     * Execute the handler registered for a command.
     *
     * If no matching handler is registered, returns a failure message.
     *
     * @param game The [Game] in which the command is executed.
     * @param command The command describing the attempted interaction.
     * @param obj The [Interactable] used with the command, or `null`.
     */
    fun doCommand(
        game: Game,
        command: Command,
        obj: Interactable?,
    ): List<String> {
        val handler = commandHandlers[command]
        return handler?.execute(game, obj) ?: listOf("You try to $command, but it fails.")
    }

    /**
     * Register actions to handle a verb and optional object.
     *
     * @param verb The [Verb] that triggers the actions.
     * @param preposition The preposition used with the object, or `null`.
     * @param obj The object name that triggers the actions, or `null`.
     * @param actions The actions to execute when the command matches.
     */
    fun on(
        verb: Verb,
        preposition: String? = null,
        obj: String? = null,
        actions: Actions,
    ) {
        val prep = if (obj == null) null else preposition
        val command = Command(verb, name, prep, obj)
        commandHandlers[command] = CommandHandler(command, actions)
    }

    /**
     * Register actions to handle a verb identified by a string.
     *
     * @param verbId The string representation of the [Verb] that triggers the actions.
     * @param preposition The preposition used with the object, or `null`.
     * @param obj The object name that triggers the actions, or `null`.
     * @param actions The actions to execute when the command matches.
     */
    fun on(
        verbId: String,
        preposition: String? = null,
        obj: String? = null,
        actions: Actions,
    ) {
        val verb = Verb.parse(verbId)
        on(verb, preposition, obj, actions)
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
 * @param obj The object name that triggers the actions, or `null`.
 * @param actions The actions to execute when the open command matches.
 */
fun Interactable.onOpen(
    obj: String? = null,
    actions: Actions,
) = on(Verb.OPEN, "with", obj, actions)

/**
 * Register actions to handle the [Verb.USE] verb for this [Interactable].
 *
 * @param obj The object name that triggers the actions, or `null`.
 * @param actions The actions to execute when the use command matches.
 */
fun Interactable.onUse(
    obj: String? = null,
    actions: Actions,
) = on(Verb.USE, "on", obj, actions)

/**
 * Register actions to handle the [Verb.INVESTIGATE] verb for this [Interactable].
 *
 * @param obj The object name that triggers the actions, or `null`.
 * @param actions The actions to execute when the investigate command matches.
 */
fun Interactable.onInvestigate(
    obj: String? = null,
    actions: Actions,
) = on(Verb.INVESTIGATE, "with", obj, actions)

/**
 * Register actions to handle the [Verb.TRAVEL] verb for this [Interactable].
 *
 * @param obj The object name that triggers the actions, or `null`.
 * @param actions The actions to execute when the go command matches.
 */
fun Interactable.onTravel(
    obj: String? = null,
    actions: Actions,
) = on(Verb.TRAVEL, "by", obj, actions)
