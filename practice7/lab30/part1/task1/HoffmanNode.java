package ru.mirea.practice7.lab30.part1.task1;

public class HoffmanNode {
    private HoffmanNode left;
    private HoffmanNode right;
    private char ch;
    private int count;
    private int num;
    private String Code;

    public HoffmanNode(char ch, int count){
        this.ch=ch;
        this.count=count;
        left=null;
        right=null;
        Code=null;
    }
    public HoffmanNode(int num){
        this.num= num;
        left=null;
        right=null;
    }

    public HoffmanNode getLeft() {
        return left;
    }



    public void setLeft(HoffmanNode left) {
        this.left = left;
    }

    public char getCh() {
        return ch;
    }

    public void setCh(char ch) {
        this.ch = ch;
    }

    public HoffmanNode getRight() {
        return right;
    }

    public void setRight(HoffmanNode right) {
        this.right = right;
    }

    public int getNum() {
        return count;
    }

    public void setCode(String code){
        this.Code=code;
    }

    public String getCode(){
        return Code;
    }
    public void setCount(int count) {
        this.count = count;
    }




    public String toString(){
        return getCh() +" "+getCode();
    }
}
