package net.hansjovis.teabag

fun runGame(game: Game) {
    while (true) {
        println()
        print("""
            === ${game.currentRoom.name} ===
            ${game.currentRoom.describe()}
            
            What do you want to do?
        """.trimIndent())
        println()
        print("> ")

        try {
            var input = readln()
            val outputs = game.act(CommandInput.parse(input))
            println()
            for (output in outputs) {
                println("< $output")
            }
        } catch (exception: Throwable) {
            println(exception.message)
        }
    }
}

fun createGame(): Game {
    val game = Game("The Haunted Manor.")

    game.room("Front of the manor") {
        description {
            "You are standing in front of a large manor. " + 
            "A mighty wooden door provides access to the building. " +
            if (contains("key")) "There's a golden key in the dirt." else ""
        }

        interactable("door") {
            description { "A big heavy wooden front door, it's locked." }

            onOpen { game, _, tell ->
                if (this@interactable.hasFlag("unlocked")) {
                    tell("You open the door of the manor and go inside.")
                    game.movePlayerTo("Manor Hallway")
                } else {
                    tell("You try to open the door, but it's locked.")
                }
            }
        }

        item("key") {
            description { "A large golden key." }

            onUse("door") { game, door, tell ->
                tell("You use the key on the door.")
                tell("The front door unlocks.")
                door?.setFlag("unlocked")
            }
        }
    }

    game.room("Manor Hallway") {
        description { "A gigantic hallway." }
    }

    game.movePlayerTo("Front of the manor")
    
    return game
}

fun main() {
    val game = createGame()
    runGame(game)
}
