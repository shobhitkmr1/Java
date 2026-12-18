package strings;

import java.util.Locale;

/**
 * Normalizes whitespace and converts phrases to Title Case.
 */
public class TitleCaseFormatter {

    /**
     * Formats {@code input} with capitalized word starts and single spaces between words.
     */
    public static String toTitleCase(String input) {
        if (input == null || input.isBlank()) {
            return "";
        }
        String[] words = input.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < words.length; i++) {
            String w = words[i].toLowerCase(Locale.ROOT);
            if (!w.isEmpty()) {
                sb.append(Character.toUpperCase(w.charAt(0))).append(w.substring(1));
                if (i < words.length - 1) {
                    sb.append(' ');
                }
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        String input = args.length > 0 ? String.join(" ", args) : "  clean   java   architecture ";
        System.out.println("Title Case: \"" + toTitleCase(input) + "\"");
    }
}
