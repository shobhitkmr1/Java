package recursion;

/**
 * Checks whether a string is a palindrome recursively using two-pointer bounds.
 */
public class RecursivePalindrome {

    /**
     * Returns true if {@code input} reads identically forwards and backwards (case-sensitive exact match).
     */
    public static boolean isPalindrome(String input) {
        if (input == null) {
            return false;
        }
        return checkRange(input, 0, input.length() - 1);
    }

    private static boolean checkRange(String s, int left, int right) {
        if (left >= right) {
            return true;
        }
        if (s.charAt(left) != s.charAt(right)) {
            return false;
        }
        return checkRange(s, left + 1, right - 1);
    }

    public static void main(String[] args) {
        String s = args.length > 0 ? args[0] : "racecar";
        System.out.println(s + " is palindrome: " + isPalindrome(s));
    }
}
