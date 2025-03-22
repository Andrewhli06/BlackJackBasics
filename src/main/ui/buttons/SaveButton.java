package ui.buttons;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComponent;

import ui.BlackJackPanel;

public class SaveButton extends Button {
    private static final String LABEL = "Save";

    public SaveButton(BlackJackPanel panel, JComponent jcomp) {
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
    // EFFECTS:  associate button with new SaveHandler
    @Override
    protected void addListener() {
        button.addActionListener(new SaveHandler());
    }

    private class SaveHandler implements ActionListener {

        // EFFECTS: saves data for user
        @Override
        public void actionPerformed(ActionEvent e) {
            panel.save();
        }

    }

}
