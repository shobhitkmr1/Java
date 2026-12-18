package strings;

/**
 * Reverses strings safely across Unicode code points (including surrogate pairs).
 */
public class StringReverser {

    /**
     * Returns the reversed string preserving surrogate pairs cleanly.
     */
    public static String reverse(String input) {
        if (input == null) {
            return null;
        }
        int[] codePoints = input.codePoints().toArray();
        StringBuilder sb = new StringBuilder(input.length());
        for (int i = codePoints.length - 1; i >= 0; i--) {
            sb.appendCodePoint(codePoints[i]);
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        String text = args.length > 0 ? String.join(" ", args) : "Hello Java 21";
        System.out.println("Original: " + text);
        System.out.println("Reversed: " + reverse(text));
    }
}
