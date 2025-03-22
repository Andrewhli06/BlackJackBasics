package ui.buttons;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComponent;

import ui.UserOptionsPanel;

public class SaveButton extends Button {
    private static final String LABEL = "Save";
    private UserOptionsPanel panel;

    public SaveButton(UserOptionsPanel panel, JComponent jcomp) {
        super(panel, jcomp);
        this.panel = panel;
    }

    @Override
    protected void createButton(JComponent jcomp) {
        button = new JButton(LABEL);
        addToJComp(jcomp);
    }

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
