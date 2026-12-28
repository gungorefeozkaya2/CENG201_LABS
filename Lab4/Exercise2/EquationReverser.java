/**
 * EquationReverser.java
 *
 * Name:       Güngör Efe Özkaya
 * Student ID: 220444012
 */

public class EquationReverser {

    // static because it doesn't use any object fields,
    // so we can call it without creating an EquationReverser object
    public static String reverseEquation(String equation) {
        TokenStack stack = new TokenStack();
        int i = 0;

        while (i < equation.length()) {
            char current = equation.charAt(i);
            if (Character.isDigit(current)) {
                int start = i;
                while (i < equation.length() && Character.isDigit(equation.charAt(i))) {
                    i++;
                }
                stack.push(equation.substring(start, i)); // whole number as one item
            } else {
                stack.push(String.valueOf(current));
                i++;
            }
        }

        StringBuilder result = new StringBuilder();
        while (!stack.isEmpty()) {
            result.append(stack.pop());
        }
        return result.toString();
    }
}
