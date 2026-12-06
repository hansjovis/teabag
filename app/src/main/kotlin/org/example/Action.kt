package org.example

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