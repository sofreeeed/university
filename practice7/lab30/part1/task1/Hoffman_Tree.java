package ru.mirea.practice7.lab30.part1.task1;

import java.util.PriorityQueue;

public class Hoffman_Tree {
    private HoffmanNode root;

    public Hoffman_Tree() {
        this.root = null;
    }

    public void build(PriorityQueue<HoffmanNode> x) {
        if(x.isEmpty()){
            return;
        }
        if (x.size() > 1) {
            HoffmanNode parent;
            HoffmanNode x1 = x.poll();
            HoffmanNode x2 = x.poll();
            parent = new HoffmanNode(x1.getNum()+x2.getNum());
            if(x1.getNum()>x2.getNum()){
                parent.setLeft(x2);
                parent.setRight(x1);
            }else if(x1.getNum()<x2.getNum()){
                parent.setLeft(x1);
                parent.setRight(x2);
            }
            else{
                parent.setLeft(x2);
                parent.setRight(x1);
            }
            x.add(parent);
            build(x);
        } else root = x.poll();
    }

    public void setCodes(HoffmanNode node, String code) {
        if (node == null) return;
        if (node.getLeft() == null && node.getRight() == null) {
            node.setCode(code);
            System.out.println(node.getCh()+" "+ node.getCode());
            return;
        }
        setCodes(node.getLeft(), code + "1");
        setCodes(node.getRight(), code + "0");
    }

    public void getCodes(PriorityQueue<HoffmanNode> x){
        build(x);
        setCodes(root, "");
    }
}
