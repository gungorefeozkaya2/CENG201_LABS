/**
 * StudentDoublyList.java
 *
 * Name:       Güngör Efe Özkaya
 * Student ID: 220444012
 */

public class StudentDoublyList {

    class Node {
        Student data;
        Node next;
        Node prev;

        Node(Student data) {
            this.data = data;
        }
    }

    Node head;
    Node tail;

    public void insertEnd(Student student) {
        Node newNode = new Node(student);
        if (head == null) {
            head = newNode;
            tail = newNode;
            return;
        }
        newNode.prev = tail;
        tail.next = newNode;
        tail = newNode;
    }

    public Student search(int studentId) {
        Node current = head;
        while (current != null) {
            if (current.data.studentId == studentId) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    public boolean updateGrade(int studentId, int newGrade) {
        Student student = search(studentId);
        if (student == null) {
            return false;
        }
        student.grade = newGrade;
        return true;
    }

    public boolean delete(int studentId) {
        Node current = head;
        while (current != null && current.data.studentId != studentId) {
            current = current.next;
        }
        if (current == null) {
            return false;
        }

        if (current == head) {
            head = current.next;
        } else {
            current.prev.next = current.next;
        }

        if (current == tail) {
            tail = current.prev;
        } else {
            current.next.prev = current.prev;
        }
        return true;
    }

    public void displayForward() {
        Node current = head;
        System.out.println("\nStudent Records (Forward):");
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    public void displayBackward() {
        Node current = tail;
        System.out.println("\nStudent Records (Backward):");
        while (current != null) {
            System.out.println(current.data);
            current = current.prev;
        }
    }

    // finds the smallest grade in the rest of the list and swaps it with current
    public void selectionSort() {
        Node current = head;
        while (current != null) {
            Node min = current;
            Node search = current.next;
            while (search != null) {
                if (search.data.grade < min.data.grade) {
                    min = search;
                }
                search = search.next;
            }
            swapData(current, min);
            current = current.next;
        }
    }

    // moves every student back until the one before has a smaller or equal grade
    public void insertionSort() {
        if (head == null) {
            return;
        }
        Node current = head.next;
        while (current != null) {
            Node temp = current;
            while (temp.prev != null && temp.prev.data.grade > temp.data.grade) {
                swapData(temp, temp.prev);
                temp = temp.prev;
            }
            current = current.next;
        }
    }

    private void swapData(Node a, Node b) {
        Student temp = a.data;
        a.data = b.data;
        b.data = temp;
    }
}
