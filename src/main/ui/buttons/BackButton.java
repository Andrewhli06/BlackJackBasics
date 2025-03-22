package ui.buttons;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComponent;

import ui.BlackJackPanel;

public class BackButton extends Button {
    private static final String LABEL = "Back";

    public BackButton(BlackJackPanel panel, JComponent jcomp) {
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
    // EFFECTS: associate button with new BackHandler
    @Override
    protected void addListener() {
        button.addActionListener(new BackHandler());
    }

    private class BackHandler implements ActionListener {

        // EFFECTS: allows user to go back to previous screen
        @Override
        public void actionPerformed(ActionEvent e) {
            panel.back();
        }

    }
}
