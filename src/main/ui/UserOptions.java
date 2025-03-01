package ui;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

import model.Statistics;
import persistence.JsonReader;
import persistence.JsonWriter;

// Source: CPSC 210 Teller App Starter, CPSC 210 JsonSerializationDemo
//         Frameworks inspired by the TellerApp Class, WorkRoomApp Class
public class UserOptions {
    private Scanner input;
    private Statistics playerStats;
    private String playerName;
    private int playerBalance;
    private static final String JSON_STORE = "./data/statistics.json";
    private JsonReader jsonReader;
    private JsonWriter jsonWriter;

    public UserOptions() {
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        runOptions();
    }

    private void runOptions() {
        boolean keepRunning = true;
        String userInput = null;

        init();

        while (keepRunning) {
            displayOptions();
            userInput = input.next();
            userInput = userInput.toLowerCase();

            if (userInput.equals("q")) {
                System.out.println("Goodbye!");
                keepRunning = false;
            } else {
                processInput(userInput);
            }
        }
    }

    // EFFECTS: displays options for the user
    private void displayOptions() {
        System.out.println("Welcome to BlackJack Basics!");
        System.out.println("\nPlease select from:");
        System.out.println("\tn -> choose username!");
        System.out.println("\tb -> choose starting balance!");
        System.out.println("\ts -> save data");
        System.out.println("\tl -> load data");
        System.out.println("\tp -> play! (new game if load was not selected)");
    }

    // MODIFIES: this
    // EFFECTS: allocates user input
    private void processInput(String userInput) {
        switch (userInput) {
            case "n":
                chooseName();
                break;
            case "b":
                chooseBalance();
                break;
            case "s":
                save();
                break;
            case "l":
                load();
                break;
            case "p":
                playBlackJack();
                break;
            default:
                System.out.println("Selection not valid...");
                break;
        }
    }

    // MODIFIES: this
    // EFFECTS: allows user to choose name
    private void chooseName() {
        String name = input.next();
        playerName = name;
    }

    // MODIFIES: this
    // EFFECTS: allows user to choose starting balance
    private void chooseBalance() {
        int amount = input.nextInt();
        playerBalance = amount;  
    }

    // EFFECTS: takes user to pregame menu
    private void playBlackJack() {
        new BlackJackApp(playerStats, playerName, playerBalance);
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
        try {
            playerStats = jsonReader.read();
            System.out.println("Successfully loaded!");
        } catch (IOException e) {
            System.out.println("An error occured when trying to load...");
        }
    }

    // MODIFIES: this
    // EFFECTS: initializes input scanner
    private void init() {
        playerName = "user";
        playerBalance = 0;
        playerStats = new Statistics();
        input = new Scanner(System.in);
        input.useDelimiter("\r?\n|\r");
    }
}
