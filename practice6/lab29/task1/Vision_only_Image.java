package ru.mirea.practice6.lab29.task1;

import javax.swing.*;

public class Vision_only_Image extends JFrame {

    public Vision_only_Image(){
        setSize(500,500);
        String task = "C:/Users/leoni/IdeaProjects/lab1/src/ru/mirea/practice6/lab29/task1/ways.jpg";
        ImageIcon image = new ImageIcon(task);
        JLabel panel = new JLabel(image);
        add(panel);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
