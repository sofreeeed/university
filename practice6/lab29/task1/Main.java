package ru.mirea.practice6.lab29.task1;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        new Vision().setVisible(true);
        Scanner sc = new Scanner(System.in);

        Map<String, Map<String, Integer>> graph  = new HashMap<>();
        try {
            graph.put("a", new HashMap<>());
            System.out.println("a-b");
            int s = sc.nextInt();
            graph.get("a").put("b", s);
            System.out.println("a-c");
            s = sc.nextInt();
            graph.get("a").put("c", s);
            System.out.println("a-e");
            s = sc.nextInt();
            graph.get("a").put("e", s);
            graph.put("b", new HashMap<>());
            System.out.println("b-d");
            s = sc.nextInt();
            graph.get("b").put("d", s);
            System.out.println("b-e");
            s = sc.nextInt();
            graph.get("b").put("e", s);
            graph.put("c", new HashMap<>());
            System.out.println("c-f");
            s = sc.nextInt();
            graph.get("c").put("f", s);
            graph.put("f", new HashMap<>());
            System.out.println("f-g");
            s = sc.nextInt();
            graph.get("f").put("g", s);
            graph.put("e", new HashMap<>());
            System.out.println("e-f");
            s = sc.nextInt();
            graph.get("e").put("f", s);
            System.out.println("e-d");
            s = sc.nextInt();
            graph.get("e").put("d", s);
            System.out.println("e-g");
            s = sc.nextInt();
            graph.get("e").put("g", s);
            graph.put("d", new HashMap<>());
            System.out.println("d-g");
            s = sc.nextInt();
            graph.get("d").put("g", s);
            graph.put("g", new HashMap<>());
        }catch(Exception e){
            System.out.println("введено не число");
        }

        HashMap<String, Integer> costs = new HashMap<>();
        costs.put("b", graph.get("a").get("b"));
        costs.put("e", graph.get("a").get("e"));
        costs.put("c", graph.get("a").get("c"));
        costs.put("d", Integer.MAX_VALUE);
        costs.put("f", Integer.MAX_VALUE);
        costs.put("g", Integer.MAX_VALUE);

        HashMap<String, String> parents = new HashMap<>();
        parents.put("b","a");
        parents.put("e","a");
        parents.put("c","a");
        parents.put("f",null);
        parents.put("g",null);
        parents.put("d",null);

        List<String> processed = new ArrayList<>();

        String node =  find_lowest_cost_node(costs, processed);
        while(node!=null){
            int cost = costs.get(node);
            Map<String, Integer> neighbors = graph.get(node);
            for(String i: neighbors.keySet()){
                int new_cost = cost+neighbors.get(i);
                if(costs.get(i)>new_cost){
                    costs.put(i, new_cost);
                    parents.put(i,node);
                }
            }
            processed.add(node);
            node =find_lowest_cost_node(costs, processed);
        }

        System.out.println(costs.get("g"));
    }

    public static String find_lowest_cost_node(HashMap<String, Integer> costs, List x){
        int lowest_cost = Integer.MAX_VALUE;
        String lowest_costs_node=null;
        for(String i: costs.keySet()){
            int cost = costs.get(i);
            if(cost<lowest_cost && !x.contains(i)){
                lowest_cost =cost;
                lowest_costs_node = i;
            }
        }
        return lowest_costs_node;
    }
}

