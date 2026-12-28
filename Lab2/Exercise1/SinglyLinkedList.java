/**
 * SinglyLinkedList.java
 *
 * Name:       Güngör Efe Özkaya
 * Student ID: 220444012
 */

public class SinglyLinkedList {

    private Node head;

    public SinglyLinkedList() {
        head = null;
    }

    // adds to the end
    public void add(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    public void display() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " --> ");
            current = current.next;
        }
        System.out.println("NULL");
    }

    private int countNodes() {
        int count = 0;
        Node current = head;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }

    // for even number of nodes count / 2 gives the second middle
    public Node findMiddle() {
        int middle = countNodes() / 2;
        Node current = head;
        for (int i = 0; i < middle; i++) {
            current = current.next;
        }
        return current;
    }

    public Node getHead() {
        return head;
    }
}
