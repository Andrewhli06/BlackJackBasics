package ui.buttons;

import javax.swing.JButton;
import javax.swing.JComponent;

import ui.Panel;

public class WithdrawButton extends Button {
    private static final String LABEL = "Withdraw money";

    public WithdrawButton(Panel panel, JComponent jcomp) {
        super(panel, jcomp);
        //TODO Auto-generated constructor stub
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
