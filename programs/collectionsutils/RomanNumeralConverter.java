package collectionsutils;

import java.util.Map;

/**
 * Bidirectional Roman numeral converter supporting standard range [1, 3999].
 */
public class RomanNumeralConverter {

    private static final int[] VALUES = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
    private static final String[] SYMBOLS = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
    private static final Map<Character, Integer> CHAR_MAP = Map.of(
            'I', 1, 'V', 5, 'X', 10, 'L', 50, 'C', 100, 'D', 500, 'M', 1000
    );

    public static String toRoman(int number) {
        if (number < 1 || number > 3999) {
            throw new IllegalArgumentException("Roman numerals require range [1, 3999].");
        }
        StringBuilder sb = new StringBuilder();
        int rem = number;
        for (int i = 0; i < VALUES.length; i++) {
            while (rem >= VALUES[i]) {
                rem -= VALUES[i];
                sb.append(SYMBOLS[i]);
            }
        }
        return sb.toString();
    }

    public static int fromRoman(String roman) {
        if (roman == null || roman.isBlank()) {
            throw new IllegalArgumentException("Roman numeral string cannot be blank.");
        }
        String s = roman.trim().toUpperCase();
        int total = 0;
        for (int i = 0; i < s.length(); i++) {
            Integer cur = CHAR_MAP.get(s.charAt(i));
            if (cur == null) {
                throw new IllegalArgumentException("Invalid Roman symbol: " + s.charAt(i));
            }
            int next = (i + 1 < s.length()) ? CHAR_MAP.getOrDefault(s.charAt(i + 1), 0) : 0;
            if (cur < next) {
                total -= cur;
            } else {
                total += cur;
            }
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.println("1994 -> " + toRoman(1994) + ", MCMXCIV -> " + fromRoman("MCMXCIV"));
    }
}
