/**
 * BinaryTreeOperations.java
 *
 * Name:       Güngör Efe Özkaya
 * Student ID: 220444012
 */

import java.util.Scanner;

public class BinaryTreeOperations {

    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            left = null;
            right = null;
        }
    }

    // smaller values go left, bigger values go right
    public static Node insert(Node root, int value) {
        if (root == null) {
            return new Node(value);
        }
        if (value < root.data) {
            root.left = insert(root.left, value);
        } else if (value > root.data) {
            root.right = insert(root.right, value);
        }
        return root;
    }

    public static int height(Node root) {
        if (root == null) {
            return -1; // so a leaf becomes 0
        }
        int leftHeight = height(root.left);
        int rightHeight = height(root.right);
        return Math.max(leftHeight, rightHeight) + 1;
    }

    // swaps left and right for every node
    public static void interchange(Node root) {
        if (root == null) {
            return;
        }
        Node temp = root.left;
        root.left = root.right;
        root.right = temp;

        interchange(root.left);
        interchange(root.right);
    }

    // Root -> Left -> Right
    public static void preorder(Node root) {
        if (root == null) {
            return;
        }
        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    // Left -> Root -> Right
    public static void inorder(Node root) {
        if (root == null) {
            return;
        }
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    // Left -> Right -> Root
    public static void postorder(Node root) {
        if (root == null) {
            return;
        }
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data + " ");
    }

    private static void printAll(Node root) {
        System.out.print("Preorder: ");
        preorder(root);
        System.out.print("\nInorder: ");
        inorder(root);
        System.out.print("\nPostorder: ");
        postorder(root);
        System.out.println("\nHeight: " + height(root));
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Node root = null;

        System.out.print("Enter number of nodes: ");
        int n = input.nextInt();

        System.out.println("Enter the node values:");
        for (int i = 0; i < n; i++) {
            root = insert(root, input.nextInt());
        }

        System.out.println("\n--- Original Tree ---");
        printAll(root);

        interchange(root);

        System.out.println("\n--- Tree After Interchange ---");
        printAll(root);

        input.close();
    }
}
