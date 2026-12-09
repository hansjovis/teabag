package org.example

fun runGame(game: Game) {
    while (true) {
        println()
        println("=== ${game.player.location?.name} ===")
        println(game.player.location?.description)
        println()
        println("What do you want to do?")
        print("> ")

        try {
            var input = readln()
            println()
            game.act(Input.parse(input))
        } catch (exception: Throwable) {
            println(exception.message)
        }
    }
}

fun createGame(): Game {
    val game = Game("The Haunted Manor.")

    game.room("Front of the manor") {
        description =
            "You are standing in front of a large manor.\nThere is a mighty door in front of you.\nA large golden key lies on the floor."

        interactable("door") {
            description = "A big heavy wooden front door."

            onOpen { game, _ ->
                if (game.hasFlag("manor front door unlocked")) {
                    game.tell("You open the door of the manor and go inside.")
                    game.goto("Manor Hallway")
                } else {
                    game.tell("You try to open the door, but it's locked.")
                }
            }
        }

        item("key") {
            description = "A large golden key."

            onUse("door") { game, _ ->
                game.tell("The front door unlocks.")
                game.setFlag("manor front door unlocked", true)
            }
        }
    }

    game.room("Manor Hallway") {
        description = "A gigantic hallway."
    }

    game.goto("Front of the manor")
    
    return game
}

fun main() {
    val game = createGame()
    runGame(game)
}
