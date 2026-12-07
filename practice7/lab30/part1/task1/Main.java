package ru.mirea.practice7.lab30.part1.task1;

public class Main {
    public static void main(String[] args){
        Binary_Tree<Integer> tree = new Binary_Tree<>();
        Binary_Tree<Integer> tree1 = new Binary_Tree<>();
        System.out.println(tree.sameTree(tree.getRoot(),tree1.getRoot()));
        System.out.println(tree1.height(tree1.getRoot()));
        tree.add(3);
        System.out.println(tree.sameTree(tree.getRoot(),tree1.getRoot()));
        tree.add(5);
        tree.add(4);
        tree.add(1);
        tree.add(0);
        tree.add(6);
        tree.add(2);
        tree.add(9);
        tree.add(8);
        tree.add(10);
        tree.display();
        tree.delete(9);
        tree.add(-1);
        System.out.println(tree.getMaxWeight(tree.getRoot()));
        System.out.println(tree.size(tree.getRoot()));
        System.out.println(tree.lookup(tree.getRoot(), 1));
        tree.display();
        System.out.println(tree.height(tree.getRoot()));
        System.out.println(tree.lookup(tree.getRoot(), 1));
    }
}
