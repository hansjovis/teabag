package org.example

fun runGame(game: Game) {
    while (true) {
        println()
        println("=== ${game.currentRoom?.name} ===")
        println(game.currentRoom?.description)
        println()
        println("What do you want to do?")
        print("> ")
        
        try {
            var input = readln()
            println()
            game.act(input)
        } catch(exception: Throwable) {
            println(exception.message)
        }
    }
}

fun main() {
    val game = Game("The Haunted Manor.")
    
    game.room("Front of the manor") {
        description = "You are standing in front of a large manor.\nThere is a mighty door in front of you.\nA large golden key lies on the floor."
        
        interactable("door") {
            description = "A big heavy wooden front door."

            whenOpening {
                checkFlag("manor front door open", "You try to open the door, but it's locked.")
                tell("You open the door of the manor and go inside.")
                goto("Manor Hallway")
            }
        }
        
        interactable("key") {
            description = "A large golden key."
            
            whenUsedOn("door") {
                tell("The front door unlocks.")
                setFlag("manor front door open")
            }
        }
    }

    game.room("Manor Hallway") {
        description = "A gigantic hallway."
    }

    game.goto("Front of the manor")
    
    runGame(game)
}
