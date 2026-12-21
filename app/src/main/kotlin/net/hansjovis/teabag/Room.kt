package net.hansjovis.teabag

/**
 * Thrown when an [Item] cannot be found in a [Room] that it is being removed from.
 *
 * @param item The item that was not present in the room.
 */
class ItemNotFoundInRoom(item: Item) : Throwable("${item.name} is not in this room.")

/**
 * A location in a game containing interactable objects and items.
 *
 * @param name The name used to identify this room.
 */
class Room(val name: String) : Iterable<Interactable> {
    /**
     * The interactables in this room, keyed by their names.
     *
     * This includes items as well as other objects, such as doors or statues.
     */
    val interactables = mutableMapOf<String, Interactable>()

    val commandHandlers = mutableMapOf<Pair<Verb, Object?>, CommandHandler>()

    private var description: Room.() -> String = { "A non-descript room." }

    /**
     * Build and return this room's description.
     *
     * @return The text produced by the configured description builder.
     */
    fun describe(): String {
        return description()
    }

    /**
     * Configure how this room's description is built.
     *
     * The builder runs with this room as its receiver.
     *
     * @param build The builder that produces the room description.
     */
    fun description(build: Room.() -> String) {
        description = build
    }

    /**
     * Create and register an [Interactable] in this room.
     *
     * An existing interactable with the same name is replaced.
     *
     * @param name The name used to identify the interactable.
     * @param build Configuration applied to the new interactable.
     */
    fun interactable(
        name: String,
        build: Interactable.() -> Unit,
    ) {
        val interactable = Interactable(name)
        interactable.build()
        interactables[name] = interactable
    }

    override fun iterator(): MutableIterator<Interactable> = interactables.values.iterator()

    /**
     * Check whether this room contains an interactable with the given name.
     *
     * @param interactableName The name to look up.
     * @return `true` if an interactable with that name is present.
     */
    fun contains(interactableName: String): Boolean = interactables.containsKey(interactableName)

    /**
     * Remove an item from this room.
     *
     * @param item The item to remove.
     * @throws ItemNotFoundInRoom If the room does not contain an interactable with the item's name.
     */
    fun removeItem(item: Item) {
        if (!contains(item.name)) {
            throw ItemNotFoundInRoom(item)
        }
        interactables.remove(item.name)
    }

    /**
     * Adds an item to this room.
     *
     * @param item The item to add.
     */
    fun addItem(item: Item) {
        interactables[item.name] = item
    }

    /**
     * Create and register an [Item] in this room.
     *
     * An existing interactable with the same name is replaced.
     *
     * @param name The name used to identify the item.
     * @param build Configuration applied to the new item.
     */
    fun item(
        name: String,
        build: Item.() -> Unit,
    ) {
        val item = Item(name)
        item.build()
        interactables[name] = item
    }

    /**
     * Register actions to handle the [Verb.OPEN] verb for this [Room].
     *
     * @param direction The direction name that triggers the actions.
     * @param actions The actions to execute when the command matches.
     */
    fun onGo(
        direction: String,
        actions: Actions,
    ) {
        commandHandlers[Pair(Verb.GO, direction)] = CommandHandler(Verb.GO, direction, actions)
    }

    /**
     * Resolve and execute an action described by the player's input.
     *
     * The subject and optional object are looked up first in this room and then in
     * the player's inventory. The subject must be found in one of those locations.
     *
     * @param game The game in which the action is performed.
     * @param input The parsed command to execute.
     * @throws InvalidCommandInput If the subject is not in this room or the player's inventory.
     */
    fun act(
        game: Game,
        input: CommandInput,
    ): List<String> {
        @Suppress("DestructuringDeclarationWithTooManyEntries")
            val (verb, subject, preposition, `object`) = input

        val subj = interactables[subject] ?: game.player.getItem(subject)
        val obj = interactables[`object`] ?: game.player.getItem(`object`)

        // Try to resolve the command with the command handlers attached to this room first.
        if (commandHandlers.containsKey(Pair(verb, subject))) {
            val handler = commandHandlers[Pair(verb, subject)]
            return handler!!.execute(game, obj)
        }

        if (subj == null) {
            throw InvalidCommandInput("There is no $subject in this room or in your inventory.")
        }
        
        if (interactables[`object`] == null && `object` != null) {
            throw InvalidCommandInput("There is no $`object` in this room or in your inventory.")
        }

        return subj.doCommand(game, verb, obj)
    }
}
