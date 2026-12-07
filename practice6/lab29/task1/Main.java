package ru.mirea.practice6.lab29.task1;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Vision vis =  new Vision();
        vis.setVisible(true);
        int[] a = vis.getWays();

        Map<String, Map<String, Integer>> graph  = new HashMap<>();

            graph.put("a", new HashMap<>());
            graph.get("a").put("b", a[0]);
            graph.get("a").put("c", a[1]);
            graph.get("a").put("e", a[2]);
            graph.put("b", new HashMap<>());
            graph.get("b").put("d", a[3]);
            graph.get("b").put("e", a[4]);
            graph.put("c", new HashMap<>());
            graph.get("c").put("f", a[5]);
            graph.put("f", new HashMap<>());
            graph.get("f").put("g", a[6]);
            graph.put("e", new HashMap<>());
            graph.get("e").put("f", a[7]);
            graph.get("e").put("d", a[8]);
            graph.get("e").put("g", a[9]);
            graph.put("d", new HashMap<>());
            graph.get("d").put("g", a[10]);
            graph.put("g", new HashMap<>());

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

