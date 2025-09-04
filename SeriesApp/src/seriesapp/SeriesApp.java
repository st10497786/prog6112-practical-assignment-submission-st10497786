/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package seriesapp;

import java.util.Scanner;

/**
 *
 * @author Oswald Chikomba ST10497786 Section A Question 1
 */
public class SeriesApp {

    public static void main(String[] args) {
        // Extracted this from the student notes 
        Series seriesManager = new Series();
        Scanner scanner = new Scanner(System.in);

        System.out.println("LATEST SERIES - 2025");
        System.out.println("*******************************");
        System.out.print("Enter (1) to launch menu or any other key to exit: ");

        String input = scanner.nextLine();
        if (input.equals("1")) {
            seriesManager.displayMenu();
        } else {
            System.out.println("Exiting application...");
        }
    }
}
