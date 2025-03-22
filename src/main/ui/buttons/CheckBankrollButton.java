package ui.buttons;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComponent;

import ui.BlackJackPanel;

public class CheckBankrollButton extends Button {
    private static final String LABEL = "Check Bankroll";

    public CheckBankrollButton(BlackJackPanel panel, JComponent jcomp) {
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
    // EFFECTS: associate button with new CheckBankrollHandler
    @Override
    protected void addListener() {
        button.addActionListener(new CheckBankrollHandler());
    }

    private class CheckBankrollHandler implements ActionListener {

        // EFFECTS: shows player their chips
        @Override
        public void actionPerformed(ActionEvent e) {
            panel.displayBankroll();
        }
    }
}
