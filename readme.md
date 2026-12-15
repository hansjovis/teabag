# Teabag
Teabag is a Kotlin-based framework for creating Text-based Adventure Games.

It's mostly a hobby project to get more familiar with Kotlin as a programming language.

It's still very much a work-in-progress.

## Concepts

### Rooms
The core of the framework consists of the concept of a **Room**. This represents a scene or area within the game.

Whenever the player enters a room, or after interacting with it, the room and its contents are described to the player. This description is not static, but can change based on the room's current state and the [Interactables](#interactables) within it. For example, after an item has been picked up by the player, it is no longer in the room and should thus not described to the player anymore.

### Interactables
Each room can contain a number of objects, items, characters and other things that the player can interact with. For example a door that can be opened, a key that can be picked up and used on the door, or a wizard that can be talked to. In game code this is called an **Interactable**.

#### Flags
The state of an Interactable can be saved in **Flags**.

A Flag is a simple boolean, saved under a string key. An example would be an `"unlocked"`-flag, defined on a chest Interactable, that represents whether the chest is currently unlocked. After the player used a key on the locked chest, the flag could be set, indicating that the chest can be opened in a subsequent interaction.

### Commands and Command Handlers
The player can interact with the interactables by means of command inputs.

Players should enter commands in this shape:
```
[verb] [subject] [preposition] [object]
```
or:
```
[verb] [subject]
```
Where `subject` and `object` are interactables.

An example command would be:
```
Use key on door
```
This would "use" the _key_ item on the _door_ interactable.

Whenever an input is entered, the game:
1. tries to find the subject and object in the current room and in the player's inventory
2. checks whether the subject has a **Command Handler** defined (for the object, when given)
3. executes the Action Function of the Command Handler.

For example, when using the `use key on door` command, the game could:
1. find the _key_ in the player's inventory
2. find the _door_ in the current room
3. find the Command Handler for the combination of _use_ verb and _door_ interactable on the _key_ item.
4. execute the Command Handler's Action Function, adding an "unlocked" flag to the _door_.

**Note**: The preposition does not impact the command (yet). E.g. `use key in door` has the same effect as `use key on door`.

## Action Functions
If a command succeeds, its Command Handler's actions are executed. These actions come in the form of a lambda function, to provide the most flexibility in how a command's consequences are handled.

## Game
A game is a collection of rooms and their interactables.

## Building a game
The most practicale way to build a game is using the provided builder API.

For example:
```kt
fun createGame(): Game {
    // Create a new Game object.
    val game = Game("The Haunted Manor.")

    // Build a room named "Front of the manor".
    game.room("Front of the manor") {
        // A description of the room. The key is only described if it's inside of the room (and the player has not picked it up yet).
        description {
            "You are standing in front of a large manor. " + 
            "A mighty wooden door provides access to the building. " +
            if (contains("key")) "There's a golden key in the dirt." else ""
        }

        // Add a door to the room.
        interactable("door") {
            description { "A big heavy wooden front door, it's locked." }

            // Define a command handler for the "open" verb. E.g. "open door".
            onOpen { game, _ ->
                if (this@interactable.hasFlag("unlocked")) {
                    game.tell("You open the door of the manor and go inside.")
                    game.goto("Manor Hallway")
                } else {
                    game.tell("You try to open the door, but it's locked.")
                }
            }
        }

        // Add an item to the room. An item is an interactable with "pickup" and "drop" command handlers already defined.
        item("key") {
            description { "A large golden key." }

            onUse("door") { game, door ->
                game.tell("The front door unlocks.")
                door?.setFlag("unlocked")
            }
        }
    }

    game.room("Manor Hallway") {
        description { "A gigantic hallway." }
    }

    game.goto("Front of the manor")
    
    return game
}
```