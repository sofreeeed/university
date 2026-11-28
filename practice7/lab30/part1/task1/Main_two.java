package ru.mirea.practice7.lab30.part1.task1;

import java.util.HashMap;
import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Main_two {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s =sc.nextLine();
        if(s.matches("\\w*")){
            HashMap<String, Integer> set = new HashMap<>();
            PriorityQueue<HoffmanNode> queue = new PriorityQueue<>((a, b) -> Integer.compare(a.getNum(), b.getNum()));
            Hoffman_Tree ht = new Hoffman_Tree();
            for(int i=0;i<s.length();i++){
                String x = String.valueOf(s.charAt(i));
                if(!set.containsKey(x)){
                    set.put(x,1);
                }
                else set.put(x, set.get(x)+1);
            }
            set.forEach((k,v)-> queue.add(new HoffmanNode(k.charAt(0),v)));
            ht.getCodes(queue);
        }

    }
}
