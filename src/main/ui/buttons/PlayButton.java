package ui.buttons;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComponent;

import ui.UserOptionsPanel;

public class PlayButton extends Button {
    private static final String LABEL = "Play";
    private UserOptionsPanel panel;

    public PlayButton(UserOptionsPanel panel, JComponent jcomp) {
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
        button.addActionListener(new PlayHandler());
    }

    private class PlayHandler implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            panel.play();
        }
    }

}
