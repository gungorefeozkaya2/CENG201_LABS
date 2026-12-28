/**
 * QueueUsingArrayDemo.java
 *
 * Name:       Güngör Efe Özkaya
 * Student ID: 220444012
 */

public class QueueUsingArrayDemo {

    public static void main(String[] args) {

        String[] students = {
            "Ali", "Ayse", "Mehmet", "Zeynep", "Ahmet",
            "Elif", "Mustafa", "Fatma", "Can", "Ece",
            "Burak", "Deniz", "Emre", "Selin", "Mert",
            "Ceren", "Kerem", "Dilan", "Onur", "Seda"
        };

        Queue<String> queue = new Queue<>(10);
        for (int i = 0; i < 10; i++) {
            queue.enqueue(students[i]);
        }

        System.out.println("Original Queue: " + queue);
        System.out.println("Queue Size: " + queue.size());
        System.out.println("First Student: " + queue.peek());

        System.out.println("\nRemoving three students:");
        for (int i = 0; i < 3; i++) {
            System.out.println("Removed: " + queue.dequeue());
        }

        System.out.println("\nQueue After Removal: " + queue);
        System.out.println("Final Queue Size: " + queue.size());

        // QUESTION: why does this give an error?
        // queue.enqueue(students[11]);
        //
        // ANSWER: count is 7 so isFull() is false, but rear is already 9.
        // rear++ makes it 10 and the array only goes up to 9, so we get
        // ArrayIndexOutOfBoundsException. The empty places are at the beginning.
        // We can use a circular queue: rear = (rear + 1) % items.length
        // (front has to move the same way, and toString has to use % too)
    }
}
