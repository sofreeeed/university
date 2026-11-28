package ru.mirea.practice7.lab30.part1.task1;

public class Binary_Tree <T extends Comparable<T>>{
    private Node<T> root;

    public Binary_Tree(){
        this.root=null;
    }

    public void add(T x){
        Node<T> nw = new Node(x);
        Node<T> parent = null;
        if(root==null){
            root=nw;

        }
        else{
            Node<T> current = root;
            while(current!=null){
                parent = current;
                if(nw.getData().compareTo(current.getData())>0){
                    current= current.getRight();
                }
                else{
                    current= current.getLeft();
                }
            }
            if(nw.getData().compareTo(parent.getData())>0){
                parent.setRight(nw);
            }
            else parent.setLeft(nw);
        }
    }

    public String rec(Node<T> x){
        if (x == null) {
            return "";
        }
        return rec(x.getLeft()) + x.getData() + " " + rec(x.getRight());
    }

    public void display(){
        System.out.println(rec(root));
        reverse(root);
        System.out.println(rec(root));
    }



    public int height(Node<T> x){
        int h0=0;
        int h1=0;
        if(x==null){
            return 0;
        }
        if(x.getLeft()!=null){
            h0=height(x.getLeft());
        }
        if(x.getRight()!=null){
            h1=height(x.getRight());
        }
        return Math.max(h0,h1)+1;
    }

    public void reverse(Node<T> x){
        Node<T> temp;
        if(x!=null){
            if(x.getRight()!=null && x.getLeft()!=null){
                temp = x.getLeft();
                x.setLeft(x.getRight());
                x.setRight(temp);
                reverse(x.getLeft());
                reverse(x.getRight());
            }
            else if (x.getLeft()!=null && x.getRight()==null) {
                reverse(x.getLeft());
            }
            else if(x.getRight()!=null && x.getLeft()==null){
                reverse(x.getRight());
            }
        }
    }

    public int lookup(Node<T> x, T target){
        if(x==null){
            return 0;
        }
        else{
            if(target==x.getData()){
                return 1;
            }
            else{
                if(target.compareTo(x.getData())>0){
                    return lookup(x.getRight(), target);
                }
                else{
                    return lookup(x.getLeft(), target);
                }
            }
        }
    }

    public int getMaxWeight(Node<T> x){
        int maxWeight=0;
        int weight;
        int h = height(root);
        for(int i=1; i<=h; i++){
            weight = getWidth(x,i);
            if(weight>maxWeight){
                maxWeight=weight;
            }
        }
        return maxWeight;
    }

    public int getWidth(Node<T> x, int level){
        if(x==null){
            return 0;
        }
        if(level==1){
            return 1;
        }
        else{
            return getWidth(x.getLeft(),level-1)+getWidth(x.getRight(), level-1);
        }
    }

    public int size(Node<T> x){
        if(x==null){
            return 0;
        }
        return size(x.getLeft())+1+size(x.getRight());
    }

    public boolean sameTree(Node<T> x, Node<T> y){
        if(x==null && y==null){
            return true;
        }
        else if(x!=null && y!=null){
            return x.getData()==y.getData() && sameTree(x.getLeft(),y.getLeft()) && sameTree(x.getRight(),y.getRight());
        }
        return false;
    }

    public Node<T> getRoot(){
        return root;
    }
}
