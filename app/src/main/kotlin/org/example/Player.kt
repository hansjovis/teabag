package org.example

/**
 * The player character, including their current location and inventory.
 */
class Player {
    /**
     * The room the player is currently in, or `null` if they have not entered a room.
     */
    var location: Room? = null

    /**
     * The items the player is carrying.
     */
    val inventory = Inventory()

    /**
     * Move the player to the given room.
     *
     * @param room The room to enter.
     */
    fun goto(room: Room) {
        location = room
    }
    
    /**
     * Add an item to the player's inventory.
     *
     * @param item The item to pick up.
     */
    fun pickup(item: Item) {
        inventory.add(item)
    }
    
    /**
     * Remove an item from the player's inventory.
     *
     * @param item The item to drop.
     * @throws ItemNotInInventory If the inventory does not contain the item.
     */
    fun drop(item: Item) {
        inventory.remove(item)
    }
    
    /**
     * Check whether the player has an item with the given name.
     *
     * @param itemName The name of the item to look for.
     * @return `true` if the inventory contains an item with that name.
     */
    fun hasItem(itemName: String): Boolean {
        return inventory.has(itemName)
    }
    
    /**
     * Find an item in the player's inventory by name.
     *
     * @param itemName The item name to look for, or `null`.
     * @return The matching item, or `null` if the name is `null` or no matching item is present.
     */
    fun getItem(itemName: String?): Item? {
        if (itemName == null)
            return null
        return inventory.get(itemName)
    }
}