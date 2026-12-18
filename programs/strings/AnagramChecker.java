package strings;

import java.util.HashMap;
import java.util.Map;

/**
 * Checks whether two strings are anagrams ignoring spaces and case.
 */
public class AnagramChecker {

    /**
     * Returns true if {@code first} and {@code second} contain identical character frequencies.
     */
    public static boolean areAnagrams(String first, String second) {
        if (first == null || second == null) {
            return false;
        }
        Map<Integer, Integer> counts = new HashMap<>();
        first.codePoints()
                .filter(cp -> !Character.isWhitespace(cp))
                .map(Character::toLowerCase)
                .forEach(cp -> counts.merge(cp, 1, Integer::sum));

        int[] remaining = {counts.values().stream().mapToInt(Integer::intValue).sum()};
        boolean[] mismatch = {false};
        second.codePoints()
                .filter(cp -> !Character.isWhitespace(cp))
                .map(Character::toLowerCase)
                .forEach(cp -> {
                    int freq = counts.getOrDefault(cp, 0);
                    if (freq == 0) {
                        mismatch[0] = true;
                        return;
                    }
                    counts.put(cp, freq - 1);
                    remaining[0]--;
                });

        return !mismatch[0] && remaining[0] == 0;
    }

    public static void main(String[] args) {
        String a = args.length > 0 ? args[0] : "Dormitory";
        String b = args.length > 1 ? args[1] : "Dirty room";
        System.out.println("\"" + a + "\" & \"" + b + "\" are anagrams: " + areAnagrams(a, b));
    }
}
