package org.example

fun main() {
    val game = Game("The Haunted Manor.")
    
    game.room("manor front") {
        name = "In front of the Manor."
        description = "You are standing in front of a large manor. There is a mighty door in front of you."
        
        fixture("door") {
            name = "door"
            description = "A big heavy wooden front door to the manor."
        }

        whenUsing("skeleton key").on("door") {
            tell("The door opens!")
            setFlag("manor front door open", true)
        }

        whenOpening("door") {
            checkFlag("manor front door open")
            tell("You open the door of the manor and go inside.")
            goto("manor hallway")
        }
    }

    game.room("manor hallway") {
        name = "The hallway of the Manor."
        description = "A gigantic hallway."
    }
    
    // Start the game by going to the first room.
    game.goto("manor front")
}
