package ru.mirea.practice6.lab29.task1;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Scanner;

public class Vision extends JFrame {
    private int[] a = new int[11];
    public Vision(){
        setSize(800,500);
        setLayout(new GridLayout(1,2));
        JPanel pan = new JPanel(new GridLayout(8,8,2,2));
        pan.setBackground(Color.BLACK);
        setWays();
        pan.add(new JLabel(""));
        pan.add(new JLabel("A", SwingConstants.CENTER));
        pan.add(new JLabel("B", SwingConstants.CENTER));
        pan.add(new JLabel("C", SwingConstants.CENTER));
        pan.add(new JLabel("D", SwingConstants.CENTER));
        pan.add(new JLabel("E", SwingConstants.CENTER));
        pan.add(new JLabel("F", SwingConstants.CENTER));
        pan.add(new JLabel("G", SwingConstants.CENTER));
        pan.add(new JLabel("A", SwingConstants.CENTER));
        pan.add(new JLabel("", SwingConstants.CENTER));
        pan.add(new JLabel(String.valueOf(a[0]), SwingConstants.CENTER));
        pan.add(new JLabel(String.valueOf(a[1]), SwingConstants.CENTER));
        pan.add(new JLabel(""));
        pan.add(new JLabel(String.valueOf(a[2]), SwingConstants.CENTER));
        pan.add(new JLabel(""));
        pan.add(new JLabel(""));
        pan.add(new JLabel("B", SwingConstants.CENTER));
        pan.add(new JLabel(String.valueOf(a[0]), SwingConstants.CENTER));
        pan.add(new JLabel(""));
        pan.add(new JLabel(""));
        pan.add(new JLabel(String.valueOf(a[3]), SwingConstants.CENTER));
        pan.add(new JLabel(String.valueOf(a[4]), SwingConstants.CENTER));
        pan.add(new JLabel(""));
        pan.add(new JLabel(""));
        pan.add(new JLabel("C", SwingConstants.CENTER));
        pan.add(new JLabel(String.valueOf(a[0]), SwingConstants.CENTER));
        pan.add(new JLabel(""));
        pan.add(new JLabel(""));
        pan.add(new JLabel(""));
        pan.add(new JLabel(""));
        pan.add(new JLabel(String.valueOf(a[5]), SwingConstants.CENTER));
        pan.add(new JLabel(""));
        pan.add(new JLabel("D", SwingConstants.CENTER));
        pan.add(new JLabel(""));
        pan.add(new JLabel(String.valueOf(a[4]), SwingConstants.CENTER));
        pan.add(new JLabel(""));
        pan.add(new JLabel(""));
        pan.add(new JLabel(String.valueOf(a[8]), SwingConstants.CENTER));
        pan.add(new JLabel(""));
        pan.add(new JLabel(String.valueOf(a[10]), SwingConstants.CENTER));
        pan.add(new JLabel("E", SwingConstants.CENTER));
        pan.add(new JLabel(String.valueOf(a[2]), SwingConstants.CENTER));
        pan.add(new JLabel(String.valueOf(a[3]), SwingConstants.CENTER));
        pan.add(new JLabel(""));
        pan.add(new JLabel(String.valueOf(a[8]), SwingConstants.CENTER));
        pan.add(new JLabel(""));
        pan.add(new JLabel(String.valueOf(a[7]), SwingConstants.CENTER));
        pan.add(new JLabel(String.valueOf(a[9]), SwingConstants.CENTER));
        pan.add(new JLabel("F", SwingConstants.CENTER));
        pan.add(new JLabel(""));
        pan.add(new JLabel());
        pan.add(new JLabel(""));
        pan.add(new JLabel(String.valueOf(a[5]), SwingConstants.CENTER));
        pan.add(new JLabel(String.valueOf(a[7]), SwingConstants.CENTER));
        pan.add(new JLabel(""));
        pan.add(new JLabel(String.valueOf(a[6]), SwingConstants.CENTER));
        pan.add(new JLabel("G", SwingConstants.CENTER));
        pan.add(new JLabel(""));
        pan.add(new JLabel(""));
        pan.add(new JLabel(""));
        pan.add(new JLabel(""));
        pan.add(new JLabel(String.valueOf(a[9]), SwingConstants.CENTER));
        pan.add(new JLabel(String.valueOf(a[6]), SwingConstants.CENTER));
        pan.add(new JLabel(String.valueOf(a[10]), SwingConstants.CENTER));
        for (Component comp : pan.getComponents()) {
            comp.setBackground(Color.WHITE);
            if (comp instanceof JComponent) {
                ((JComponent) comp).setOpaque(true);
            }
        }
        add(pan);
        String task = "C:/Users/leoni/IdeaProjects/lab1/src/ru/mirea/practice6/lab29/task1/ways.jpg";
        ImageIcon image = new ImageIcon(task);
        JLabel panel = new JLabel(image);
        add(panel);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void setWays(){
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("a-b");
            int s = sc.nextInt();
            a[0] = s;
            System.out.println("a-c");
            s = sc.nextInt();
            a[1] = s;
            System.out.println("a-e");
            s = sc.nextInt();
            a[2] = s;
            System.out.println("b-d");
            s = sc.nextInt();
            a[3] = s;
            System.out.println("b-e");
            s = sc.nextInt();
            a[4] = s;
            System.out.println("c-f");
            s = sc.nextInt();
            a[5] = s;
            System.out.println("f-g");
            s = sc.nextInt();
            a[6] = s;
            System.out.println("e-f");
            s = sc.nextInt();
            a[7] = s;
            System.out.println("e-d");
            s = sc.nextInt();
            a[8] = s;
            System.out.println("e-g");
            s = sc.nextInt();
            a[9] = s;
            System.out.println("d-g");
            s = sc.nextInt();
            a[10] = s;
        }catch(Exception e){
            System.out.println("введено не число");
        }
    }
    
    public int[] getWays(){
        return a;
    }
}
