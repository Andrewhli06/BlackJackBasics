package ui.buttons;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComponent;

import ui.BlackJackPanel;

public class StandButton extends Button {
    private static final String LABEL = "Stand";

    public StandButton(BlackJackPanel panel, JComponent jcomp) {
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
    // EFFECTS:  associate button with new StandHandler
    @Override
    protected void addListener() {
        button.addActionListener(new StandHandler());
    }

    private class StandHandler implements ActionListener {

        // EFFECTS: allows user to stand
        @Override
        public void actionPerformed(ActionEvent e) {
            if (!panel.getHasStood()) {
                panel.stand();
            }
        }

    }

}
