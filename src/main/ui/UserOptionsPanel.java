package ui;

import javax.swing.*;
import javax.tools.Tool;

import ui.buttons.*;
import ui.buttons.Button;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

// Source: CPSC 210 SimpleDrawingPlayer
//         Frameworks largely modified for this application
public class UserOptionsPanel extends JFrame implements Panel {

    public static final int WIDTH = 1000;
    public static final int HEIGHT = 700;
    private Color pokerGreen = new Color(53, 101, 77);
    private List<Button> buttons;

    public UserOptionsPanel() {
        super("BlackJack Basics");
        initializeFields();
        initializeGraphics();
        initializeInteraction();
    }

    // MODIFIES: this
    // EFFECTS: initializes empty button ArrayList
    private void initializeFields() {
        buttons = new ArrayList<Button>();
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

    // MODIFIES: this
    // EFFECTS: initializes a DrawingMouseListener to be used in the JFrame
    private void initializeInteraction() {
        DrawingMouseListener dml = new DrawingMouseListener();
        addMouseListener(dml);
        addMouseMotionListener(dml);
    }

    private class DrawingMouseListener extends MouseAdapter {

    }

}
