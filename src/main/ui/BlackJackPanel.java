package ui;

import javax.swing.*;

import model.Card;
import model.Chip;
import model.Dealer;
import model.EventLog;
import model.Event;
import model.GameData;
import model.Player;
import model.PlayerData;
import model.Shoe;
import persistence.JsonReader;
import persistence.JsonWriter;
import ui.buttons.*;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowFocusListener;
import java.awt.event.WindowListener;
import java.awt.event.WindowStateListener;
import java.io.FileNotFoundException;
import java.io.IOException;

// Source: CPSC 210 SimpleDrawingPlayer, C3-LectureLabStarter
//         Frameworks largely modified for this application
public class BlackJackPanel extends JFrame implements WindowListener {

    public static final int WIDTH = 1000;
    public static final int HEIGHT = 700;
    private Color pokerGreen = new Color(53, 101, 77);
    private PlayerData playerData;
    private GameData gameData;
    private Player player;
    private static final String JSON_STORE_PLAYER = "./data/playerData.json";
    private static final String JSON_STORE_GAME = "./data/gameData.json";
    private JsonReader playerDataReader;
    private JsonWriter playerDataWriter;
    private JsonReader gameDataReader;
    private JsonWriter gameDataWriter;
    private JPanel interactives;
    private String gameState;
    private boolean isLoaded;
    private boolean hasSetDecks;
    private boolean hasStood;
    private Dealer gameDealer;
    private Shoe dealerShoe;
    private JPanel visuals;
    private static final int MINIMUM_SHOE_SIZE = 1;
    private static final int DEALER_MAX = 17;
    private static final int PLAYER_MAX = 21;

    public BlackJackPanel() {
        super("BlackJack Basics");
        initializeFields();
        initializeGraphics();
    }

    // MODIFIES: this
    // EFFECTS: initializes empty button ArrayList as well as json components
    private void initializeFields() {
        interactives = new JPanel();
        visuals = new JPanel();
        playerData = new PlayerData();
        gameData = new GameData();
        isLoaded = false;
        hasSetDecks = false;
        hasStood = false;
        playerDataWriter = new JsonWriter(JSON_STORE_PLAYER);
        playerDataReader = new JsonReader(JSON_STORE_PLAYER);
        gameDataWriter = new JsonWriter(JSON_STORE_GAME);
        gameDataReader = new JsonReader(JSON_STORE_GAME);
    }

    // MODIFIES: this
    // EFFECTS: draws the JFrame window where the blackjack game will operate,
    private void initializeGraphics() {
        setLayout(new BorderLayout());
        setMinimumSize(new Dimension(WIDTH, HEIGHT));
        formatInteractives();
        createUserOptionButtons();
        formatVisuals();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
        addWindowListener(this);
    }

    // EFFECTS: prints out all events in event log upon closing window
    public void printLog(EventLog el) {
        for (Event next : el) {
            System.out.println(next.toString() + "\n\n");
        }
    }

    // MODIFIES: this
    // EFFECTS: a helper method which declares and instantiates all user option
    // buttons
    private void createUserOptionButtons() {
        gameState = "user options";
        clearScreen();
        SaveButton saveButton = new SaveButton(this, interactives);
        LoadButton loadButton = new LoadButton(this, interactives);
        PlayButton playButton = new PlayButton(this, interactives);
        setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: formats given buttons
    private void formatInteractives() {
        interactives.setLayout(new GridLayout(0, 1));
        interactives.setSize(new Dimension(0, 0));
        add(interactives, BorderLayout.SOUTH);
    }

    // MODIFIES: this
    // EFFECTS: formats given visuals
    private void formatVisuals() {
        visuals.setLayout(new GridLayout(1, 1));
        visuals.setSize(new Dimension(0, 0));
        add(visuals, BorderLayout.CENTER);
    }

    // EFFECTS: saves data
    public void save() {
        try {
            playerDataWriter.open();
            playerDataWriter.write(playerData);
            playerDataWriter.close();
            gameDataWriter.open();
            gameDataWriter.write(gameData);
            gameDataWriter.close();
        } catch (FileNotFoundException e) {
            // System.out.println("An error occured when trying to save...");
        }
    }

    // MODIFIES: this
    // EFFECTS: loads data
    public void load() {
        try {
            isLoaded = true;
            playerData = playerDataReader.readPlayerData();
            gameData = gameDataReader.readGameData();
            player = new Player("user", 0, playerData, gameData);
        } catch (IOException e) {
            // System.out.println("An error occured when trying to load...");
        }
    }

    // MODIFIES: this
    // EFFECTS: removes buttons
    public void clearScreen() {
        interactives.removeAll();
        visuals.removeAll();
    }

    // MODIFIES: this
    // EFFECTS: sorts user chips into descending order
    public void sort() {
        player.sort();
    }

    // MODIFIES: this
    // EFFECTS: allows user to enter the blackjack app
    public void play() {
        switch (gameState) {
            case "user options":
                if (!isLoaded) {
                    player = new Player("user", 0, playerData, gameData);
                }
                createBlackJackMenuButtons();
                break;
            case "blackjack menu":
                pregameOptions();
                break;
            case "pregame":
                gameDealer = new Dealer(dealerShoe.getCards(), player, gameData);
                playBlackJack();
                break;
        }

    }

    // MODIFIES: this
    // EFFECTS: either loads game, or displays pregame options for user
    private void pregameOptions() {
        if (isLoaded) {
            gameDealer = new Dealer(gameData.getCombinedShoe(), player, gameData);
            playBlackJack();
        } else {
            createPregameButtons();
        }
    }

    // MODIFIES: this
    // EFFECTS: a helper method which declares and instantiates all pregame buttons
    private void createPregameButtons() {
        gameState = "pregame";
        clearScreen();
        SetDecksButton setDecksButton = new SetDecksButton(this, interactives);
        AddDeckButton addDeckButton = new AddDeckButton(this, interactives);
        RemoveDeckButton removeDeckButton = new RemoveDeckButton(this, interactives);
        PlayButton playButton = new PlayButton(this, interactives);
        BackButton backButton = new BackButton(this, interactives);
        setVisible(true);
    }

    // EFFECTS: allows user to play blackjack
    private void playBlackJack() {
        gameState = "blackjack game";
        clearScreen();
        if (isLoaded) {
            displayBlackJack();
        } else {
            gameDealer.dealToPlayer();
            gameDealer.dealToSelf();
            gameDealer.dealToPlayer();
            displayBlackJack();
        }
        HitButton hitButton = new HitButton(this, interactives);
        StandButton standButton = new StandButton(this, interactives);
        BackButton backButton = new BackButton(this, interactives);
        setVisible(true);
    }

    // EFFECTS: shows all the cards on the table
    // TODO: refactor for clarity
    private void displayBlackJack() {
        visuals.removeAll();
        for (Card c : gameDealer.getHand()) {
            String imagePath = "bin/images/" + c.getSuit() + c.getFaceValue() + ".PNG";
            ImageIcon imageIcon = new ImageIcon(imagePath);
            Image scaledImage = imageIcon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
            JLabel image = new JLabel(new ImageIcon(scaledImage));
            visuals.add(image);
        }
        for (Card c : player.getHand()) {
            String imagePath = "bin/images/" + c.getSuit() + c.getFaceValue() + ".PNG";
            ImageIcon imageIcon = new ImageIcon(imagePath);
            Image scaledImage = imageIcon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
            JLabel image = new JLabel(new ImageIcon(scaledImage));
            visuals.add(image);
        }
        setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: allows user to hit, updates associated visuals
    public void hit() {
        if (player.getTotalHandValue() <= PLAYER_MAX) {
            player.hit();
            gameDealer.dealToPlayer();
        }
        displayBlackJack();
    }

    // MODIFIES: this
    // EFFECTS: allows user to stand, updates associated visuals
    public void stand() {
        hasStood = true;
        player.stand();
        while (gameDealer.getTotalHandBlackJackValue() <= DEALER_MAX) {
            gameDealer.dealToSelf();
        }
        displayBlackJack();
    }

    // EFFECTS: shows a visual representation of the player's chips
    public void displayBankroll() {
        gameState = "bankroll";
        clearScreen();
        visuals.setLayout(new GridLayout(0, player.getBankroll().size()));
        for (int i : player.getBankroll()) {
            String imagePath = "bin/images/" + i + ".PNG";
            ImageIcon imageIcon = new ImageIcon(imagePath);
            Image scaledImage = imageIcon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
            JLabel image = new JLabel(new ImageIcon(scaledImage));
            visuals.add(image);
        }
        BackButton backButton = new BackButton(this, interactives);
        setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: allows user to go back/quit
    public void back() {
        formatInteractives();
        switch (gameState) {
            case "blackjack menu":
                createUserOptionButtons();
                break;
            case "bankroll":
                createBlackJackMenuButtons();
                break;
            case "pregame":
                createBlackJackMenuButtons();
                break;
            case "blackjack game":
                createBlackJackMenuButtons();
                break;
        }
    }

    // MODIFIES: this
    // EFFECTS: deposits amount in chips for player
    public void deposit() {
        clearScreen();
        JTextField input = new JTextField();
        interactives.add(input);
        input.addKeyListener(new KeyListener() {

            @Override
            public void keyTyped(KeyEvent e) {
                // not needed
            }

            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER && input.getText().matches("\\d+")) {
                    int amount = Integer.parseInt(input.getText());
                    if (amount >= 0) {
                        player.deposit(amount);
                    }
                    createBlackJackMenuButtons();
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {
                // not needed
            }

        });
        setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: withdraws amount in chips for player
    public void withdraw() {
        clearScreen();
        JTextField input = new JTextField();
        interactives.add(input);
        input.addKeyListener(new KeyListener() {

            @Override
            public void keyTyped(KeyEvent e) {
                // not needed
            }

            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER && input.getText().matches("\\d+")) {
                    int amount = Integer.parseInt(input.getText());
                    if (amount >= 0 && amount <= player.getBankrollTotal()) {
                        player.manualWithdraw(amount);
                    }
                    createBlackJackMenuButtons();
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {
                // not needed
            }

        });
        setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: allows user to choose how many decks in shoe
    public void setDecks() {
        clearScreen();
        JTextField input = new JTextField();
        interactives.add(input);
        input.addKeyListener(new KeyListener() {

            @Override
            public void keyTyped(KeyEvent e) {
                // not needed
            }

            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER && input.getText().matches("\\d+")) {
                    int amount = Integer.parseInt(input.getText());
                    if (amount >= MINIMUM_SHOE_SIZE) {
                        dealerShoe = new Shoe(amount);
                        createPregameButtons();
                    }
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {
                // not needed
            }

        });
        setVisible(true);
    }

    // EFFECTS: add a deck to the dealer shoe
    public void addDeck() {
        dealerShoe.addDeck();
    }

    // EFFECTS: remove a deck to the dealer shoe
    public void removeDeck() {
        if (dealerShoe.getDecks().size() > MINIMUM_SHOE_SIZE) {
            dealerShoe.removeDeck();
        }

    }

    // MODIFIES: this
    // EFFECTS: a helper method which declares and instantiates all blackjack menu
    // buttons
    private void createBlackJackMenuButtons() {
        gameState = "blackjack menu";
        clearScreen();
        DepositButton depositButton = new DepositButton(this, interactives);
        WithdrawButton withdrawButton = new WithdrawButton(this, interactives);
        CheckBankrollButton checkBankrollButton = new CheckBankrollButton(this, interactives);
        SortButton sortButton = new SortButton(this, interactives);
        PlayButton playButton = new PlayButton(this, interactives);
        BackButton backButton = new BackButton(this, interactives);
        setVisible(true);
    }

    // getter
    public String getGameState() {
        return gameState;
    }

    // getter
    public boolean getHasStood() {
        return hasStood;
    }

    // getter
    public boolean getHasSetDecks() {
        return hasSetDecks;
    }

    // setter
    public void setHasSetDecks(boolean b) {
        hasSetDecks = b;
    }

    // setter
    public void setHasStood(boolean b) {
        hasStood = b;
    }

    @Override
    public void windowOpened(WindowEvent e) {
        // not needed
    }

    @Override
    public void windowClosing(WindowEvent e) {
        printLog(EventLog.getInstance());
    }

    @Override
    public void windowClosed(WindowEvent e) {
        // not needed
    }

    @Override
    public void windowIconified(WindowEvent e) {
        // not needed
    }

    @Override
    public void windowDeiconified(WindowEvent e) {
        // not needed
    }

    @Override
    public void windowActivated(WindowEvent e) {
        // not needed
    }

    @Override
    public void windowDeactivated(WindowEvent e) {
        // not needed
    }

}
