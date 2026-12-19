package net.hansjovis.teabag

import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import kotlin.test.assertContains
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class GameTest {
    private lateinit var game: Game
    
    @BeforeEach
    fun setup() {
        game = Game("A Test Game")
    }
    
    @Test
    fun `a room can be added to the game`() {
        game.room("Room 1") {}

        assertEquals(1, game.rooms.size)
        assertContains(game.rooms, "Room 1")
    }
    
    @Test
    fun `the game's player can be moved to a different room`() {
        game.room("Room 1") {}
        game.room("Room 2") {}
        
        assertEquals(2, game.rooms.size)
        
        game.movePlayerTo("Room 1")
        assertEquals("Room 1", game.currentRoom.name)
        
        game.movePlayerTo("Room 2")
        assertEquals("Room 2", game.currentRoom.name)
    }
    
    @Test
    fun `can drop an item from the player's inventory to the current room`() {
        game.room("Room 1") {}
        
        val item = Item("shiny rock")
        
        game.player.pickup(item)
        
        assertTrue(game.player.inventory.has("shiny rock"))
        assertFalse(game.currentRoom.interactables.containsKey("shiny rock"))
        
        game.drop(item)
        
        assertFalse(game.player.inventory.has("shiny rock"))
        assertTrue(game.currentRoom.interactables.containsKey("shiny rock"))
    }
}