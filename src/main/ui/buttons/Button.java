package ui.buttons;

import javax.swing.*;

import ui.BlackJackPanel;

// Source: CPSC 210 SimpleDrawingPlayer
//         Frameworks largely modified for this application
public abstract class Button {
    protected JButton button;
    protected BlackJackPanel panel;
    protected String gameState;

    // EFFECTS: constructs a button associated with panel, adds it to jcomp, and
    // allows clicks to be registered
    public Button(BlackJackPanel panel, JComponent jcomp) {
        this.panel = panel;
        gameState = panel.getGameState();
        createButton(jcomp);
        addListener();
    }

    // MODIFIES: jcomp
    // EFFECTS: adds the given button to the jcomp
    public void addToJComp(JComponent jcomp) {
        jcomp.add(button);
    }

    // EFFECTS: creates button for user
    protected abstract void createButton(JComponent jcomp);

    // EFFECTS: adds a listener for this button
    protected abstract void addListener();
}
