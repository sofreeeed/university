package ru.mirea.practice6.lab28.task1;

import com.sun.source.tree.Tree;

import java.util.*;

public class Main {
    public static void main(String[] args){
        HashSet<String> set = new HashSet<>();
        set.add("apple");
        set.add("orange");
        set.add("qiwi");
        Set<String> hs = new TreeSet<>(set);
        System.out.println(set);
        System.out.println(hs);
        System.out.println();

        HashMap<String, String> hashmap = new HashMap<>();
        hashmap.put("qwe", "qwertyu");
        hashmap.put("fruit", "orange");
        hashmap.put("vegetable", "tomato");
        hashmap.forEach((k,v)-> System.out.println(k+" "+v));
        System.out.println();
        Map<String, String> hm = new TreeMap<>(hashmap);
        hm.forEach((k,v)-> System.out.println(k+" "+v));

    }
}
