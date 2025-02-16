package ui;

import java.util.Scanner;

// Source: CPSC 210 Teller App Starter
//         Frameworks were inspired by the TellerApp Class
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
}
