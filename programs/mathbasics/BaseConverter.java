package mathbasics;

/**
 * Converts integers between decimal and bases 2..16.
 */
public class BaseConverter {

    private static final String DIGITS = "0123456789ABCDEF";

    /**
     * Converts a decimal integer to the specified radix (2..16).
     */
    public static String toBase(int decimal, int radix) {
        if (radix < 2 || radix > 16) {
            throw new IllegalArgumentException("Radix must be between 2 and 16.");
        }
        if (decimal == 0) {
            return "0";
        }
        boolean negative = decimal < 0;
        long value = Math.abs((long) decimal);
        StringBuilder sb = new StringBuilder();
        while (value > 0) {
            sb.append(DIGITS.charAt((int) (value % radix)));
            value /= radix;
        }
        if (negative) {
            sb.append('-');
        }
        return sb.reverse().toString();
    }

    /**
     * Parses a binary string into a decimal integer.
     */
    public static int fromBinary(String binary) {
        if (binary == null || binary.trim().isEmpty()) {
            throw new IllegalArgumentException("Binary string cannot be blank.");
        }
        return Integer.parseInt(binary.trim(), 2);
    }

    public static void main(String[] args) {
        int value = args.length > 0 ? Integer.parseInt(args[0]) : 255;
        System.out.println(value + " -> Binary: " + toBase(value, 2)
                + ", Octal: " + toBase(value, 8)
                + ", Hex: " + toBase(value, 16));
    }
}
