package ui.buttons;

import javax.swing.JButton;
import javax.swing.JComponent;

import ui.UserOptionsPanel;

public class HitButton extends Button {
    private static final String LABEL = "Hit";

    public HitButton(UserOptionsPanel panel, JComponent jcomp) {
        super(panel, jcomp);
    }

    // MODIFIES: this
    // EFFECTS:  creates new button and adds to jcomp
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
