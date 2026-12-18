package strings;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/**
 * Computes word frequencies in deterministic encounter order.
 */
public class WordFrequencyCounter {

    /**
     * Returns normalized lowercase word counts from {@code text}.
     */
    public static Map<String, Integer> countWords(String text) {
        Map<String, Integer> freq = new LinkedHashMap<>();
        if (text == null || text.isBlank()) {
            return freq;
        }
        String[] tokens = text.trim().toLowerCase(Locale.ROOT).split("[^\\p{L}\\p{N}]+");
        for (String token : tokens) {
            if (!token.isEmpty()) {
                freq.merge(token, 1, Integer::sum);
            }
        }
        return freq;
    }

    public static void main(String[] args) {
        String sample = args.length > 0 ? String.join(" ", args) : "Java makes clean code, and Java scales well.";
        System.out.println("Word counts: " + countWords(sample));
    }
}
