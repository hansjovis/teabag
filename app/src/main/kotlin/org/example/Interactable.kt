package org.example

/**
 * An [Interactable] is a thing in a [Room] that can be interacted with using [Command]s (e.g. opened, picked up, talked to).
 */
open class Interactable(val name: String) {
    var description: String = "Some thing."
    
    var onOpen: Open = Open { game, _ -> game.tell("You try to open the $name, but it does not budge.") }
    var onUse = mutableMapOf<String, Use>()

    fun doCommand(game: Game, verb: String, `object`: Interactable?) {
        val objectName = `object`?.name
        when(verb) {
            "open" -> onOpen.execute(game, `object`)
            "use" -> doUse(game, `object`)
        }
    }
    
    fun doUse(game: Game, `object`: Interactable?) {
        val defaultCommand = Use(`object`?.name) {
            game, obj ->
                // "You try to use the subject on the object" when object exists, else just "You try to use subject".
                game.tell("You try to use the $name${if (obj?.name == null) "" else " on the ${obj.name}"}, but it fails.")
        }
        val command = onUse.getOrDefault(`object`?.name, defaultCommand)
        
        command.execute(game, `object`)
    }

    fun whenOpening(actions: Actions) {
        onOpen = Open(actions)
    }
    
    fun whenUsedOn(`object`: String, actions: Actions) {
        onUse[`object`] = Use(`object`, actions)
    }
}