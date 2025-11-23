package com.awt;

import java.awt.*;
import java.awt.event.*;

public class radio_button extends Frame implements ItemListener {

    Checkbox r1, r2;
    CheckboxGroup cbg;
    Label l1;

    public radio_button() {

        setLayout(new FlowLayout());

        cbg = new CheckboxGroup();

        r1 = new Checkbox("Yes", cbg, false);
        r2 = new Checkbox("No", cbg, false);

        l1 = new Label("");

        add(r1);
        add(r2);
        add(l1);

        r1.addItemListener(this);
        r2.addItemListener(this);

        setSize(300, 180);
        setTitle("Radion Button");
        setVisible(true);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    @Override
    public void itemStateChanged(ItemEvent e) {
        Checkbox selected = cbg.getSelectedCheckbox();
        l1.setText("You selected: " + selected.getLabel());
    }
}
