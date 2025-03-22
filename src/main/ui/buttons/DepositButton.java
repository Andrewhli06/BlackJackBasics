package ui.buttons;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComponent;

import ui.BlackJackPanel;

public class DepositButton extends Button {
    private static final String LABEL = "Deposit money";

    public DepositButton(BlackJackPanel panel, JComponent jcomp) {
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
    // EFFECTS:  associate button with new DepositHandler
    @Override
    protected void addListener() {
        button.addActionListener(new DepositHandler());
    }

    private class DepositHandler implements ActionListener {

        // EFFECTS: allows user to deposit money
        @Override
        public void actionPerformed(ActionEvent e) {
            panel.deposit();
        }

    }

}
