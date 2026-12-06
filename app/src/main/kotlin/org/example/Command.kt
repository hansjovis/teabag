package org.example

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

class Use(val item: String?): Command() {
    override val verb = "use"
}