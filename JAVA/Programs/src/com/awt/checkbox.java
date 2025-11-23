package com.awt;

import java.awt.*;
import java.awt.event.*;

public class checkbox extends Frame implements ActionListener {

    Checkbox c1, c2, c3, c4;  
    Button b1;                      
    Label l1;                       

    public checkbox() {

        setLayout(new FlowLayout());
        c1 = new Checkbox("C");
        c2 = new Checkbox("C++");
        c3 = new Checkbox("Java");
        c4 = new Checkbox("Python");

        b1 = new Button("Show");
        l1 = new Label("I know languages: ");

        add(c1);
        add(c2);
        add(c3);
        add(c4);
        add(b1);
        add(l1);

        b1.addActionListener(this);

        setSize(350, 200);
        setTitle("Language Selector");
        setVisible(true);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) { dispose(); }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String result = "I know languages: ";

        if (c1.getState()) result += "C ";
        if (c2.getState()) result += "C++ ";
        if (c3.getState()) result += "Java ";
        if (c4.getState()) result += "Python ";

        l1.setText(result);
    }

    public static void main(String[] args) {
        new checkbox();
    }
}
