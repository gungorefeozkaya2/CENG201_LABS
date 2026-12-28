/**
 * Main.java
 *
 * Name:       Güngör Efe Özkaya
 * Student ID: 220444012
 */

public class Main {

    public static void main(String[] args) {

        StudentQueue waitingQueue = new StudentQueue();
        StudentDoublyList studentList = new StudentDoublyList();

        Student[] students = {
            new Student(24444001, "Ali", 0),
            new Student(24444002, "Ayse", 0),
            new Student(24444003, "Mehmet", 0),
            new Student(24444004, "Zeynep", 0),
            new Student(24444005, "Can", 0)
        };

        for (Student s : students) {
            studentList.insertEnd(s);
            waitingQueue.enqueue(s);
        }
        waitingQueue.display();

        System.out.println("\n--- Grading Assignments ---");
        int[] grades = {80, 95, 65};
        for (int grade : grades) {
            Student s = waitingQueue.dequeue();
            studentList.updateGrade(s.studentId, grade);
            System.out.println(s.name + " graded: " + grade);
        }
        waitingQueue.display();

        System.out.println("\n--- Search Student ---");
        Student found = studentList.search(24444004);
        if (found != null) {
            System.out.println("Student found: " + found);
        } else {
            System.out.println("Student not found.");
        }

        System.out.println("\n--- Delete Student ---");
        if (studentList.delete(24444005)) {
            System.out.println("Student 24444005 deleted successfully.");
        }
        studentList.displayForward();

        System.out.println("\n--- Selection Sort Result ---");
        studentList.selectionSort();
        studentList.displayForward();

        System.out.println("\n--- Insertion Sort Result ---");
        studentList.insertionSort();
        studentList.displayForward();
    }
}
