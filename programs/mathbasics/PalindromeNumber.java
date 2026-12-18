package mathbasics;

/**
 * Checks whether an integer reads identically forwards and backwards without string allocation.
 */
public class PalindromeNumber {

    /**
     * Returns true if {@code n} is a non-negative numeric palindrome.
     */
    public static boolean isPalindrome(long n) {
        if (n < 0 || (n % 10 == 0 && n != 0)) {
            return false;
        }
        long reversedHalf = 0;
        long remaining = n;
        while (remaining > reversedHalf) {
            reversedHalf = reversedHalf * 10 + (remaining % 10);
            remaining /= 10;
        }
        return remaining == reversedHalf || remaining == reversedHalf / 10;
    }

    public static void main(String[] args) {
        long n = args.length > 0 ? Long.parseLong(args[0]) : 12321L;
        System.out.println(n + " is palindrome: " + isPalindrome(n));
    }
}
