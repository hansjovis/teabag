package org.example

typealias Object = String

/**
 * An [Interactable] is a thing in a [Room] that can be interacted with using a [Verb] (e.g. opened, picked up, talked to).
 */
open class Interactable(val name: String) {
    var description: String = "Some thing."

    var commandHandlers = mutableMapOf<Pair<Verb, Object?>, CommandHandler>()

    fun doCommand(game: Game, verb: Verb, `object`: Interactable?) {
        val objectName = `object`?.name

        val defaultHandler = CommandHandler(verb, objectName) {
            game, obj -> game.tell("You try to $verb the $name, but it does not work.")
        }

        val handler = commandHandlers.getOrDefault(Pair(verb, objectName), defaultHandler)
        handler.execute(game, `object`)
    }

    fun on(verb: Verb, `object`: String? = null, actions: Actions) {
        commandHandlers[Pair(verb, `object`)] = CommandHandler(verb, `object`, actions)
    }
    
    fun on(verbId: String, `object`: String? = null, actions: Actions) {
        val verb = Verb.parse(verbId)
        commandHandlers[Pair(verb, `object`)] = CommandHandler(verb, `object`, actions)
    }
}

fun Interactable.onOpen(`object`: String? = null, actions: Actions) {
    commandHandlers[Pair(Verb.OPEN, `object`)] = CommandHandler(Verb.OPEN, `object`, actions)
}

fun Interactable.onUse(`object`: String? = null, actions: Actions) {
    commandHandlers[Pair(Verb.USE, `object`)] = CommandHandler(Verb.USE, `object`, actions)
}