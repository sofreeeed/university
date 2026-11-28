package ru.mirea.practice6.lab29.task1;

import javax.swing.*;
import java.awt.*;

public class Vision extends JFrame {
    public Vision(){
        setSize(400,500);
        setLayout(new GridLayout(8,8));
        add(new JLabel("A", SwingConstants.CENTER));
        add(new JLabel("B", SwingConstants.CENTER));

//        String task = "C:/Users/leoni/IdeaProjects/lab1/src/ru/mirea/practice6/lab29/task1/ways.jpg";
//        ImageIcon image = new ImageIcon(task);
//        JLabel panel = new JLabel(image);
//        add(panel);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
