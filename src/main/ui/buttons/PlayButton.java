package ui.buttons;

import javax.swing.JButton;
import javax.swing.JComponent;

import ui.Panel;

public class PlayButton extends Button {
    private static final String LABEL = "Play";

    public PlayButton(Panel panel, JComponent jcomp) {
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
