public class SplayTree {
    class Node {
        int key;
        Node left;
        Node right;
        Node parent;

        Node(int key) {
            this.key = key;
        }
    }
    private Node root;
    private long operations = 0;

    public void resetOperations() {
        operations = 0;
    }

    public long getOperations() {
        return operations;
    }

    // Левый поворот дерева
    private void rotateLeft(Node x) {
        operations++;
        Node y = x.right;

        if (y == null)
            return;

        x.right = y.left;

        if (y.left != null)
            y.left.parent = x;

        y.parent = x.parent;

        if (x.parent == null) {
            root = y;
        }
        else if (x == x.parent.left) {
            x.parent.left = y;
        }
        else {
            x.parent.right = y;
        }
        y.left = x;
        x.parent = y;
    }

    // Правый поворот дерева
    private void rotateRight(Node x) {
        operations++;
        Node y = x.left;

        if (y == null)
            return;

        x.left = y.right;

        if (y.right != null)
            y.right.parent = x;

        y.parent = x.parent;

        if (x.parent == null) {
            root = y;
        }
        else if (x == x.parent.right) {
            x.parent.right = y;
        }
        else {
            x.parent.left = y;
        }
        y.right = x;
        x.parent = y;
    }

    private void splay(Node x) {
        while (x.parent != null) {
            operations++;

            // Zig
            if (x.parent.parent == null) {
                if (x.parent.left == x) {
                    rotateRight(x.parent);
                } else {
                    rotateLeft(x.parent);
                }
            }

            // Zig-Zig
            else if (x.parent.left == x &&
                    x.parent.parent.left == x.parent) {

                rotateRight(x.parent.parent);
                rotateRight(x.parent);
            }
            else if (x.parent.right == x &&
                    x.parent.parent.right == x.parent) {

                rotateLeft(x.parent.parent);
                rotateLeft(x.parent);
            }

            // Zig-Zag
            else if (x.parent.left == x &&
                    x.parent.parent.right == x.parent) {

                rotateRight(x.parent);
                rotateLeft(x.parent);
            }
            else {
                rotateLeft(x.parent);
                rotateRight(x.parent);
            }
        }
    }

    public void insert(int key) {
        Node z = root;
        Node p = null; // родитель будущего места вставки

        while (z != null) {
            operations++;
            p = z;
            if (key < z.key) {
                z = z.left;
            }
            else if (key > z.key) {
                z = z.right;
            }
            else {
                splay(z);
                return;
            }
        }

        Node node = new Node(key);
        node.parent = p;

        if (p == null) {
            root = node;
        }
        else if (key < p.key) {
            p.left = node;
        }
        else {
            p.right = node;
        }
        splay(node);
    }

    public boolean search(int key) {
        Node z = root;
        Node last = null;
        while (z != null) {
            operations++;
            last = z;
            if (key < z.key) {
                z = z.left;
            }
            else if (key > z.key) {
                z = z.right;
            }
            else {
                splay(z);
                return true;
            }
        }
        if (last != null) {
            splay(last);
        }
        return false;
    }

    private Node findNode(int key) {
        Node z = root;
        while (z != null) {
            operations++;
            if (key < z.key) {
                z = z.left;
            }
            else if (key > z.key) {
                z = z.right;
            }
            else {
                return z;
            }
        }
        return null;
    }

    private Node merge(Node leftTree, Node rightTree) {
        operations++;
        if (leftTree == null) {
            return rightTree;
        }
        if (rightTree == null) {
            return leftTree;
        }
        Node max = leftTree;

        while (max.right != null) {
            operations++;
            max = max.right;
        }

        root = leftTree;
        splay(max);
        max.right = rightTree;
        rightTree.parent = max;
        return max;
    }

    public void delete(int key) {
        Node node = findNode(key);
        if (node == null) {
            return;
        }
        splay(node);

        Node leftTree = node.left;
        Node rightTree = node.right;

        if (leftTree != null)
            leftTree.parent = null;

        if (rightTree != null)
            rightTree.parent = null;

        node.left = null;
        node.right = null;
        root = merge(leftTree, rightTree);
    }
}
