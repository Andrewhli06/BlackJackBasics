package ui.buttons;

import javax.swing.JButton;
import javax.swing.JComponent;

import ui.BlackJackPanel;

public class RemoveDeckButton extends Button {

    private static final String LABEL = "Remove Deck";

    public RemoveDeckButton(BlackJackPanel panel, JComponent jcomp) {
        super(panel, jcomp);
        //TODO Auto-generated constructor stub
    }

    // MODIFIES: this
    // EFFECTS: creates new button and adds it to jcomp
    @Override
    protected void createButton(JComponent jcomp) {
        button = new JButton(LABEL);
        addToJComp(jcomp);
    }

    @Override
    protected void addListener() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'addListener'");
    }

}
