package ui.buttons;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComponent;

import ui.Panel;

public class SaveButton extends Button {
    private static final String LABEL = "Save";

    public SaveButton(Panel panel, JComponent jcomp) {
        super(panel, jcomp);
    }

    @Override
    protected void createButton(JComponent jcomp) {
        button = new JButton(LABEL);
        addToJComp(jcomp);
    }

    @Override
    protected void addListener() {
        button.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("working");
            }
            
        });
    }

}
