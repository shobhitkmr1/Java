package strings;

/**
 * Counts vowels, consonants, digits, and whitespace characters in a string.
 */
public class VowelConsonantCounter {

    public record TextStats(int vowels, int consonants, int digits, int whitespace) {}

    private static boolean isVowel(char c) {
        return "aeiou".indexOf(Character.toLowerCase(c)) >= 0;
    }

    /**
     * Analyzes character classes in {@code input}.
     */
    public static TextStats analyze(String input) {
        if (input == null) {
            return new TextStats(0, 0, 0, 0);
        }
        int vowels = 0;
        int consonants = 0;
        int digits = 0;
        int whitespace = 0;

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            if (Character.isLetter(ch)) {
                if (isVowel(ch)) {
                    vowels++;
                } else {
                    consonants++;
                }
            } else if (Character.isDigit(ch)) {
                digits++;
            } else if (Character.isWhitespace(ch)) {
                whitespace++;
            }
        }
        return new TextStats(vowels, consonants, digits, whitespace);
    }

    public static void main(String[] args) {
        String text = args.length > 0 ? String.join(" ", args) : "Java 21 LTS!";
        System.out.println(text + " -> " + analyze(text));
    }
}
