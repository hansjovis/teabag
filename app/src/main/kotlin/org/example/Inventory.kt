package org.example

class Inventory {
    private val items = mutableListOf<Item>()
    
    fun add(item: Item) {
        items.add(item)
    }
    
    fun remove(item: Item) {
        items.removeIf { it.name == item.name }
    }
    
    fun has(item: Item): Boolean {
        return items.any { it.name == item.name }
    }
    
    fun has(itemName: String): Boolean {
        return items.any { it.name == itemName }
    }
    
    fun get(itemName: String): Item? {
        return items.find { it.name == itemName }
    }
}