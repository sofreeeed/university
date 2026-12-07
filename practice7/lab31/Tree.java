package ru.mirea.practice7.lab31;

public class Tree {
    Node root = null;

    private class SplitInfo {
        int midVal;
        Node left;
        Node right;

        SplitInfo(int midVal, Node left, Node right) {
            this.midVal = midVal;
            this.left = left;
            this.right = right;
        }
    }

    public void insert(int val) {
        if (root == null) {
            root = new Node(val);
            return;
        }

        SplitInfo extra = insertRec(root, val);
        if (extra != null) {
            Node newRoot = new Node(extra.midVal);
            newRoot.left = extra.left;
            newRoot.right = extra.right;
            root = newRoot;
        }
    }

    private SplitInfo insertRec(Node node, int val) {
        if (node.isLeaf()) {
            if (node.count == 1) {
                if (val < node.k1) {
                    node.k2 = node.k1;
                    node.k1 = val;
                } else {
                    node.k2 = val;
                }
                node.count = 2;
                return null;
            } else {
                return splitLeaf(node, val);
            }
        }

        if (node.count == 1) {
            if (val < node.k1) {
                SplitInfo extra = insertRec(node.left, val);
                if (extra != null) {
                    node.k2 = node.k1;
                    node.k1 = extra.midVal;
                    node.left = extra.left;
                    node.mid = extra.right;
                    node.count = 2;
                }
            } else {
                SplitInfo extra = insertRec(node.right, val);
                if (extra != null) {
                    node.k2 = extra.midVal;
                    node.mid = extra.left;
                    node.right = extra.right;
                    node.count = 2;
                }
            }
            return null;
        } else {
            if (val < node.k1) {
                SplitInfo extra = insertRec(node.left, val);
                if (extra != null) {
                    return splitInternalLeft(node, extra);
                }
            } else if (val < node.k2) {
                SplitInfo extra = insertRec(node.mid, val);
                if (extra != null) {
                    return splitInternalMid(node, extra);
                }
            } else {
                SplitInfo extra = insertRec(node.right, val);
                if (extra != null) {
                    return splitInternalRight(node, extra);
                }
            }
            return null;
        }
    }

    private SplitInfo splitLeaf(Node node, int val) {
        int a, b, c;
        if (val < node.k1) {
            a = val;
            b = node.k1;
            c = node.k2;
        } else if (val < node.k2) {
            a = node.k1;
            b = val;
            c = node.k2;
        } else {
            a = node.k1;
            b = node.k2;
            c = val;
        }
        return new SplitInfo(b, new Node(a), new Node(c));
    }

    private SplitInfo splitInternalLeft(Node node, SplitInfo extra) {
        Node leftPart = new Node(extra.midVal);
        leftPart.left = extra.left;
        leftPart.right = extra.right;

        Node rightPart = new Node(node.k2);
        rightPart.left = node.mid;
        rightPart.right = node.right;

        return new SplitInfo(node.k1, leftPart, rightPart);
    }

    private SplitInfo splitInternalMid(Node node, SplitInfo extra) {
        Node leftPart = new Node(node.k1);
        leftPart.left = node.left;
        leftPart.right = extra.left;

        Node rightPart = new Node(node.k2);
        rightPart.left = extra.right;
        rightPart.right = node.right;

        return new SplitInfo(extra.midVal, leftPart, rightPart);
    }

    private SplitInfo splitInternalRight(Node node, SplitInfo extra) {
        Node leftPart = new Node(node.k1);
        leftPart.left = node.left;
        leftPart.right = node.mid;

        Node rightPart = new Node(extra.midVal);
        rightPart.left = extra.left;
        rightPart.right = extra.right;

        return new SplitInfo(node.k2, leftPart, rightPart);
    }

    public void display() {
        int h = height(root);
        int cellWidth = 7;

        for (int i = 1; i <= h; i++) {
            int leadingCells = ((int) Math.pow(3, h - i) - 1) / 2;
            int betweenCells = (int) Math.pow(3, h - i) - 1;

            printSpaces(leadingCells * cellWidth);
            printLevel(root, i, betweenCells * cellWidth, cellWidth);
            System.out.println();

            if (i < h) {
                int branchStep = (int) Math.pow(3, h - i - 1);
                int branchLeading = (leadingCells - branchStep) * cellWidth + cellWidth / 2;
                int innerSpaces = branchStep * cellWidth - 1;
                int outerSpaces = (betweenCells - 2 * branchStep) * cellWidth + cellWidth - 1;

                printSpaces(branchLeading);
                printBranches(root, i, innerSpaces, outerSpaces);
                System.out.println();
            }
        }
    }

    private int height(Node node) {
        if (node == null) {
            return 0;
        }
        return 1 + height(node.left);
    }

    private void printLevel(Node node, int level, int betweenSpaces, int cellWidth) {
        if (level == 1) {
            String text = "";
            if (node != null) {
                if (node.count == 1) {
                    text = "[" + node.k1 + "]";
                } else {
                    text = "[" + node.k1 + "," + node.k2 + "]";
                }
            }
            int padLeft = (cellWidth - text.length()) / 2;
            int padRight = cellWidth - text.length() - padLeft;

            printSpaces(padLeft);
            System.out.print(text);
            printSpaces(padRight);
            printSpaces(betweenSpaces);
        } else if (level > 1) {
            Node leftChild = (node != null) ? node.left : null;
            Node midChild = (node != null) ? node.mid : null;
            Node rightChild = (node != null) ? node.right : null;

            printLevel(leftChild, level - 1, betweenSpaces, cellWidth);
            printLevel(midChild, level - 1, betweenSpaces, cellWidth);
            printLevel(rightChild, level - 1, betweenSpaces, cellWidth);
        }
    }

    private void printBranches(Node node, int level, int innerSpaces, int outerSpaces) {
        if (level == 1) {
            if (node != null && node.left != null) {
                System.out.print("/");
            } else {
                System.out.print(" ");
            }

            printSpaces(innerSpaces);

            if (node != null && node.mid != null) {
                System.out.print("|");
            } else {
                System.out.print(" ");
            }

            printSpaces(innerSpaces);

            if (node != null && node.right != null) {
                System.out.print("\\");
            } else {
                System.out.print(" ");
            }

            printSpaces(outerSpaces);
        } else if (level > 1) {
            Node leftChild = (node != null) ? node.left : null;
            Node midChild = (node != null) ? node.mid : null;
            Node rightChild = (node != null) ? node.right : null;

            printBranches(leftChild, level - 1, innerSpaces, outerSpaces);
            printBranches(midChild, level - 1, innerSpaces, outerSpaces);
            printBranches(rightChild, level - 1, innerSpaces, outerSpaces);
        }
    }

    private void printSpaces(int count) {
        for (int i = 0; i < count; i++) {
            System.out.print(" ");
        }
    }

}
