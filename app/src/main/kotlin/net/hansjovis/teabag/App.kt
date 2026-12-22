package net.hansjovis.teabag

/**
 * Simple CLI runner of the game.
 *
 * Input and output goes through the command line.
 *
 * @param game The game to run.
 */
fun runGame(game: Game) {
    while (true) {
        println()
        print(
            """
            === ${game.currentRoom.name} ===
            ${game.currentRoom.describe()}
            
            What do you want to do?
            """.trimIndent(),
        )
        println()
        print("> ")

        try {
            var input = readln()
            val outputs = game.act(Command.parse(input))
            println()
            for (output in outputs) {
                println("< $output")
            }
        } catch (
            @Suppress("TooGenericExceptionCaught")
            exception: Throwable,
        ) {
            println(exception.message)
        }
    }
}

fun createGame(): Game {
    val game = Game("The Haunted Manor.")

    game.room("yard") {
        description {
            "You are standing in front of a large manor. " +
                "A mighty wooden door provides access to the building. " +
                "To the east is a spooky graveyard. "
        }

        direction("east") {
            onTravel { game, direction, tell ->
                tell("You are traveling east, to the graveyard.")
                game.movePlayerTo("graveyard")
            }
        }

        interactable("door") {
            description { "a big heavy wooden front door, it's locked" }

            onOpen { game, _, tell ->
                if (this@interactable.hasFlag("unlocked")) {
                    tell("You open the door of the manor and go inside.")
                    game.movePlayerTo("hallway")
                } else {
                    tell("You try to open the door, but it's locked.")
                }
            }
        }
        
        on("eat") { game, _, tell ->
            tell("You bend over and eat some of the grass from the yard, but it's not very tasty.")
        }
    }

    game.room("hallway") {
        description { "A gigantic hallway." }
    }

    game.room("graveyard") {
        description {
            "A spooky graveyard. To the west is the front of the manor." +
                if (contains("key")) " There's a golden key in the dirt." else ""
        }

        direction("west") {
            onTravel { game, direction, tell ->
                tell("You are traveling west, to the front of the manor.")
                game.movePlayerTo("yard")
            }
        }

        item("key") {
            description { "a large golden key" }

            onUse("door") { game, door, tell ->
                tell("You use the key on the door.")
                tell("The front door unlocks.")
                door?.setFlag("unlocked")
            }
        }
    }

    game.movePlayerTo("yard")

    return game
}

fun main() {
    val game = createGame()
    runGame(game)
}
