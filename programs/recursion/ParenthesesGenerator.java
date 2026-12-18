package recursion;

import java.util.ArrayList;
import java.util.List;

/**
 * Generates all well-formed combinations of n pairs of parentheses using backtracking.
 */
public class ParenthesesGenerator {

    /**
     * Returns all valid balanced parentheses strings of {@code pairs} pairs.
     */
    public static List<String> generate(int pairs) {
        if (pairs < 0) {
            throw new IllegalArgumentException("Pairs count cannot be negative.");
        }
        List<String> result = new ArrayList<>();
        backtrack(new StringBuilder(), 0, 0, pairs, result);
        return result;
    }

    private static void backtrack(StringBuilder sb, int open, int close, int max, List<String> result) {
        if (sb.length() == max * 2) {
            result.add(sb.toString());
            return;
        }
        if (open < max) {
            sb.append('(');
            backtrack(sb, open + 1, close, max, result);
            sb.deleteCharAt(sb.length() - 1);
        }
        if (close < open) {
            sb.append(')');
            backtrack(sb, open, close + 1, max, result);
            sb.deleteCharAt(sb.length() - 1);
        }
    }

    public static void main(String[] args) {
        int n = args.length > 0 ? Integer.parseInt(args[0]) : 3;
        System.out.println("Valid pairs (" + n + "): " + generate(n));
    }
}
