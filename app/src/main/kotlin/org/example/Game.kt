package org.example

/**
 * A [Fixture] is a static thing in a [Room] that can be interacted with, but cannot be moved.
 */
class Fixture {
    var name: String = "Some thing."
    var description: String = "Some thing."
}

abstract class Action {
    abstract fun `do`(game: Game)
}

class Tell(val message: String): Action() {
    override fun `do`(game: Game) {
        println(message)
    }
}

class SetFlag(val flag: String, val value: Boolean): Action() {
    override fun `do`(game: Game) {
        game.setFlag(flag, value)
    }
}

class Goto(val roomId: String): Action() {
    override fun `do`(game: Game) {
        game.goto(roomId)
    }
}

abstract class Command {
    /**
     * The [Action]s that are the result of succesfully carrying out this command.
     */
    val actions = mutableListOf<Action>()
    /**
     * The flags that need to be set for this command to be carried out.
     */
    val flags = mutableListOf<String>()
    
    fun tell(message: String) {
        actions.add(Tell(message))
    }
    
    fun setFlag(flag: String, value: Boolean) {
        actions.add(SetFlag(flag, value))
    }
    
    fun goto(room: String) {
        actions.add(Goto(room))
    }
    
    fun checkFlag(flag: String) {
        flags.add(flag)
    }
}

class UseItem(val item: String): Command() {
    var fixture: String = ""
    fun on(fixture: String, use: Command.() -> Unit) {
        this.fixture = fixture
        // Add actions to this command.
        this.use()
    }
}

class OpenFixture(val fixture: String): Command()

class Room(val id: String) {
    /**
     * The name of the room.
     */
    var name = "A room."
    /**
     * A description of the room.
     */
    var description = "A nondescript room."
    
    val commands = mutableListOf<Command>()

    /**
     * The static things in this room that can be interacted with. E.g. a door or a statue.
     */
    val fixtures = mutableMapOf<String, Fixture>()
    
    fun fixture(id: String, build: Fixture.() -> Unit) {
        val fixture = Fixture()
        fixture.build()
        fixtures[id] = fixture
    }
    
    fun whenUsing(item: String) = UseItem(item)
    
    fun whenOpening(fixture: String, build: OpenFixture.() -> Unit) {
        
    }

    fun show() {
        println("=== $name ===")
        println(description)
    }
}

class InvalidRoom(roomId: String): Throwable("Invalid room: $roomId")

class Game(val name: String) {
    val rooms = mutableMapOf<String, Room>()
    val flags = mutableMapOf<String, Boolean>()

    fun room(id: String, build: Room.() -> Unit) {
        val room = Room(id)
        room.build()
        rooms[id] = room
    }
    
    fun setFlag(flag: String, value: Boolean) {
        flags[flag] = value
    }
    
    fun goto(roomId: String) {
        val room = rooms.getOrElse(roomId) {
            throw InvalidRoom(roomId)
        }
        room.show()
    }
}