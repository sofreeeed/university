package ru.mirea.practice7.lab30.part1.task1;

public class Node<T> {
    private T data;
    private Node left;
    private Node right;

    public Node(T data){
        this.data= data;
        this.left=null;
        this.right=null;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public Node<T> getRight() {
        return right;
    }

    public void setRight(Node<T> right) {
        this.right = right;
    }

    public Node<T> getLeft() {
        return left;
    }

    public void setLeft(Node<T> left) {
        this.left = left;
    }
}
