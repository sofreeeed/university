package ru.mirea.practice6.lab28.task2;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class Hashmap {

    public Hashmap(){}

    public HashMap<String, String> createMap(){
        HashMap<String, String> map = new HashMap<>();
        map.put("Ivanov","Ivan");
        map.put("Ivano", "Oleg");
        map.put("asdfg", "Oleg");
        map.put("Ilin", "Ivan");
        map.put("QWE", "Dima");
        map.put("sdfghj", "Dima");
        map.put("qwertyu", "Dima");
        map.put("qwerty", "Dimon");

        return map;
    }

    public int getSameLastNameCount(){
        return 0;
    }

    public int getSameFirstNameCount() {
        Set<String> mn = new HashSet<>(createMap().values());
        return createMap().size() - mn.size();
    }
}
