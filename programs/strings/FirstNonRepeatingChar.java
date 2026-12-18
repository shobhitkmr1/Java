package strings;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Finds the first character in a string that appears exactly once in O(n) time.
 */
public class FirstNonRepeatingChar {

    /**
     * Returns an Optional containing the first non-repeating character, or empty if none exists.
     */
    public static Optional<Character> findFirstUnique(String input) {
        if (input == null || input.isEmpty()) {
            return Optional.empty();
        }
        Map<Character, Integer> counts = new LinkedHashMap<>();
        for (int i = 0; i < input.length(); i++) {
            counts.merge(input.charAt(i), 1, Integer::sum);
        }
        for (Map.Entry<Character, Integer> entry : counts.entrySet()) {
            if (entry.getValue() == 1) {
                return Optional.of(entry.getKey());
            }
        }
        return Optional.empty();
    }

    public static void main(String[] args) {
        String input = args.length > 0 ? args[0] : "swiss";
        System.out.println("First unique in \"" + input + "\": " + findFirstUnique(input).orElse(null));
    }
}
