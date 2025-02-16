package ui;

import java.util.Scanner;

public class BlackJackGame {
    private Scanner input;

    public BlackJackGame() {
        runBlackJack();
    }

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
