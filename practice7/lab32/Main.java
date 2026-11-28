package ru.mirea.practice7.lab32;

import java.util.HashSet;

public class Main {
    public static void main(String[] args){
        HashSet<Integer> set = new HashSet<>(10);
        if(set.contains(null)){
            System.out.println(true);
        }
    }
}
