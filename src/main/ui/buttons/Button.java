package ui.buttons;

import javax.swing.*;

import ui.Panel;
import ui.UserOptionsPanel;

import java.awt.event.MouseEvent;

// Source: CPSC 210 SimpleDrawingPlayer
//         Frameworks largely modified for this application
public abstract class Button {
    protected JButton button;
    protected UserOptionsPanel panel;
    protected String gameState;

    public Button(UserOptionsPanel panel, JComponent jcomp) {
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
