package dsa.datastructures.tree;

import java.util.LinkedList;
import java.util.Queue;

public class AVLTree {

    private static class Node {
        int data;
        int height;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.height = 1;
        }
    }

    private Node root;
    private int size;

    private int height(Node node) {
        return node == null ? 0 : node.height;
    }

    private int getBalance(Node node) {
        return node == null ? 0 : height(node.left) - height(node.right);
    }

    private void updateHeight(Node node) {
        node.height = 1 + Math.max(height(node.left), height(node.right));
    }

    private Node rightRotate(Node y) {
        Node x = y.left;
        Node t2 = x.right;

        x.right = y;
        y.left = t2;

        updateHeight(y);
        updateHeight(x);
        return x;
    }

    private Node leftRotate(Node x) {
        Node y = x.right;
        Node t2 = y.left;

        y.left = x;
        x.right = t2;

        updateHeight(x);
        updateHeight(y);
        return y;
    }

    private Node rebalance(Node node) {
        updateHeight(node);
        int balance = getBalance(node);

        if (balance > 1 && getBalance(node.left) >= 0) {
            return rightRotate(node);
        }
        if (balance > 1 && getBalance(node.left) < 0) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }
        if (balance < -1 && getBalance(node.right) <= 0) {
            return leftRotate(node);
        }
        if (balance < -1 && getBalance(node.right) > 0) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }
        return node;
    }

    public void insert(int data) {
        if (!contains(data)) {
            root = insert(root, data);
            size++;
        }
    }

    private Node insert(Node node, int data) {
        if (node == null) {
            return new Node(data);
        }

        if (data < node.data) {
            node.left = insert(node.left, data);
        } else if (data > node.data) {
            node.right = insert(node.right, data);
        } else {
            return node;
        }
        return rebalance(node);
    }

    public void delete(int data) {
        if (contains(data)) {
            root = delete(root, data);
            size--;
        }
    }

    private Node delete(Node node, int data) {
        if (node == null) {
            return null;
        }

        if (data < node.data) {
            node.left = delete(node.left, data);
        } else if (data > node.data) {
            node.right = delete(node.right, data);
        } else {
            if (node.left == null && node.right == null) {
                return null;
            }
            if (node.left == null) {
                return node.right;
            }
            if (node.right == null) {
                return node.left;
            }

            Node successor = findMinNode(node.right);
            node.data = successor.data;
            node.right = delete(node.right, successor.data);
        }
        return rebalance(node);
    }

    public boolean contains(int data) {
        return search(root, data);
    }

    private boolean search(Node node, int data) {
        if (node == null) {
            return false;
        }
        if (data == node.data) {
            return true;
        }
        return data < node.data ? search(node.left, data) : search(node.right, data);
    }

    private Node findMinNode(Node node) {
        if (node == null) {
            return null;
        }
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

    public Integer findMin() {
        Node node = findMinNode(root);
        return node == null ? null : node.data;
    }

    public Integer findMax() {
        if (root == null) {
            return null;
        }

        Node current = root;
        while (current.right != null) {
            current = current.right;
        }
        return current.data;
    }

    public int size() {
        return size;
    }

    public int height() {
        return height(root);
    }

    public boolean isEmpty() {
        return root == null;
    }

    public void inorder() {
        inorder(root);
        System.out.println();
    }

    private void inorder(Node node) {
        if (node == null) {
            return;
        }
        inorder(node.left);
        System.out.print(node.data + " ");
        inorder(node.right);
    }

    public void preorder() {
        preorder(root);
        System.out.println();
    }

    private void preorder(Node node) {
        if (node == null) {
            return;
        }
        System.out.print(node.data + " ");
        preorder(node.left);
        preorder(node.right);
    }

    public void postorder() {
        postorder(root);
        System.out.println();
    }

    private void postorder(Node node) {
        if (node == null) {
            return;
        }
        postorder(node.left);
        postorder(node.right);
        System.out.print(node.data + " ");
    }

    public void levelOrder() {
        if (root == null) {
            System.out.println("Tree is empty");
            return;
        }

        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            Node current = queue.poll();
            System.out.print(current.data + " ");

            if (current.left != null) {
                queue.offer(current.left);
            }
            if (current.right != null) {
                queue.offer(current.right);
            }
        }
        System.out.println();
    }

    public boolean isAVL() {
        return isAVL(root);
    }

    private boolean isAVL(Node node) {
        if (node == null) {
            return true;
        }

        if (Math.abs(getBalance(node)) > 1) {
            return false;
        }
        return isAVL(node.left) && isAVL(node.right);
    }

    public void clear() {
        root = null;
        size = 0;
    }

    public static void main(String[] args) {
        AVLTree tree = new AVLTree();

        int[] values = {10, 20, 30, 40, 50, 25};
        for (int value : values) {
            tree.insert(value);
        }

        System.out.println("Inorder:");
        tree.inorder();

        System.out.println("Preorder:");
        tree.preorder();

        System.out.println("Postorder:");
        tree.postorder();

        System.out.println("Level Order:");
        tree.levelOrder();

        System.out.println("Height: " + tree.height());
        System.out.println("Size: " + tree.size());
        System.out.println("Search 25: " + tree.contains(25));
        System.out.println("Minimum: " + tree.findMin());
        System.out.println("Maximum: " + tree.findMax());
        System.out.println("Is AVL: " + tree.isAVL());

        tree.delete(30);
        System.out.println("\nAfter deleting 30:");
        tree.levelOrder();
        System.out.println("Is AVL: " + tree.isAVL());
    }
}
