package ui;

import javax.swing.*;
import javax.tools.Tool;

import model.GameData;
import model.PlayerData;
import persistence.JsonReader;
import persistence.JsonWriter;
import ui.buttons.*;
import ui.buttons.Button;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

// Source: CPSC 210 SimpleDrawingPlayer
//         Frameworks largely modified for this application
public class UserOptionsPanel extends JFrame implements Panel {

    public static final int WIDTH = 1000;
    public static final int HEIGHT = 700;
    private Color pokerGreen = new Color(53, 101, 77);
    private List<Button> buttons;
    private PlayerData playerData;
    private GameData gameData;
    private static final String JSON_STORE_PLAYER = "./data/playerData.json";
    private static final String JSON_STORE_GAME = "./data/gameData.json";
    private JsonReader playerDataReader;
    private JsonWriter playerDataWriter;
    private JsonReader gameDataReader;
    private JsonWriter gameDataWriter;

    public UserOptionsPanel() {
        super("BlackJack Basics");
        initializeFields();
        initializeGraphics();
    }

    // MODIFIES: this
    // EFFECTS: initializes empty button ArrayList as well as json components
    private void initializeFields() {
        buttons = new ArrayList<Button>();
        playerData = new PlayerData();
        gameData = new GameData();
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
        createButtons();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: a helper method which declares and instantiates all buttons
    private void createButtons() {
        JPanel buttonArea = new JPanel();
        buttonArea.setLayout(new GridLayout(0, 1));
        buttonArea.setSize(new Dimension(0, 0));
        add(buttonArea, BorderLayout.SOUTH);

        SaveButton saveButton = new SaveButton(this, buttonArea);
        buttons.add(saveButton);

        LoadButton loadButton = new LoadButton(this, buttonArea);
        buttons.add(loadButton);

        PlayButton playButton = new PlayButton(this, buttonArea);
        buttons.add(playButton);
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
            System.out.println("An error occured when trying to save...");
        }
    }

    // MODIFIES: this
    // EFFECTS: loads data
    public void load() {
        try {
            playerData = playerDataReader.readPlayerData();
            gameData = gameDataReader.readGameData();
        } catch (IOException e) {
            System.out.println("An error occured when trying to load...");
        }
    }

}
