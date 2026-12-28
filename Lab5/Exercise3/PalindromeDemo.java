/**
 * PalindromeDemo.java
 *
 * Name:       Güngör Efe Özkaya
 * Student ID: 220444012
 */

import java.util.Scanner;

public class PalindromeDemo {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String text = input.nextLine();

        Stack stack = new Stack(text.length());
        Queue queue = new Queue(text.length());

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            stack.push(ch);
            queue.enqueue(ch);
        }

        // stack gives the letters from the end, queue gives them from the beginning
        boolean isPalindrome = true;
        while (!queue.isEmpty() && isPalindrome) {
            char stackChar = stack.pop();
            char queueChar = queue.dequeue();
            if (stackChar != queueChar) {
                isPalindrome = false;
            }
        }

        if (isPalindrome) {
            System.out.println("\"" + text + "\" is a palindrome.");
        } else {
            System.out.println("\"" + text + "\" is not a palindrome.");
        }
        input.close();
    }
}
