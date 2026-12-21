package net.hansjovis.teabag

import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

import org.assertj.core.api.Assertions.*

class GameTest {
    private lateinit var game: Game
    
    @BeforeEach
    fun setup() {
        game = Game("A Test Game")
    }
    
    @Test
    fun `a room can be added to the game`() {
        game.room("Room 1") {}

        assertThat(game.rooms).containsKey("Room 1")
        assertThat(game.rooms).hasSize(1)
    }
    
    @Test
    fun `the game's player can be moved to a different room`() {
        game.room("Room 1") {}
        game.room("Room 2") {}
        
        assertThat(game.rooms).hasSize(2)
        
        game.movePlayerTo("Room 1")
        assertThat(game.currentRoom.name).isEqualTo("Room 1")
        
        game.movePlayerTo("Room 2")
        assertThat(game.currentRoom.name).isEqualTo("Room 2")
    }
    
    @Test
    fun `can drop an item from the player's inventory to the current room`() {
        game.room("Room 1") {}
        
        val rock = Item("shiny rock")
        
        game.player.pickup(rock)
        
        assertThat(game.player.inventory).contains(rock)
        assertThat(game.currentRoom).doesNotContain(rock)
        
        game.drop(rock)
        
        assertThat(game.player.inventory).doesNotContain(rock)
        assertThat(game.currentRoom).contains(rock)
    }
}