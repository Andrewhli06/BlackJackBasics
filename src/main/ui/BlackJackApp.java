package ui;

import java.util.Scanner;

import model.Player;

// Source: CPSC 210 Teller App Starter
//         Frameworks inspired by the TellerApp Class
public class BlackJackApp {
    private Scanner input;
    private Player player;

    public BlackJackApp() {
        runBlackJackApp();
    }

    // MODIFIES: this
    // EFFECTS: processes user input
    private void runBlackJackApp() {
        boolean keepRunning = true;
        String userInput = null;

        init();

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
        System.out.println("\tb -> check bankroll");
        System.out.println("\ts -> stats: coming soon!");
        System.out.println("\tu -> profile: coming soon!");
        System.out.println("\tc -> settings: coming soon!");
        System.out.println("\tq -> quit");
    }

    // MODIFIES: this
    // EFFECTS: allocates user input
    private void processInput(String userInput) {
        switch (userInput) {
            case "d":
                depositChips();
                break;
            case "w":
                withdrawChips();
                break;
            case "p":
                playBlackJack();
                break;
            case "b":
                checkBankroll();
                break;
            case "s":
                // stat method
                System.out.println("Selection coming soon!");
                break;
            case "u":
                // profile method
                System.out.println("Selection coming soon!");
                break;
            case "c":
                // settings method
                System.out.println("Selection coming soon!");
                break;
            default:
                System.out.println("Selection not valid...");
                break;
        }
    }

    // MODIFIES: this
    // EFFECTS: deposits amount in chips for player
    private void depositChips() {
        System.out.print("Enter amount to deposit: $");
        int amount = input.nextInt();
        if (amount >= 0) {
            player.deposit(amount);
            System.out.println("Succesfully deposited " + amount + "!");
        } else {
            System.out.println("An error occurred when trying to deposit " + amount + "$");
        }
    }

    // MODIFIES: this
    // EFFECTS: withdraws amount in chips for player
    private void withdrawChips() {
        System.out.print("Enter amount to withdraw: $");
        int amount = input.nextInt();
        if (amount >= 0 && amount <= player.getBankrollTotal()) {
            player.manualWithdraw(amount);
            System.out.println("Successfully withdrew " + amount + "!");
        } else {
            System.out.println("An error occurred when trying to withdraw " + amount + "$");
        }
    }

    // EFFECTS: shows user bankroll balance
    private void checkBankroll() {
        System.out.println("Here are all your chips: " + player.getBankroll());
        System.out.println("Your bankroll has " + player.getBankrollTotal() + "$ in chips");
    }

    // EFFECTS: allows user to play the blackjack game
    private void playBlackJack() {
        System.out.println("Before playing, please select the amount of decks in the dealer's shoe");
        int amount = input.nextInt();
        if (amount > 0) {
            new BlackJackGame();
        }
    }
        

    // MODIFIES: this
    // EFFECTS: initializes player
    private void init() {
        player = new Player("user", 0);
        input = new Scanner(System.in);
        input.useDelimiter("\r?\n|\r");
    }
}
