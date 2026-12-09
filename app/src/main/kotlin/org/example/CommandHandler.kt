package org.example

typealias Actions = CommandHandler.(game: Game, `object`: Interactable?) -> Unit

class CommandHandler(
    val verb: Verb,
    val `object`: String? = null,
    val actions: Actions
) {
    fun execute(game: Game, `object`: Interactable?) {
        this.actions(game, `object`)
    }
}