package org.example

class Player {
    var location: Room? = null
    val inventory = Inventory()

    fun goto(room: Room) {
        location = room
    }
}