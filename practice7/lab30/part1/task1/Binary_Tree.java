package ru.mirea.practice7.lab30.part1.task1;

public class Binary_Tree <T extends Comparable<T>> {
    private Node<T> root;

    public Binary_Tree() {
        this.root = null;
    }

    public void add(T x) {
        Node<T> nw = new Node(x);
        Node<T> parent = null;
        if (root == null) {
            root = nw;

        } else {
            Node<T> current = root;
            while (current != null) {
                parent = current;
                if (nw.getData().compareTo(current.getData()) > 0) {
                    current = current.getRight();
                } else {
                    current = current.getLeft();
                }
            }
            if (nw.getData().compareTo(parent.getData()) > 0) {
                parent.setRight(nw);
            } else parent.setLeft(nw);
        }
    }


    public void display() {
        int h = height(root);
        for (int i = 1; i <= h; i++) {
            int leadingSpaces = (int) Math.pow(2, h - i + 1) - 1;
            int betweenSpaces = (int) Math.pow(2, h - i + 2) - 1;

            printSpaces(leadingSpaces);
            printLevel(root, i, betweenSpaces);
            System.out.println();

            if (i < h) {
                int branchSpaces = (int) Math.pow(2, h - i) - 1;
                int branchLeading = leadingSpaces - branchSpaces - 1;
                int innerSpaces = branchSpaces * 2 + 1;
                int outerSpaces = betweenSpaces - branchSpaces * 2 - 2;

                printSpaces(branchLeading);
                printBranches(root, i, innerSpaces, outerSpaces);
                System.out.println();
            }
        }
    }

    private void printLevel(Node<T> node, int level, int betweenSpaces) {
        if (level == 1) {
            if (node != null) {
                System.out.print(node.getData());
            } else {
                System.out.print(" ");
            }
            printSpaces(betweenSpaces);
        } else if (level > 1) {
            Node<T> leftChild;
            Node<T> rightChild;

            if (node != null) {
                leftChild = node.getLeft();
                rightChild = node.getRight();
            } else {
                leftChild = null;
                rightChild = null;
            }

            printLevel(leftChild, level - 1, betweenSpaces);
            printLevel(rightChild, level - 1, betweenSpaces);
        }
    }

    private void printBranches(Node<T> node, int level, int innerSpaces, int outerSpaces) {
        if (level == 1) {
            if (node != null && node.getLeft() != null) {
                System.out.print("/");
            } else {
                System.out.print(" ");
            }

            printSpaces(innerSpaces);

            if (node != null && node.getRight() != null) {
                System.out.print("\\");
            } else {
                System.out.print(" ");
            }

            printSpaces(outerSpaces);
        } else if (level > 1) {
            Node<T> leftChild;
            Node<T> rightChild;

            if (node != null) {
                leftChild = node.getLeft();
                rightChild = node.getRight();
            } else {
                leftChild = null;
                rightChild = null;
            }

            printBranches(leftChild, level - 1, innerSpaces, outerSpaces);
            printBranches(rightChild, level - 1, innerSpaces, outerSpaces);
        }
    }

    private void printSpaces(int count) {
        for (int i = 0; i < count; i++) {
            System.out.print(" ");
        }
    }


    public int height(Node<T> x) {
        int h0 = 0;
        int h1 = 0;
        if (x == null) {
            return 0;
        }
        if (x.getLeft() != null) {
            h0 = height(x.getLeft());
        }
        if (x.getRight() != null) {
            h1 = height(x.getRight());
        }
        return Math.max(h0, h1) + 1;
    }

    public void reverse(Node<T> x) {
        Node<T> temp;
        if (x != null) {
            if (x.getRight() != null && x.getLeft() != null) {
                temp = x.getLeft();
                x.setLeft(x.getRight());
                x.setRight(temp);
                reverse(x.getLeft());
                reverse(x.getRight());
            } else if (x.getLeft() != null && x.getRight() == null) {
                reverse(x.getLeft());
            } else if (x.getRight() != null && x.getLeft() == null) {
                reverse(x.getRight());
            }
        }
    }

    public int lookup(Node<T> x, T target) {
        if (x == null) {
            return 0;
        } else {
            if (target == x.getData()) {
                return 1;
            } else {
                if (target.compareTo(x.getData()) > 0) {
                    return lookup(x.getRight(), target);
                } else {
                    return lookup(x.getLeft(), target);
                }
            }
        }
    }

    public int getMaxWeight(Node<T> x) {
        int maxWeight = 0;
        int weight;
        int h = height(root);
        for (int i = 1; i <= h; i++) {
            weight = getWidth(x, i);
            if (weight > maxWeight) {
                maxWeight = weight;
            }
        }
        return maxWeight;
    }

    public int getWidth(Node<T> x, int level) {
        if (x == null) {
            return 0;
        }
        if (level == 1) {
            return 1;
        } else {
            return getWidth(x.getLeft(), level - 1) + getWidth(x.getRight(), level - 1);
        }
    }

    public int size(Node<T> x) {
        if (x == null) {
            return 0;
        }
        return size(x.getLeft()) + 1 + size(x.getRight());
    }

    public boolean sameTree(Node<T> x, Node<T> y) {
        if (x == null && y == null) {
            return true;
        } else if (x != null && y != null) {
            return x.getData() == y.getData() && sameTree(x.getLeft(), y.getLeft()) && sameTree(x.getRight(), y.getRight());
        }
        return false;
    }

    public Node<T> getRoot() {
        return root;
    }

    public boolean delete(T item) {
        Node<T> parent = null;
        Node<T> temp = root;

        while (temp != null && item.compareTo(temp.getData()) != 0) {
            parent = temp;
            if (item.compareTo(temp.getData()) > 0) {
                temp = temp.getRight();
            } else {
                temp = temp.getLeft();
            }
        }

        if (temp == null) {
            return false;
        }

        Node<T> replacement;
        if (temp.getRight() == null) {
            replacement = temp.getLeft();
        } else {
            Node<T> y = temp.getRight();
            if (y.getLeft() == null) {
                y.setLeft(temp.getLeft());
                replacement = y;
            } else {
                Node<T> yParent = y;
                Node<T> x = y.getLeft();
                while (x.getLeft() != null) {
                    yParent = x;
                    x = x.getLeft();
                }
                yParent.setLeft(x.getRight());
                x.setLeft(temp.getLeft());
                x.setRight(temp.getRight());
                replacement = x;
            }
        }

        if (parent == null) {
            root = replacement;
        } else if (parent.getLeft() == temp) {
            parent.setLeft(replacement);
        } else {
            parent.setRight(replacement);
        }

        temp.setLeft(null);
        temp.setRight(null);
        return true;
    }
}