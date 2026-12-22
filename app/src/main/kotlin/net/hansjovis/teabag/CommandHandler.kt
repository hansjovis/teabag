package net.hansjovis.teabag

/**
 * Tell the player something. For example the result of an interaction.
 */
typealias Tell = (message: String) -> Boolean

/**
 * Actions run by a [CommandHandler], with the handler as the receiver.
 */
typealias Actions = CommandHandler.(game: Game, obj: Interactable?, tell: Tell) -> Unit

/**
 * Associates a [Command] with [Actions] to execute.
 *
 * @param command The command that should trigger the actions.
 * @param actions The actions to run when this handler is executed.
 */
class CommandHandler(
    val command: Command,
    val actions: Actions,
) {
    /**
     * Run this handler's actions.
     *
     * @param game The game in which the command is being executed.
     * @param object The interactable supplied as the command's object, or `null`.
     */
    fun execute(
        game: Game,
        obj: Interactable?,
    ): List<String> {
        var messages = mutableListOf<String>()
        val tell: Tell = { message -> messages.add(message) }
        this.actions(game, obj, tell)
        return messages
    }
}
