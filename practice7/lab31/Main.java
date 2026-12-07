package ru.mirea.practice7.lab31;

import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Tree tree = new Tree();

        Scanner sc = new Scanner(System.in);
        System.out.println("Введите число, если хотите выйти - введите " + "выйти");
        String s = sc.nextLine();
        if (s.equals("выйти")) {
            System.out.println("дерево не создано");
        } else {
            tree.insert(Integer.parseInt(s));
            while (true) {
                System.out.println("Введите число, если хотите выйти - введите " + "выйти");
                s = sc.nextLine();
                if (s.equals("выйти")) {
                    break;
                } else {
                    tree.insert(Integer.parseInt(s));
                }
            }
            tree.display();

        }
    }
}
