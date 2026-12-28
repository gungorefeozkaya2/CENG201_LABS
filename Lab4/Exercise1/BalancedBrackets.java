/**
 * BalancedBrackets.java
 *
 * Name:       Güngör Efe Özkaya
 * Student ID: 220444012
 */

public class BalancedBrackets {

    public static boolean isBalanced(String s) {
        BracketStack stack = new BracketStack();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else if (c == ')' || c == ']' || c == '}') {
                if (stack.isEmpty()) { // nothing to match with
                    return false;
                }
                char opening = stack.pop();
                if (!isMatchingPair(opening, c)) {
                    return false;
                }
            }
            // letters are skipped
        }
        return stack.isEmpty(); // false if an opening bracket is left
    }

    private static boolean isMatchingPair(char opening, char closing) {
        if (opening == '(' && closing == ')') return true;
        if (opening == '[' && closing == ']') return true;
        if (opening == '{' && closing == '}') return true;
        return false;
    }
}
