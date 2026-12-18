package strings;

/**
 * Checks whether a phrase is a palindrome ignoring punctuation, whitespace, and case.
 */
public class PalindromeString {

    /**
     * Returns true if alphanumeric characters of {@code input} form a palindrome.
     */
    public static boolean isPalindrome(String input) {
        if (input == null) {
            return false;
        }
        int left = 0;
        int right = input.length() - 1;
        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(input.charAt(left))) {
                left++;
            }
            while (left < right && !Character.isLetterOrDigit(input.charAt(right))) {
                right--;
            }
            if (Character.toLowerCase(input.charAt(left)) != Character.toLowerCase(input.charAt(right))) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {
        String phrase = args.length > 0 ? String.join(" ", args) : "A man, a plan, a canal: Panama";
        System.out.println("\"" + phrase + "\" is palindrome: " + isPalindrome(phrase));
    }
}
