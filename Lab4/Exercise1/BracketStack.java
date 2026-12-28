/**
 * BracketStack.java
 *
 * Name:       Güngör Efe Özkaya
 * Student ID: 220444012
 */

public class BracketStack {

    private class Node {
        char data;
        Node next;

        Node(char data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node top;

    public BracketStack() {
        top = null;
    }

    public void push(char value) {
        Node newNode = new Node(value);
        newNode.next = top;
        top = newNode;
    }

    // char can't be null, so '\0' is returned for an empty stack
    public char pop() {
        if (isEmpty()) {
            return '\0';
        }
        char value = top.data;
        top = top.next;
        return value;
    }

    public char peek() {
        if (isEmpty()) {
            return '\0';
        }
        return top.data;
    }

    public boolean isEmpty() {
        return top == null;
    }
}
