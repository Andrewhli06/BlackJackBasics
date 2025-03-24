package ui.buttons;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComponent;

import ui.BlackJackPanel;

public class HitButton extends Button {
    private static final String LABEL = "Hit";

    public HitButton(BlackJackPanel panel, JComponent jcomp) {
        super(panel, jcomp);
    }

    // MODIFIES: this
    // EFFECTS: creates new button and adds to jcomp
    @Override
    protected void createButton(JComponent jcomp) {
        button = new JButton(LABEL);
        addToJComp(jcomp);
    }

    // MODIFIES: this
    // EFFECTS: associate button with new HitHandler
    @Override
    protected void addListener() {
        button.addActionListener(new HitHandler());
    }

    private class HitHandler implements ActionListener {

        // EFFECTS: allows user to hit
        @Override
        public void actionPerformed(ActionEvent e) {
            if (!panel.getHasStood()) {
                panel.hit();
            }
        }

    }

}
