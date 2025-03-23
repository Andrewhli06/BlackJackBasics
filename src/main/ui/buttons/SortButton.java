package ui.buttons;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComponent;

import ui.BlackJackPanel;

public class SortButton extends Button {
    private static final String LABEL = "Sort chips (from smallest to biggest)";

    public SortButton(BlackJackPanel panel, JComponent jcomp) {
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
    // EFFECTS: associate button with new SortHandler
    @Override
    protected void addListener() {
        button.addActionListener(new SortHandler());
    }

    private class SortHandler implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            panel.sort();
        }

    }

}
