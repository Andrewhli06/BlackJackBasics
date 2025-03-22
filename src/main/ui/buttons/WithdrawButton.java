package ui.buttons;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComponent;

import ui.BlackJackPanel;

public class WithdrawButton extends Button {
    private static final String LABEL = "Withdraw money";

    public WithdrawButton(BlackJackPanel panel, JComponent jcomp) {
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
    // EFFECTS:  associate button with new WithdrawHandler
    @Override
    protected void addListener() {
        button.addActionListener(new WithdrawHandler());
    }

    private class WithdrawHandler implements ActionListener {

        // EFFECTS: allows user to withdraw chips
        @Override
        public void actionPerformed(ActionEvent e) {
            panel.withdraw();
        }

    }

}
