/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package seriesapp;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Oswald Chikomba ST10497786 SECTION A
 */
public class Series {

    private ArrayList<SeriesModel> seriesList;
    private Scanner scanner;
    private String episodes;

    public Series() {

        // Creates a new, empty ArrayList object and assigns it to the variable seriesList.
        seriesList = new ArrayList<>();
        scanner = new Scanner(System.in);
    }

    //Capture a new series
    public void CaptureSeries() {
        //Displaying the following
        System.out.println("\nCAPTURE A NEW SERIES");
        System.out.println("*********************");

        //Prompt the user to enter the following:
        System.out.print("Enter the series id: ");
        String id = scanner.nextLine();

        System.out.print("Enter the series name: ");
        String name = scanner.nextLine();

        String age = getValidAgeRestriction();

        System.out.print("Enter the number of episodes for " + name + ": ");
        String episodes = scanner.nextLine();

        seriesList.add(new SeriesModel(id, name, age, episodes));
        System.out.println("Series processed successfully!!!");
        returnToMenu();

    }

    // For unit testing---> Add a series without user input
    public void captureTestSeries(String id, String name, String age, String episodes) {
        seriesList.add(new SeriesModel(id, name, age, episodes));
    }

    //Validate age restriction
    private String getValidAgeRestriction() {
        String age;
        while (true) {
            System.out.print("Enter the series age restriction: ");
            age = scanner.nextLine();
            try {
                int ageNum = Integer.parseInt(age);
                if (ageNum >= 2 && ageNum <= 18) {
                    return age;
                } else {
                    System.out.println("You have entered an incorrect series age!!!");
                }
            } catch (NumberFormatException e) {
                System.out.println("You have entered an incorrect series age!!!");
            }
            System.out.print("Please re-enter the series age >> ");
        }
    }

    // Search for the captured series
    public void SearchSeries() {
        System.out.print("\nEnter the series id to search: ");
        String id = scanner.nextLine();
        boolean found = false;

        for (SeriesModel series : seriesList) { //AI
            if (series.SeriesId.equals(id)) {
                System.out.println("------------------------------");
                System.out.println("SERIES ID: " + series.SeriesId);
                System.out.println("SERIES NAME: " + series.SeriesName);
                System.out.println("SERIES AGE RESTRICTION: " + series.SeriesAge);
                System.out.println("SERIES NUMBER OF EPISODES: " + series.SeriesNumberOfEpisodes);
                System.out.println("------------------------------");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("------------------------------");
            System.out.println("Series with Series Id: " + id + " was not found!");
            System.out.println("------------------------------");
        }
        returnToMenu();
    }

    // For unit testing---> Search series by ID and return SeriesModel
    public SeriesModel searchTestSeries(String id) {
        for (SeriesModel series : seriesList) {
            if (series.SeriesId.equals(id)) {
                return series;
            }
        }
        return null;
    }

    //Update the series
    public void UpdateSeries() {
        System.out.print("\nEnter the series id to update: ");
        String id = scanner.nextLine();
        boolean found = false;

        for (SeriesModel series : seriesList) {
            if (series.SeriesId.equals(id)) {
                System.out.print("Enter the series name: ");
                series.SeriesName = scanner.nextLine();

                series.SeriesAge = getValidAgeRestriction();

                System.out.print("Enter the number of episodes: ");
                series.SeriesNumberOfEpisodes = scanner.nextLine();

                System.out.println("Series updated successfully!");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Series with Series Id: " + id + " was not found!");
        }
        returnToMenu();
    }

    // For unit testing---> Update a series by ID
    public boolean updateTestSeries(String id, String newName, String newAge, String newEpisodes) {
        for (SeriesModel series : seriesList) {
            if (series.SeriesId.equals(id)) {
                series.SeriesName = newName;
                series.SeriesAge = newAge;
                series.SeriesNumberOfEpisodes = newEpisodes;
                return true;
            }
        }
        return false;
    }

    public void DeleteSeries() {
        System.out.print("\nEnter the series id to delete: ");
        String id = scanner.nextLine();
        boolean found = false;

        for (int i = 0; i < seriesList.size(); i++) {
            if (seriesList.get(i).SeriesId.equals(id)) {
                System.out.print("Are you sure you want to delete series " + id + " from the system? Yes (y) to delete: ");
                String confirm = scanner.nextLine();

                if (confirm.equalsIgnoreCase("y")) {
                    seriesList.remove(i);
                    System.out.println("------------------------------");
                    System.out.println("Series with Series Id: " + id + " WAS deleted!");
                    System.out.println("------------------------------");
                } else {
                    System.out.println("Deletion cancelled.");
                }
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Series with Series Id: " + id + " was not found!");
        }
        returnToMenu();
    }

    // For unit testing---> Delete a series by ID
    public boolean deleteTestSeries(String id) {
        for (int i = 0; i < seriesList.size(); i++) {
            if (seriesList.get(i).SeriesId.equals(id)) {
                seriesList.remove(i);
                return true;
            }
        }
        return false;
    }

    // For unit testing---> Validate age restriction
    public boolean isAgeValid(String age) {
        try {
            int ageNum = Integer.parseInt(age);
            return ageNum >= 2 && ageNum <= 18;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    //Print series report
    public void printSeriesReport() {
        System.out.println("\nSERIES REPORT - 2025");
        System.out.println("*********************");

        if (seriesList.isEmpty()) {
            System.out.println("No series available.");
        } else {
            for (int i = 0; i < seriesList.size(); i++) {
                SeriesModel series = seriesList.get(i);
                System.out.println("Series " + (i + 1));
                System.out.println("------------------------------");
                System.out.println("SERIES ID: " + series.SeriesId);
                System.out.println("SERIES NAME: " + series.SeriesName);
                System.out.println("SERIES AGE RESTRICTION: " + series.SeriesAge);
                System.out.println("NUMBER OF EPISODES: " + series.SeriesNumberOfEpisodes);
                System.out.println("------------------------------");
            }
        }
        returnToMenu();
    }

    //Return to the Menu: with the help of (Chatgpt)
    private void returnToMenu() {
        System.out.print("\nEnter (1) to launch menu or any other key to exit: ");
        String input = scanner.nextLine();
        if (input.equals("1")) {
            displayMenu();
        } else {
            System.out.println("Exiting application...");
            System.exit(0);
        }
    }

    //Display the Menu
    public void displayMenu() {
        System.out.println("\nLATEST SERIES - 2025");
        System.out.println("*******************************");
        System.out.println("Please select one of the following menu items:");
        System.out.println("(1) Capture a new series.");
        System.out.println("(2) Search for a series.");
        System.out.println("(3) Update series age restriction");
        System.out.println("(4) Delete a series.");
        System.out.println("(5) Print series report - 2025");
        System.out.println("(6) Exit Application.");

        String choice = scanner.nextLine();
        switch (choice) {
            case "1":
                CaptureSeries();
                break;
            case "2":
                SearchSeries();
                break;
            case "3":
                UpdateSeries();
                break;
            case "4":
                DeleteSeries();
                break;
            case "5":
                printSeriesReport();
                break;
            case "6":
                System.out.println("Exiting application...");
                System.exit(0);
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
                displayMenu();
                break;
        }
    }
}
