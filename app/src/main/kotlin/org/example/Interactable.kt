package org.example

/**
 * An [Interactable] is a thing in a [Room] that can be interacted with using [Command]s (e.g. opened, picked up, talked to).
 */
class Interactable(val name: String) {
    var description: String = "Some thing."
    
    var onOpen: Open = Open().apply { tell("You try to open $name, but it does not budge.") }
    var onUse = mutableMapOf<String, Use>()

    fun doCommand(game: Game, verb: String, `object`: Interactable?) {
        val objectName = `object`?.name
        when(verb) {
            "open" -> onOpen.doActions(game, `object`)
            "use" -> doUse(game, `object`)
        }
    }
    
    fun doUse(game: Game, `object`: Interactable?) {
        val defaultCommand = Use(`object`?.name).apply {
            tell("You try to use $name, but it fails.")
        }
        val command = onUse.getOrDefault(`object`?.name, defaultCommand)
        
        command.doActions(game, `object`)
    }

    fun whenOpening(build: Command.() -> Unit) {
        val command = Open()
        command.build()
        onOpen = command
    }
    
    fun whenUsedOn(`object`: String, build: Command.() -> Unit) {
        val command = Use(`object`)
        command.build()
        onUse[`object`] = command
    }
}