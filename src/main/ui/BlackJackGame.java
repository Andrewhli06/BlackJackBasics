package ui;

import java.util.Scanner;

// Source: CPSC 210 Teller App Starter
//         Frameworks inspired by the TellerApp Class
public class BlackJackGame {
    private Scanner input;

    public BlackJackGame() {
        runBlackJack();
    }

    // MODIFIES: this
    // EFFECTS: processes user input
    private void runBlackJack() {
        boolean keepRunning = true;
        String userInput = null;

        while (keepRunning) {
            displayMenu();
            userInput = input.next();
            userInput = userInput.toLowerCase();

            if (userInput.equals("q")) {
                keepRunning = false;
            } else {
                processInput(userInput);
            }
        }
    }

    // EFFECTS: displays a menu of options for the user
    private void displayMenu() {
        System.out.println("\nSelect from:");
        System.out.println("\td -> deposit");
        System.out.println("\tw -> withdraw");
        System.out.println("\tp -> play");
        System.out.println("\ts -> stats: coming soon!");
        System.out.println("\tu -> profile: coming soon!");
        System.out.println("\tc -> settings: coming soon!");
        System.out.println("\tq -> quit");
    }
}
