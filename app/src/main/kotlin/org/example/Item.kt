package org.example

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
    
    fun onPickup(actions: Actions) {
        commandHandlers[Pair(Verb.PICKUP, null)] = CommandHandler(Verb.PICKUP, null, actions)
    }
    
    fun onDrop(actions: Actions) {
        commandHandlers[Pair(Verb.DROP, null)] = CommandHandler(Verb.DROP, null, actions)
    }
}