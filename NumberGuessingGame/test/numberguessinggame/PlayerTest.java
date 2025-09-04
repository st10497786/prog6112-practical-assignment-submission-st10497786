/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package numberguessinggame;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Unit tests for the Player class
 * @author oswal
 */
public class PlayerTest {
    
    /**
     * Test Player constructor with default values
     */
    @Test
    public void testPlayerDefaultConstructor() {
        Player player = new Player("TestPlayer");
        assertEquals("Player name should be TestPlayer", "TestPlayer", player.getPlayerName());
        assertEquals("Default max attempts should be 10", 10, player.getMaxAttempts());
        assertEquals("Initial best score should be 0", 0, player.getBestScore());
        assertEquals("Initial total games won should be 0", 0, player.getTotalGamesWon());
    }
    
    /**
     * Test Player constructor with custom max attempts
     */
    @Test
    public void testPlayerCustomConstructor() {
        Player player = new Player("TestPlayer", 20);
        assertEquals("Player name should be TestPlayer", "TestPlayer", player.getPlayerName());
        assertEquals("Custom max attempts should be 20", 20, player.getMaxAttempts());
        assertEquals("Initial best score should be 0", 0, player.getBestScore());
        assertEquals("Initial total games won should be 0", 0, player.getTotalGamesWon());
    }
    
    /**
     * Test getter methods for player information hiding
     */
    @Test
    public void testPlayerGetterMethods() {
        Player player = new Player("TestPlayer");
        
        // Test that we can access player values through getters
        assertNotNull("Player name should not be null", player.getPlayerName());
        assertNotNull("Best score should not be null", player.getBestScore());
        assertNotNull("Total games won should not be null", player.getTotalGamesWon());
        
        // Test that values are properly initialized
        assertFalse("Player name should not be empty", player.getPlayerName().isEmpty());
        assertTrue("Best score should be non-negative", player.getBestScore() >= 0);
        assertTrue("Total games won should be non-negative", player.getTotalGamesWon() >= 0);
    }
    
    /**
     * Test that Player inherits from Game properly
     */
    @Test
    public void testPlayerInheritance() {
        Player player = new Player("TestPlayer");
        
        // Test that Player can use Game methods
        assertEquals("Should inherit max attempts from Game", 10, player.getMaxAttempts());
        assertEquals("Should inherit current score from Game", 0, player.getCurrentScore());
        assertEquals("Should inherit games played from Game", 0, player.getGamesPlayed());
        
        // Test that Player is instance of Game
        assertTrue("Player should be instance of Game", player instanceof Game);
    }
    
    /**
     * Test player statistics initialization
     */
    @Test
    public void testPlayerStatisticsInitialization() {
        Player player = new Player("TestPlayer");
        
        // Test initial statistics
        assertEquals("Initial best score should be 0", 0, player.getBestScore());
        assertEquals("Initial total games won should be 0", 0, player.getTotalGamesWon());
        assertEquals("Initial games played should be 0", 0, player.getGamesPlayed());
    }
    
}
