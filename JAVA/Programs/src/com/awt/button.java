package com.awt;
import java.awt.*;
import java.awt.event.*;

public class button extends Frame implements ActionListener {

    Button btnRed, btnGreen, btnBlue;

    public button() {

        setLayout(new FlowLayout());

        btnRed = new Button("Red");
        btnGreen = new Button("Green");
        btnBlue = new Button("Blue");

        add(btnRed);
        add(btnGreen);
        add(btnBlue);

        // Add action listener
        btnRed.addActionListener(this);
        btnGreen.addActionListener(this);
        btnBlue.addActionListener(this);

        setSize(300, 200);
        setTitle("Button");
        setVisible(true);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String selected = e.getActionCommand();

        if (selected.equals("Red")) {
            setBackground(Color.red);
        } else if (selected.equals("Green")) {
            setBackground(Color.green);
        } else if (selected.equals("Blue")) {
            setBackground(Color.blue);
        }
    }
}
