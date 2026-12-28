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

    public void deleteMiddle() {
        int count = countNodes();
        if (count <= 1) { // empty or one node, list becomes empty
            head = null;
            return;
        }
        int middle = count / 2;

        // stop at the node before the middle
        Node prev = head;
        for (int i = 0; i < middle - 1; i++) {
            prev = prev.next;
        }
        prev.next = prev.next.next; // skip the middle node
    }

    public Node getHead() {
        return head;
    }
}
