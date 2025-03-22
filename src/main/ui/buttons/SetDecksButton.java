package ui.buttons;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComponent;

import ui.BlackJackPanel;


// Source: CPSC 210 SimpleDrawingPlayer
//         Frameworks largely modified for this application
public class SetDecksButton extends Button {
    private static final String LABEL = "How many decks?";

    public SetDecksButton(BlackJackPanel panel, JComponent jcomp) {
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
    // EFFECTS: associate button with new SetDecksHandler
    @Override
    protected void addListener() {
        button.addActionListener(new SetDecksHandler());
    }

    private class SetDecksHandler implements ActionListener {

        // EFFECTS: allows user to set amount of decks
        @Override
        public void actionPerformed(ActionEvent e) {
            panel.hasSetDecks = true;
            panel.setDecks();
        }
        
    }

}
