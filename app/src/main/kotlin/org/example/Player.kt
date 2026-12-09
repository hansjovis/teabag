package org.example

class Player {
    var location: Room? = null
    val inventory = Inventory()

    fun goto(room: Room) {
        location = room
    }
    
    fun pickup(item: Item) {
        inventory.add(item)
    }
    
    fun drop(item: Item) {
        inventory.remove(item)
    }
    
    fun hasItem(itemName: String): Boolean {
        return inventory.has(itemName)
    }
    
    fun getItem(itemName: String?): Item? {
        if (itemName == null)
            return null
        return inventory.get(itemName)
    }
}