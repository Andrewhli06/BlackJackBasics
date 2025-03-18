package ui.console_ui;

import java.util.Scanner;

import model.GameData;
import model.Player;
import model.PlayerData;

// Source: CPSC 210 Teller App Starter, CPSC 210 JsonSerializationDemo
//         Frameworks inspired by the TellerApp Class, WorkRoomApp Class
public class BlackJackApp {
    private Scanner input;
    private Player player;
    private GameData gameData;
    

    public BlackJackApp(PlayerData data, GameData gameData, String userName, int startingBalance) {
        this.gameData = gameData;
        init(data, gameData, userName, startingBalance);
        runBlackJackApp();
    }

    // MODIFIES: this
    // EFFECTS: processes user input
    private void runBlackJackApp() {
        boolean keepRunning = true;
        String userInput = null;

        while (keepRunning) {
            displayMenu();
            userInput = input.next();
            userInput = userInput.toLowerCase();

            if (userInput.equals("q")) {
                System.out.println("Thanks for playing!");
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
        System.out.println("\ts -> stats");
        System.out.println("\tu -> profile: coming soon!");
        System.out.println("\tc -> settings: coming soon!");
        System.out.println("\tq -> quit");
    }

    // MODIFIES: this
    // EFFECTS: allocates user input
    @SuppressWarnings("methodlength")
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
                checkStats();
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

    // EFFECTS: prints out a list of all player statistics
    private void checkStats() {
        PlayerData stats = player.getData();
        System.out.println("\nHere are your statistics:");
        System.out.println("\tTimes you've hit: " + stats.getHitCount());
        System.out.println("\tTimes you've stood: " + stats.getStandCount());
        System.out.println("\tAmount you've deposited: " + stats.getTotalDeposited());
        System.out.println("\tAmount you've withdrawn: " + stats.getTotalWithdrawn());
        System.out.println("\tAmount you've earned: coming soon!");
    }

    // MODIFIES: this
    // EFFECTS: deposits amount in chips for player
    private void depositChips() {
        System.out.print("Enter amount to deposit: $");
        int amount = input.nextInt();
        if (amount >= 0) {
            player.deposit(amount);
            System.out.println("Successfully deposited " + amount + "!");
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
        new BlackJackGame(player, gameData);
    }

    // MODIFIES: this
    // EFFECTS: initializes player
    private void init(PlayerData data, GameData gameData, String userName, Integer startingBalance) {
        player = new Player(userName, startingBalance, data, gameData);
        input = new Scanner(System.in);
        input.useDelimiter("\r?\n|\r");
    }
}
