package org.example

/**
 * An [Item] is an [Interactable] that can be picked up and dropped.
 */
class Item(name: String): Interactable(name) {
    init {
        onPickup {
            game, _ -> 
                game.pickup(this@Item)
                game.tell("You picked up the $name")
        }
        onDrop {
            game, _ -> 
                game.drop(this@Item)
                game.tell("You dropped the $name.")
        }
    }
    
    /**
     * Overwrite this item's default pickup actions.
     * 
     * **Note**: You have to explicitly (re)add the `game.pickup(this@Item)` action if you want to add the item to the player's inventory.
     */
    fun onPickup(actions: Actions) {
        commandHandlers[Pair(Verb.PICKUP, null)] = CommandHandler(Verb.PICKUP, null, actions)
    }
    
    /**
     * Overwrite this item's default drop actions.
     * 
     * **Note**: You have to explicitly (re)add the `game.drop(this@Item)` action if you want to drop the item from the player's inventory.
     */
    fun onDrop(actions: Actions) {
        commandHandlers[Pair(Verb.DROP, null)] = CommandHandler(Verb.DROP, null, actions)
    }
}