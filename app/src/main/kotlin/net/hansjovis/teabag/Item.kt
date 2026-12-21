package net.hansjovis.teabag

/**
 * An [Item] is an [Interactable] that can be picked up and dropped.
 */
class Item(name: String) : Interactable(name) {
    init {
        onPickup {
                game, _, tell ->
            game.pickup(this@Item)
            tell("You picked up the $name")
        }
        onDrop {
                game, _, tell ->
            game.drop(this@Item)
            tell("You dropped the $name.")
        }
    }

    /**
     * Overwrite this item's default pickup actions.
     *
     * **Note**: You have to explicitly (re)add the `game.pickup(this@Item)` action
     * if you want to add the item to the player's inventory.
     */
    fun onPickup(actions: Actions) {
        on(Verb.PICKUP, null, null, actions)
    }

    /**
     * Overwrite this item's default drop actions.
     *
     * **Note**: You have to explicitly (re)add the `game.drop(this@Item)` action
     * if you want to drop the item from the player's inventory.
     */
    fun onDrop(actions: Actions) {
        on(Verb.DROP, null, null, actions)
    }
}
