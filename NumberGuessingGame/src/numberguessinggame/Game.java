/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package numberguessinggame;

import java.util.Scanner;
import java.util.Random;

/**
 * Main Game class that manages the Number Guessing Game This class demonstrates
 * inheritance, arrays, loops, and constructors
 *
 * @author Oswald Chikomba ST10497786
 */
public class Game {

    // Private fields for information hiding
    private int maxAttempts;
    private int currentScore;
    private int[] scores; // Array to store multiple game scores
    private int gamesPlayed;

    /**
     * Constructor to initialize the game with default values
     */
    public Game() {
        this.maxAttempts = 10;
        this.currentScore = 0;
        this.scores = new int[5]; // Array to store last 5 game scores
        this.gamesPlayed = 0;
    }

    /**
     * Constructor with custom max attempts
     *
     * @param maxAttempts maximum number of attempts allowed
     */
    public Game(int maxAttempts) {
        this.maxAttempts = maxAttempts;
        this.currentScore = 0;
        this.scores = new int[5];
        this.gamesPlayed = 0;
    }

    /**
     * Getter method for current score (information hiding)
     *
     * @return current score
     */
    public int getCurrentScore() {
        return currentScore;
    }

    /**
     * Getter method for max attempts (information hiding)
     *
     * @return maximum attempts
     */
    public int getMaxAttempts() {
        return maxAttempts;
    }

    /**
     * Getter method for games played (information hiding)
     *
     * @return number of games played
     */
    public int getGamesPlayed() {
        return gamesPlayed;
    }

    /**
     * Method to start a new game
     */
    public void startNewGame() {
        Random random = new Random();
        int targetNumber = random.nextInt(100) + 1; // Random number between 1-100
        int attempts = 0;
        boolean gameWon = false;

        System.out.println("\n=== NEW GAME STARTED ===");
        System.out.println("I'm thinking of a number between 1 and 100.");
        System.out.println("You have " + maxAttempts + " attempts to guess it!");

        Scanner scanner = new Scanner(System.in);

        // Loop for game logic
        while (attempts < maxAttempts && !gameWon) {
            System.out.print("\nEnter your guess (attempt " + (attempts + 1) + "/" + maxAttempts + "): ");

            try {
                int userGuess = scanner.nextInt();
                attempts++;

                if (userGuess == targetNumber) {
                    gameWon = true;
                    currentScore = calculateScore(attempts);
                    System.out.println("🎉 CONGRATULATIONS! You guessed it in " + attempts + " attempts!");
                    System.out.println("Your score: " + currentScore + " points!");
                } else if (userGuess < targetNumber) {
                    System.out.println("Too low! Try a higher number.");
                } else {
                    System.out.println("Too high! Try a lower number.");
                }

                // Show remaining attempts
                if (!gameWon && attempts < maxAttempts) {
                    System.out.println("Remaining attempts: " + (maxAttempts - attempts));
                }

            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a valid number.");
                scanner.nextLine(); // Clear the scanner
            }
        }

        if (!gameWon) {
            System.out.println("\n😔 GAME OVER! The number was: " + targetNumber);
            currentScore = 0;
        }

        // Store score in array
        storeScore(currentScore);
        gamesPlayed++;

        // Display game results
        displayGameResults();
    }

    /**
     * Calculate score based on attempts used
     *
     * @param attempts number of attempts used
     * @return calculated score
     */
    private int calculateScore(int attempts) {
        // Higher score for fewer attempts
        return Math.max(100 - (attempts * 10), 10);
    }

    /**
     * Store score in the scores array
     *
     * @param score score to store
     */
    private void storeScore(int score) {
        // Shift scores to make room for new score
        for (int i = scores.length - 1; i > 0; i--) {
            scores[i] = scores[i - 1];
        }
        scores[0] = score;
    }

    /**
     * Display results of the current game and overall statistics
     */
    public void displayGameResults() {
        System.out.println("\n=== GAME RESULTS ===");
        System.out.println("Current Game Score: " + currentScore + " points");
        System.out.println("Games Played: " + gamesPlayed);

        // Calculate and display average score using array
        int totalScore = 0;
        int validGames = 0;

        for (int score : scores) {
            if (score > 0) {
                totalScore += score;
                validGames++;
            }
        }

        if (validGames > 0) {
            double averageScore = (double) totalScore / validGames;
            System.out.printf("Average Score: %.2f points%n", averageScore);
        }

        // Display last 5 scores
        System.out.println("\nLast 5 Game Scores:");
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] > 0) {
                System.out.println("Game " + (i + 1) + ": " + scores[i] + " points");
            }
        }

        System.out.println("\n" + "=".repeat(30));
    }

    /**
     * Display welcome message and game instructions
     */
    public void displayWelcome() {
        System.out.println("🎮 WELCOME TO THE NUMBER GUESSING GAME! 🎮");
        System.out.println("=".repeat(50));
        System.out.println("Game Rules:");
        System.out.println("• I'll think of a random number between 1 and 100");
        System.out.println("• You have " + maxAttempts + " attempts to guess it");
        System.out.println("• Higher scores for fewer attempts");
        System.out.println("• Your scores will be tracked and displayed");
        System.out.println("=".repeat(50));
    }
}
