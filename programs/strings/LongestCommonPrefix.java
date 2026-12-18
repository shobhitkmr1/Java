package strings;

/**
 * Finds the longest common prefix across an array of strings via vertical scanning.
 */
public class LongestCommonPrefix {

    /**
     * Returns the longest shared prefix across all strings in {@code words}.
     */
    public static String findLongestPrefix(String[] words) {
        if (words == null || words.length == 0) {
            return "";
        }
        String first = words[0];
        if (first == null) {
            return "";
        }
        for (int col = 0; col < first.length(); col++) {
            char expected = first.charAt(col);
            for (int row = 1; row < words.length; row++) {
                String candidate = words[row];
                if (candidate == null || col >= candidate.length() || candidate.charAt(col) != expected) {
                    return first.substring(0, col);
                }
            }
        }
        return first;
    }

    public static void main(String[] args) {
        String[] sample = args.length > 0 ? args : new String[]{"flower", "flow", "flight"};
        System.out.println("Longest common prefix: \"" + findLongestPrefix(sample) + "\"");
    }
}
