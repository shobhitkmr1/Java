package strings;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;

/**
 * Validates balanced parentheses, square brackets, and curly braces using a stack.
 */
public class BalancedBrackets {

    private static final Map<Character, Character> MATCHING_OPEN = Map.of(
            ')', '(',
            ']', '[',
            '}', '{'
    );

    /**
     * Returns true if all delimiters in {@code expr} are properly nested and balanced.
     */
    public static boolean isBalanced(String expr) {
        if (expr == null) {
            return false;
        }
        Deque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < expr.length(); i++) {
            char ch = expr.charAt(i);
            if (ch == '(' || ch == '[' || ch == '{') {
                stack.push(ch);
            } else if (MATCHING_OPEN.containsKey(ch)) {
                if (stack.isEmpty() || !stack.pop().equals(MATCHING_OPEN.get(ch))) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        String expr = args.length > 0 ? args[0] : "{[()()]}";
        System.out.println(expr + " is balanced: " + isBalanced(expr));
    }
}
