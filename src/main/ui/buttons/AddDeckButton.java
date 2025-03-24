package ui.buttons;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComponent;

import ui.BlackJackPanel;


// Source: CPSC 210 SimpleDrawingPlayer
//         Frameworks largely modified for this application
public class AddDeckButton extends Button {

    private static final String LABEL = "Add deck";

    public AddDeckButton(BlackJackPanel panel, JComponent jcomp) {
        super(panel, jcomp);
    }

    // MODIFIES: this
    // EFFECTS: creates new button and adds it to jcomp
    @Override
    protected void createButton(JComponent jcomp) {
        button = new JButton(LABEL);
        addToJComp(jcomp);
    }

    // MODIFIES: this
    // EFFECTS: associate button with new AddDeckHandler
    @Override
    protected void addListener() {
        button.addActionListener(new AddDeckHandler());
    }

    private class AddDeckHandler implements ActionListener {

        // EFFECTS: allows user to add deck
        @Override
        public void actionPerformed(ActionEvent e) {
            if (panel.getHasSetDecks()) {
                panel.addDeck();
            }
        }

    }

}
