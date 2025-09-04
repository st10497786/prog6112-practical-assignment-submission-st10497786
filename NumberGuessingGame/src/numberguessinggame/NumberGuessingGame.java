/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package numberguessinggame;

import java.util.Scanner;
import java.util.Random;

/**
 * Main class to run the Number Guessing Game This class demonstrates the use of
 * arrays, loops, and object creation
 *
 * @author Oswald Chikomba ST10497786
 */
public class NumberGuessingGame {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Create a new player instance
        System.out.print("Enter your name: ");
        String playerName = scanner.nextLine();

        Player player = new Player(playerName);

        // Display welcome message
        player.displayWelcome();

        boolean continuePlaying = true;

        // Main game loop
        while (continuePlaying) {
            // Start a new game
            player.startNewGame();

            // Ask if player wants to continue
            System.out.print("\nWould you like to play again? (yes/no): ");
            String playAgain = scanner.nextLine().toLowerCase();

            if (!playAgain.equals("yes") && !playAgain.equals("y")) {
                continuePlaying = false;
            }
        }

        // Display final results
        System.out.println("\n�� FINAL GAME SUMMARY 🎉");
        System.out.println("=".repeat(40));
        player.displayGameResults();
        System.out.println("\nThank you for playing! Goodbye! 👋");

        scanner.close(); //AI provided me with the scanner close

    }

}
