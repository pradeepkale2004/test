package com.awt;
import java.awt.*;
import java.awt.event.*;

public class text_view extends Frame implements ActionListener {

    TextField t1;
    Label l1;
    Button btn;

    public text_view() {

        setLayout(new FlowLayout());

        t1 = new TextField(20);
        btn = new Button("View");
        l1 = new Label("");

        add(t1);
        add(btn);
        add(l1);

        btn.addActionListener(this);

        setSize(300, 200);
        setTitle("Text Viewer");
        setVisible(true);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String input = t1.getText();
        l1.setText("You entered: " + input);
    }
}
