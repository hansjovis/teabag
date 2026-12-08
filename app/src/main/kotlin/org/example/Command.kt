package org.example

typealias Actions = Command.(game: Game, `object`: Interactable?) -> Unit

abstract class Command(val actions: Actions) {
    abstract val verb: String
    
    fun execute(game: Game, `object`: Interactable?) {
        this.actions(game, `object`)
    }
}

class Open(actions: Actions): Command(actions) {
    override val verb = "open"
}

class Use(val item: String?, actions: Actions): Command(actions) {
    override val verb = "use"
}