package ui.buttons;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComponent;

import ui.BlackJackPanel;

public class QuitButton extends Button {
    private static final String LABEL = "Quit";

    public QuitButton(BlackJackPanel panel, JComponent jcomp) {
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
    // EFFECTS: associate button with new QuitHandler
    @Override
    protected void addListener() {
        button.addActionListener(new QuitHandler());
    }

    private class QuitHandler implements ActionListener {

        // EFFECTS: allows user to quit current screen
        @Override
        public void actionPerformed(ActionEvent e) {
            panel.quit();
        }

    }
}
