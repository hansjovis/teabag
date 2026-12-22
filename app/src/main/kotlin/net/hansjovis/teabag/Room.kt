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
class Room(name: String) : Interactable(name), Iterable<Interactable> {
    /**
     * The interactables in this room, keyed by their names.
     *
     * This includes items as well as other objects, such as doors or statues.
     */
    val interactables = mutableMapOf<String, Interactable>()

    init {
        description { "A non-descript room." }
    }

    fun direction(
        name: String,
        build: Interactable.() -> Unit,
    ) {
        val interactable = Interactable(name)
        interactable.build()
        interactables[name] = interactable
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
     * Add an item to this room.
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
     * Find an interactable by name in this room.
     *
     * @param name The name of the interactable to find.
     * @return The matching interactable, or `null` if it is not in this room.
     */
    private fun findInteractable(name: String?): Interactable? {
        return if (name == this.name) this else interactables[name]
    }

    /**
     * Resolve and execute an action described by the player's input.
     *
     * The subject and optional object are looked up first in this room and then in
     * the player's inventory. The subject must be found in one of those locations.
     *
     * @param game The game in which the action is performed.
     * @param input The parsed command to execute.
     * @throws InvalidCommand If the subject is not in this room or the player's inventory.
     */
    fun act(
        game: Game,
        input: Command,
    ): List<String> {
        @Suppress("DestructuringDeclarationWithTooManyEntries")
            val (verb, subject, preposition, `object`) = input

        val subj = findInteractable(subject) ?: game.player.getItem(subject)
        val obj = findInteractable(`object`) ?: game.player.getItem(`object`)

        if (subj == null) {
            throw InvalidCommand("There is no $subject in this room or in your inventory.")
        }

        if (interactables[`object`] == null && `object` != null) {
            throw InvalidCommand("There is no $`object` in this room or in your inventory.")
        }

        return subj.doCommand(game, input, obj)
    }
}
