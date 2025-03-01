package ui;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

import model.Player;
import model.Statistics;
import persistence.JsonReader;
import persistence.JsonWriter;

// Source: CPSC 210 Teller App Starter, CPSC 210 JsonSerializationDemo
//         Frameworks inspired by the TellerApp Class, WorkRoomApp Class
public class BlackJackApp {
    private Scanner input;
    private Player player;
    private Statistics playerStats;
    private static final String JSON_STORE = "./data/statistics.json";
    private JsonReader jsonReader;
    private JsonWriter jsonWriter;

    public BlackJackApp() {
        init();
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        runBlackJackApp();
    }

    // MODIFIES: this
    // EFFECTS: processes user input
    private void runBlackJackApp() {
        boolean keepRunning = true;
        String userInput = null;
        String userName = null;
        Integer startingBalance = null;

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
        System.out.println("\tt -> stats");
        System.out.println("\ts -> save stats");
        System.out.println("\tl -> load stats");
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
            case "t":
                checkStats();
                break;
            case "s":
                save();
                break;
            case "l":
                load();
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

    // EFFECTS: saves player data
    private void save() {
        try {
            jsonWriter.open();
            jsonWriter.write(playerStats);
            jsonWriter.close();
            System.out.println("Successfully saved!");
        } catch (FileNotFoundException e) {
            System.out.println("An error occured when trying to save...");
        }
    }

    // MODIFIES: this
    // EFFECTS: loads player data
    private void load() {
        Statistics stats = player.getStats();
        try {
            stats = jsonReader.read();
            System.out.println("Successfully loaded!");
        } catch (IOException e) {
            System.out.println("An error occured when trying to load...");
        }
    }

    // EFFECTS: prints out a list of all player statistics
    private void checkStats() {
        Statistics stats = player.getStats();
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
        new BlackJackGame(player);
    }

    // MODIFIES: this
    // EFFECTS: initializes player
    private void init() {
        playerStats = new Statistics();
        player = new Player("user", 0, playerStats);
        input = new Scanner(System.in);
        input.useDelimiter("\r?\n|\r");
    }
}
