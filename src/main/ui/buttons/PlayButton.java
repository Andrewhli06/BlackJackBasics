package ui.buttons;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComponent;

import ui.BlackJackPanel;

public class PlayButton extends Button {
    private static final String LABEL = "Play";

    public PlayButton(BlackJackPanel panel, JComponent jcomp) {
        super(panel, jcomp);
    }

    // MODIFIES: this
    // EFFECTS:  creates new button and adds it to jcomp
    @Override
    protected void createButton(JComponent jcomp) {
        button = new JButton(LABEL);
        addToJComp(jcomp);
    }

    // MODIFIES: this
    // EFFECTS:  associate button with new PlayHandler
    @Override
    protected void addListener() {
        button.addActionListener(new PlayHandler());
    }

    private class PlayHandler implements ActionListener {

        // EFFECTS: changes the buttons to blackjack menu buttons
        @Override
        public void actionPerformed(ActionEvent e) {
            panel.play();
        }
    }

}
