package ui.buttons;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComponent;

import ui.BlackJackPanel;

public class LoadButton extends Button {
    private static final String LABEL = "Load";

    public LoadButton(BlackJackPanel panel, JComponent jcomp) {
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
    // EFFECTS:  associate button with new LoadHandler
    @Override
    protected void addListener() {
        button.addActionListener(new LoadHandler());
    }

    private class LoadHandler implements ActionListener {

        // EFFECTS: loads user data
        @Override
        public void actionPerformed(ActionEvent e) {
            panel.load();
        }

    }

}
