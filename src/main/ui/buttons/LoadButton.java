package ui.buttons;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComponent;

import ui.UserOptionsPanel;

public class LoadButton extends Button {
    private static final String LABEL = "Load";
    private UserOptionsPanel panel;

    public LoadButton(UserOptionsPanel panel, JComponent jcomp) {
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
