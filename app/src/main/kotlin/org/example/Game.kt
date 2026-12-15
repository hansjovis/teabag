package org.example

/**
 * Thrown when a room cannot be found in a game's room registry.
 *
 * @param roomId The identifier of the room that was not found.
 */
class InvalidRoom(roomId: String): Throwable("Invalid room: $roomId")

/**
 * A game world containing rooms and the player who explores them.
 *
 * @param name The name of the game.
 */
class Game(val name: String) {
    /**
     * The rooms in this game, keyed by their identifiers.
     */
    val rooms = mutableMapOf<String, Room>()

    /**
     * The player character in this game.
     */
    val player = Player()
    
    /**
     * The room the player is currently in, or `null` if they have no location.
     */
    val currentRoom: Room?
        get() = player.location

    /**
     * Create and register a room.
     *
     * A previously registered room with the same identifier is replaced.
     *
     * @param id The identifier used to register the room.
     * @param build Configuration applied to the new room.
     */
    fun room(id: String, build: Room.() -> Unit) {
        val room = Room(id)
        room.build()
        rooms[id] = room
    }
    
    /**
     * Print a message to the standard output.
     *
     * @param message The message to print.
     */
    fun tell(message: String) {
        println(message)
    }
    
    /**
     * Move the player to a registered room.
     *
     * @param roomId The identifier of the room to enter.
     * @throws InvalidRoom If no room is registered with that identifier.
     */
    fun goto(roomId: String) {
        player.goto(rooms.getOrElse(roomId) {
            throw InvalidRoom(roomId)
        })
    }
    
    /**
     * Remove an item from the player's inventory and place it in the current room.
     *
     * @param item The item to drop.
     * @throws ItemNotInInventory If the player's inventory does not contain the item.
     */
    fun drop(item: Item) {
        player.drop(item)
        currentRoom?.interactables[item.name] = item
    }
    
    /**
     * Pick up an item, removing it from the current room when one is set.
     *
     * @param item The item to add to the player's inventory.
     * @throws ItemNotFoundInRoom If the current room does not contain the item.
     */
    fun pickup(item: Item) {
        currentRoom?.removeItem(item)
        player.pickup(item)
    }

    /**
     * Execute an input in the player's current room, if they have one.
     *
     * @param input The parsed command to execute.
     * @throws InvalidInput If the command's subject cannot be found in the room or inventory.
     */
    fun act(input: Input) {
        currentRoom?.act(this, input)
    }
}