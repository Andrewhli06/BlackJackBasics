package ui.buttons;

import javax.swing.*;

import ui.Panel;

import java.awt.event.MouseEvent;

// Source: CPSC 210 SimpleDrawingPlayer
//         Frameworks largely modified for this application
public abstract class Button {
    protected JButton button;
    protected Panel panel;

    public Button(Panel panel, JComponent jcomp) {
        this.panel = panel;
        createButton(jcomp);
        addToJComp(jcomp);
        // addListener();
    }

    // MODIFIES: this
	// EFFECTS:  customizes the button used for this tool
	protected JButton customizeButton(JButton button) {
		button.setBorderPainted(true);
		button.setFocusPainted(true);
		button.setContentAreaFilled(true);
		return button;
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
