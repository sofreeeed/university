package ru.mirea.practice7.lab31;

public class Node{
    int k1;
    int k2;
    int count = 0;

    Node left;
    Node mid;
    Node right;

    public Node(int k1) {
        this.k1 = k1;
        this.count = 1;
    }

    public boolean isLeaf() {
        return left == null && mid == null && right == null;
    }
}
