/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package numberguessinggame;

/**
 * Player class inherits from Game class inheritance and additional
 * functionality
 *
 * @author Oswald Chikomba ST10497786
 */
public class Player extends Game {

    // Private fields for information hiding
    private String playerName;
    private int bestScore;
    private int totalGamesWon;

    /**
     * Constructor for Player class name of the player
     */
    public Player(String playerName) {
        super(); // Call parent class constructor
        this.playerName = playerName;
        this.bestScore = 0;
        this.totalGamesWon = 0;
    }

    /**
     * Constructor with custom max attempts playerName name of the player
     * maxAttempts maximum attempts allowed
     */
    public Player(String playerName, int maxAttempts) {
        super(maxAttempts); // Call parent class constructor with parameter
        this.playerName = playerName;
        this.bestScore = 0;
        this.totalGamesWon = 0;
    }

    /**
     * Getter for player name (information hiding)
     *
     * @return player name
     */
    public String getPlayerName() {
        return playerName;
    }

    /**
     * Getter for best score (information hiding)
     *
     * @return best score achieved
     */
    public int getBestScore() {
        return bestScore;
    }

    /**
     * Getter for total games won (information hiding)
     *
     * @return total games won
     */
    public int getTotalGamesWon() {
        return totalGamesWon;
    }

    /**
     * Override the startNewGame method to add player-specific functionality
     */
    @Override
    public void startNewGame() {
        System.out.println("\nPlayer: " + playerName + " is playing!");
        super.startNewGame(); // Call parent class method

        // Update player statistics
        if (getCurrentScore() > 0) {
            totalGamesWon++;
            if (getCurrentScore() > bestScore) {
                bestScore = getCurrentScore();
                System.out.println("🏆 NEW RECORD! Best score updated to: " + bestScore + " points!");
            }
        }
    }

    /**
     * Override displayGameResults to show player-specific information
     */
    @Override
    public void displayGameResults() {
        System.out.println("\n=== PLAYER RESULTS ===");
        System.out.println("Player: " + playerName);
        super.displayGameResults(); // Call parent class method

        // Display player-specific statistics
        System.out.println("Best Score Ever: " + bestScore + " points");
        System.out.println("Total Games Won: " + totalGamesWon + "/" + getGamesPlayed());
        System.out.println("Win Rate: " + calculateWinRate() + "%");
    }

    /**
     * Calculate win rate percentage
     *
     * @return win rate as percentage
     */
    private double calculateWinRate() {
        if (getGamesPlayed() == 0) {
            return 0.0;
        }
        return (double) totalGamesWon / getGamesPlayed() * 100;
    }
}
