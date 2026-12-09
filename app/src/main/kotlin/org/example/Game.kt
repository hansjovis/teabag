package org.example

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

    fun item(name: String, build: Item.() -> Unit) {
        val item = Item(name)
        item.build()
        interactables[name] = item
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

    val player = Player()

    fun room(id: String, build: Room.() -> Unit) {
        val room = Room(id)
        room.build()
        rooms[id] = room
    }
    
    fun tell(message: String) {
        println(message)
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
        player.goto(rooms.getOrElse(roomId) {
            throw InvalidRoom(roomId)
        })
    }

    fun act(input: String) {
        player.location?.act(this, input)
    }
}