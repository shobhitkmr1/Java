package collectionsutils;

/**
 * Validates decimal and scientific-notation numeric strings in a single linear pass.
 */
public class ValidNumberParser {

    public static boolean isNumber(String input) {
        if (input == null) {
            return false;
        }
        String s = input.trim();
        if (s.isEmpty()) {
            return false;
        }
        boolean seenDigit = false;
        boolean seenDot = false;
        boolean seenExp = false;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (Character.isDigit(ch)) {
                seenDigit = true;
            } else if (ch == '+' || ch == '-') {
                if (i > 0 && s.charAt(i - 1) != 'e' && s.charAt(i - 1) != 'E') {
                    return false;
                }
            } else if (ch == '.') {
                if (seenDot || seenExp) {
                    return false;
                }
                seenDot = true;
            } else if (ch == 'e' || ch == 'E') {
                if (seenExp || !seenDigit) {
                    return false;
                }
                seenExp = true;
                seenDigit = false;
            } else {
                return false;
            }
        }
        return seenDigit;
    }

    public static void main(String[] args) {
        System.out.println("\"-123.45e+6\" valid: " + isNumber("-123.45e+6"));
        System.out.println("\"1e\" valid: " + isNumber("1e"));
    }
}
