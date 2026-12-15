package org.example

/**
 * Actions run by a [CommandHandler], with the handler as the receiver.
 */
typealias Actions = CommandHandler.(game: Game, `object`: Interactable?) -> Unit

/**
 * Associates a verb and optional object name with actions to execute.
 *
 * @param verb The verb that triggers this handler.
 * @param object The object name required to match this handler, or `null` if no object is required.
 * @param actions The actions to run when this handler is executed.
 */
class CommandHandler(
    val verb: Verb,
    val `object`: String? = null,
    val actions: Actions
) {
    /**
     * Run this handler's actions.
     *
     * @param game The game in which the command is being executed.
     * @param object The interactable supplied as the command's object, or `null`.
     */
    fun execute(game: Game, `object`: Interactable?) {
        this.actions(game, `object`)
    }
}