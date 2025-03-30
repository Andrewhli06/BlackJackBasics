package ui.console;

import java.util.Scanner;

import model.Dealer;
import model.GameData;
import model.Player;
import model.Shoe;

// Source: CPSC 210 Teller App Starter
//         Frameworks inspired by the TellerApp Class
public class BlackJackGame {
    private Dealer gameDealer;
    private Shoe dealerShoe;
    private Scanner input;
    private static int MINIMUM_SHOE_SIZE;
    private Player player;
    private boolean isPlaying;
    private GameData gameData;
    private static int DEALER_MAX;
    private static int PLAYER_MAX;

    // EFFECTS: runs blackjack game
    public BlackJackGame(Player p, GameData gameData) {
        this.gameData = gameData;
        player = p;
        runBlackJack();
    }

    // MODIFIES: this
    // EFFECTS: processes user input
    @SuppressWarnings("methodlength")
    private void runBlackJack() {
        boolean keepRunning = true;
        String userInput = null;

        init();

        while (keepRunning) {
            displayGameSaveOptions();
            userInput = input.next();
            userInput = userInput.toLowerCase();

            switch (userInput) {
                case "q":
                    keepRunning = false;
                    break;
                case "n":
                    keepRunning = false;
                    runPreGame();
                    break;
                case "l":
                    keepRunning = false;
                    isPlaying = true;
                    playLoadedGame();
                    break;
                default:
                    System.out.println("Selection not valid...");
                    break;
            }
        }
    }

    @SuppressWarnings("methodlength")
    // EFFECTS: starts loaded game for the user and allows user to play blackjack
    private void playLoadedGame() {
        gameDealer = new Dealer(gameData.getCombinedShoe(), player, gameData);
        System.out.println("Let's Play BlackJack!");

        String userInput = null;

        while (isPlaying) {
            displayBlackJack();
            userInput = input.next();
            userInput = userInput.toLowerCase();

            switch (userInput) {
                case "q":
                    isPlaying = false;
                    break;
                case "h":
                    if (player.getTotalHandValue() <= PLAYER_MAX) {
                        player.hit();
                        gameDealer.dealToPlayer();
                    }
                    // TODO: indicate if player busts, if they bust, automatically stand
                    break;
                case "s":
                    player.stand();
                    while (gameDealer.getTotalHandBlackJackValue() <= DEALER_MAX) {
                        gameDealer.dealToSelf();
                    }
                    // TODO: add a compare hands method if player stands before bust
                    // TODO: either reset hands here, or in "start game" method
                    // TODO: make sure user cannot stand multiple times in a row (implement
                    // boolean-related if statement)
                    break;
                default:
                    System.out.println("Selection not valid...");
                    break;
            }
        }
    }

    // MODIFIES: this
    // EFFECTS: processes user input
    private void runPreGame() {
        boolean keepRunning = true;
        String userInput = null;

        while (keepRunning) {
            displayPreGameOptions();

            userInput = input.next();
            userInput = userInput.toLowerCase();

            if (userInput.equals("q")) {
                keepRunning = false;
            } else if (userInput.equals("p")) {
                // TODO: add a check if player has selected amount of decks (throw exception)
                keepRunning = false;
                isPlaying = true;
                playNewGame();
            } else {
                processPreGameInput(userInput);
            }
        }
    }

    // EFFECTS: displays game options for user
    private void displayGameSaveOptions() {
        System.out.println("\nSelect from:");
        System.out.println("\tn -> new game");
        System.out.println("\tl -> load game");
        System.out.println("\tq -> quit");
    }

    // TODO: ask TA if this suppresswarnings label is fine
    // EFFECTS: starts new game for the user and allows user to play blackjack
    @SuppressWarnings("methodlength")
    private void playNewGame() {
        gameDealer = new Dealer(dealerShoe.getCards(), player, gameData);
        System.out.println("Let's Play BlackJack!");

        // TODO: make the following steps into a "start game" method
        gameDealer.dealToPlayer();
        gameDealer.dealToSelf();
        gameDealer.dealToPlayer();
        // TODO: need to deal to dealer but have a concealed card

        String userInput = null;

        while (isPlaying) {
            displayBlackJack();
            userInput = input.next();
            userInput = userInput.toLowerCase();

            switch (userInput) {
                case "q":
                    isPlaying = false;
                    break;
                case "h":
                    if (player.getTotalHandValue() <= PLAYER_MAX) {
                        player.hit();
                        gameDealer.dealToPlayer();
                    }
                    // TODO: indicate if player busts, if they bust, automatically stand
                    break;
                case "s":
                    player.stand();
                    while (gameDealer.getTotalHandBlackJackValue() <= DEALER_MAX) {
                        gameDealer.dealToSelf();
                    }
                    // TODO: add a compare hands method if player stands before bust
                    // TODO: either reset hands here, or in "start game" method
                    // TODO: make sure user cannot stand multiple times in a row (implement
                    // boolean-related if statement)
                    break;
                default:
                    System.out.println("Selection not valid...");
                    break;
            }
        }
    }

    // EFFECTS: displays cards on table as well as user options
    private void displayBlackJack() {
        System.out.println("\nDealer's hand: " + gameDealer.getHandFaceValues());
        System.out.println("\nYour hand: " + player.getHandFaceValues());
        System.out.println("\th -> hit");
        System.out.println("\ts -> stand");
        System.out.println("\tq -> quit");
    }

    // EFFECTS: displays all pregame options to user
    private void displayPreGameOptions() {
        System.out.println("\nSelect from:");
        System.out.println("\td -> how many decks in shoe?");
        System.out.println("\ta -> add deck to shoe");
        System.out.println("\tr -> remove deck from shoe");
        System.out.println("\tp -> ready to play!");
        System.out.println("\tq -> quit");
    }

    // MODIFIES: this
    // EFFECTS: allocates user input to appropriate action
    private void processPreGameInput(String userInput) {
        switch (userInput) {
            case "d":
                initShoe();
                break;
            case "a":
                addDeck();
                break;
            case "r":
                removeDeck();
                break;
            default:
                System.out.println("Selection not valid...");
                break;
        }
    }

    // EFFECTS: initializes game components:
    private void init() {
        input = new Scanner(System.in);
        MINIMUM_SHOE_SIZE = 1;
        isPlaying = false;
        DEALER_MAX = 17;
        PLAYER_MAX = 21;
        input.useDelimiter("\r?\n|\r");
    }

    // MODIFIES: this
    // EFFECTS: initializes a shoe with decks selected by user
    private void initShoe() {
        System.out.println("Please select how many decks you would like: ");
        int amount = input.nextInt();

        if (amount > 0) {
            dealerShoe = new Shoe(amount);
            System.out.println("Successfully added " + amount + " decks!");
        } else {
            System.out.println("That is not a valid amount of decks to play BlackJack with...");
        }
    }

    // EFFECTS: add a deck to the dealer shoe
    private void addDeck() {
        dealerShoe.addDeck();
        System.out.println(
                "Successfully added a deck! There are now " + dealerShoe.getDecks().size() + " decks in play!");

    }

    // EFFECTS: remove a deck to the dealer shoe
    private void removeDeck() {
        if (dealerShoe.getDecks().size() > MINIMUM_SHOE_SIZE) {
            dealerShoe.removeDeck();
            System.out.println(
                    "Successfully removed a deck! There are now " + dealerShoe.getDecks().size() + " decks in play!");
        } else {
            System.out.println("Can't play BlackJack with less than " + dealerShoe.getDecks().size() + " deck(s)...");
        }

    }
}
