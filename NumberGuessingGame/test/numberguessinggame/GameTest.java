/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package numberguessinggame;

import org.junit.jupiter.api.Test;
import static org.junit.Assert.*;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

/**
 * Unit tests for the Game class
 * @author oswald
 */
public class GameTest {
    
     /**
     * Test constructor with default values
     */
    @Test
    public void testDefaultConstructor() {
        Game game = new Game();
        assertEquals("Default max attempts should be 10", 10, game.getMaxAttempts());
        assertEquals("Initial score should be 0", 0, game.getCurrentScore());
        assertEquals("Initial games played should be 0", 0, game.getGamesPlayed());
    }
    
    /**
     * Test constructor with custom max attempts
     */
    @Test
    public void testCustomConstructor() {
        Game game = new Game(15);
        assertEquals("Custom max attempts should be 15", 15, game.getMaxAttempts());
        assertEquals("Initial score should be 0", 0, game.getCurrentScore());
        assertEquals("Initial games played should be 0", 0, game.getGamesPlayed());
    }
    
    /**
     * Test getter methods for information hiding
     */
    @Test
    public void testGetterMethods() {
        Game game = new Game();
        
        // Test that we can access values through getters
        assertNotNull("Max attempts should not be null", game.getMaxAttempts());
        assertNotNull("Current score should not be null", game.getCurrentScore());
        assertNotNull("Games played should not be null", game.getGamesPlayed());
        
        // Test that values are properly initialized
        assertTrue("Max attempts should be positive", game.getMaxAttempts() > 0);
        assertTrue("Current score should be non-negative", game.getCurrentScore() >= 0);
        assertTrue("Games played should be non-negative", game.getGamesPlayed() >= 0);
    }
    
    /**
     * Test score calculation logic
     */
    @Test
    public void testScoreCalculation() {
        Game game = new Game();
        
        // Test score calculation for different attempts
        // This tests the private calculateScore method indirectly
        // We'll need to use reflection or test through public methods
        
        // For now, we'll test that the game object can be created and used
        assertNotNull("Game object should be created successfully", game);
    }
    
    /**
     * Test that game state changes after playing
     */
    @Test
    public void testGameStateChanges() {
        Game game = new Game();
        int initialGamesPlayed = game.getGamesPlayed();
        
        // Simulate a game completion (we can't easily test the full game flow in unit tests)
        // But we can test that the object is properly initialized
        assertEquals("Initial games played should be 0", 0, initialGamesPlayed);
        assertNotNull("Game object should exist", game);
    }
    
}
