package ui.buttons;

import javax.swing.JButton;
import javax.swing.JComponent;

import ui.UserOptionsPanel;

public class StandButton extends Button {
    private static final String LABEL = "Stand";

    public StandButton(UserOptionsPanel panel, JComponent jcomp) {
        super(panel, jcomp);
    }

    @Override
    protected void createButton(JComponent jcomp) {
        button = new JButton(LABEL);
        addToJComp(jcomp);
    }

    @Override
    protected void addListener() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'addListener'");
    }

}
