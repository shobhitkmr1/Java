package strings;

/**
 * Compresses consecutive repeated characters using run-length encoding,
 * returning the original string when compression does not reduce length.
 */
public class StringCompressor {

    /**
     * Performs basic run-length compression on {@code input}.
     */
    public static String compress(String input) {
        if (input == null || input.length() <= 2) {
            return input == null ? "" : input;
        }
        StringBuilder compressed = new StringBuilder();
        int runLength = 1;
        for (int i = 1; i <= input.length(); i++) {
            if (i < input.length() && input.charAt(i) == input.charAt(i - 1)) {
                runLength++;
            } else {
                compressed.append(input.charAt(i - 1)).append(runLength);
                runLength = 1;
            }
        }
        return compressed.length() < input.length() ? compressed.toString() : input;
    }

    public static void main(String[] args) {
        String input = args.length > 0 ? args[0] : "aabcccccaaa";
        System.out.println(input + " -> " + compress(input));
    }
}
