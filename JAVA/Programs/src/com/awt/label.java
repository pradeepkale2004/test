package com.awt;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

class label {

 public static void main(String[] args)
 {

     Frame frame = new Frame("Basic");

     Label label = new Label("Hello World!");


     frame.add(label);

     frame.setSize(500, 500);

     frame.setVisible(true);

     frame.addWindowListener(new WindowAdapter() {
         @Override
         public void windowClosing(WindowEvent e)
         {
             System.exit(0);
         }
     });
 }
}