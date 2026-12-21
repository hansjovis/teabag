package net.hansjovis.teabag

/**
 * Thrown when an item is removed from an inventory that does not contain it.
 *
 * @param item The item that was not present.
 */
class ItemNotInInventory(item: Item): Throwable("Inventory does not contain ${item.name}.")

/**
 * A collection of items carried by a player.
 */
class Inventory: Iterable<Item> {
    private val items = mutableListOf<Item>()
    
    /**
     * Add an item to this inventory.
     *
     * @param item The item to add.
     */
    fun add(item: Item) {
        items.add(item)
    }
    
    /**
     * Remove items with the given item's name from this inventory.
     *
     * @param item The item whose name identifies the items to remove.
     * @throws ItemNotInInventory If this inventory contains no item with the given name.
     */
    fun remove(item: Item) {
        if (!has(item))
            throw ItemNotInInventory(item)
        items.removeIf { it.name == item.name }
    }
    
    /**
     * Check whether this inventory contains an item with the same name as the given item.
     *
     * @param item The item whose name to look for.
     * @return `true` if an item with that name is present.
     */
    fun has(item: Item): Boolean {
        return items.any { it.name == item.name }
    }
    
    /**
     * Check whether this inventory contains an item with the given name.
     *
     * @param itemName The item name to look for.
     * @return `true` if an item with that name is present.
     */
    fun has(itemName: String): Boolean {
        return items.any { it.name == itemName }
    }
    
    /**
     * Find the first item in this inventory with the given name.
     *
     * @param itemName The item name to look for.
     * @return The first matching item, or `null` if no item has that name.
     */
    fun get(itemName: String): Item? {
        return items.find { it.name == itemName }
    }
    
    override fun iterator(): Iterator<Item> {
        return items.iterator()
    }
}