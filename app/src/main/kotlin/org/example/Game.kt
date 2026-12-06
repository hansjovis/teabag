package org.example

import jdk.jfr.BooleanFlag

/**
 * A [Interactable] is a thing in a [Room] that can be interacted with using [Command]s (e.g. opened, picked up, talked to).
 */
class Interactable(val name: String) {
    var description: String = "Some thing."
    
    var onOpen: Open = Open().apply { tell("You try to open $name, but it does not budge.") }
    var onUse = mutableListOf<Use>()

    fun doCommand(game: Game, verb: String, `object`: Interactable?) {
        when(verb) {
            "open" -> onOpen.doActions(game, `object`)
            "use" -> onUse.find { it.item == `object`?.name }?.doActions(game, `object`)
        }
    }

    fun whenOpening(build: Command.() -> Unit) {
        val command = Open()
        command.build()
        onOpen = command
    }
    
    fun whenUsedOn(item: String, build: Command.() -> Unit) {
        val command = Use(item)
        command.build()
        onUse.add(command)
    }
}

abstract class Action {
    abstract fun `do`(game: Game, `object`: Interactable?)
}

class Tell(val message: String): Action() {
    override fun `do`(game: Game, `object`: Interactable?) {
        println(message)
    }
}

class SetFlag(val flag: String, val value: Boolean): Action() {
    override fun `do`(game: Game, `object`: Interactable?) {
        game.setFlag(flag, value)
    }
}

class FlagNotSet(message: String): Throwable(message)

class CheckFlag(val flag: String, val message: String): Action() {
    override fun `do`(game: Game, `object`: Interactable?) {
        if (!game.hasFlag(flag))
            throw FlagNotSet(message)
    }
}

class Goto(val roomId: String): Action() {
    override fun `do`(game: Game, `object`: Interactable?) {
        game.goto(roomId)
    }
}

abstract class Command {
    abstract val verb: String
    /**
     * The [Action]s that are the result of succesfully carrying out this command.
     */
    val actions = mutableListOf<Action>()
    
    fun doActions(game: Game, `object`: Interactable?) {
        actions.forEach { it.`do`(game, `object`) }
    }
    
    fun tell(message: String) {
        actions.add(Tell(message))
    }
    
    fun setFlag(flag: String, value: Boolean) {
        actions.add(SetFlag(flag, value))
    }
    
    fun setFlag(flag: String) = setFlag(flag, true)
    
    fun goto(room: String) {
        actions.add(Goto(room))
    }
    
    fun checkFlag(flag: String, messageOnFail: String) {
        actions.add(CheckFlag(flag, messageOnFail))
    }
}

class Open: Command() {
    override val verb = "open"
}

class Use(val item: String): Command() {
    override val verb = "use"
}

data class Input(
    val verb: String,
    val subject: String,
    val preposition: String?,
    val `object`: String?
) {
    companion object {
        val validVerbs = listOf("eat", "open", "use")

        fun parse(input: String): Input {
            val p = input.split(" ")

            val verb = p.getOrNull(0) ?: throw InvalidInput("Your input is missing a verb.")
            
            if(verb !in validVerbs)
                throw InvalidInput("Unknown verb \"$verb\", it should be one of [${validVerbs.joinToString(", ")}].")
            
            val subject = p.getOrNull(1) ?: throw InvalidInput("Missing subject")
            val preposition = p.getOrNull(2)
            val `object` = p.getOrNull(3)

            return Input(verb, subject, preposition, `object`)
        }
    }
}

class InvalidInput(msg: String): Throwable("Invalid input: $msg")

class Room(val name: String) {
    /**
     * A description of the room.
     */
    var description = "A nondescript room."

    /**
     * The things in this room that can be interacted with. E.g. a door or a statue.
     */
    val interactables = mutableMapOf<String, Interactable>()
    
    fun interactable(name: String, build: Interactable.() -> Unit) {
        val interactable = Interactable(name)
        interactable.build()
        interactables[name] = interactable
    }
    
    fun act(game: Game, input: String) {
        val (verb, subject, preposition, `object`) = Input.parse(input)
        
        val subj = interactables[subject]
        val obj = interactables[`object`]
        
        if (subj == null)
            throw InvalidInput("There is no $subject in this room or in your inventory.")

        subj.doCommand(game, verb, obj)
    }
}

class InvalidRoom(roomId: String): Throwable("Invalid room: $roomId")

class Game(val name: String) {
    val rooms = mutableMapOf<String, Room>()
    val flags = mutableSetOf<String>()

    var currentRoom: Room? = null

    fun room(id: String, build: Room.() -> Unit) {
        val room = Room(id)
        room.build()
        rooms[id] = room
    }
    
    fun setFlag(flag: String, value: Boolean) {
        if (value)
            flags.add(flag)
        else
            flags.remove(flag)
    }
    
    fun hasFlag(flag: String): Boolean {
        return flags.contains(flag)
    }
    
    fun goto(roomId: String) {
        currentRoom = rooms.getOrElse(roomId) {
            throw InvalidRoom(roomId)
        }
    }

    fun act(input: String) {
        currentRoom?.act(this, input)
    }
}