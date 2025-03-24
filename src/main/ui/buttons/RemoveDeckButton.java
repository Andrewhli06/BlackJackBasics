package ui.buttons;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComponent;

import ui.BlackJackPanel;

// Source: CPSC 210 SimpleDrawingPlayer
//         Frameworks largely modified for this application
public class RemoveDeckButton extends Button {

    private static final String LABEL = "Remove Deck";

    public RemoveDeckButton(BlackJackPanel panel, JComponent jcomp) {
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
    // EFFECTS: associate button with new RemoveDeckHandler
    @Override
    protected void addListener() {
        button.addActionListener(new RemoveDeckHandler());
    }

    private class RemoveDeckHandler implements ActionListener {

        // EFFECTS: allows user to remove deck
        @Override
        public void actionPerformed(ActionEvent e) {
            if (panel.getHasSetDecks()) {
                panel.removeDeck();
            }
        }

    }

}
