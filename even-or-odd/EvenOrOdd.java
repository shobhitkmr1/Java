package evenorodd;

import java.math.BigInteger;
import java.util.Scanner;

/**
 * Checks whether an integer of arbitrary precision is even or odd.
 * Supports CLI argument invocation or interactive stdin input.
 */
public class EvenOrOdd {

    private static final BigInteger TWO = BigInteger.valueOf(2);

    /**
     * Returns true when the given BigInteger is divisible by 2.
     *
     * @param value integer to inspect
     * @return true if even, false if odd
     */
    public static boolean isEven(BigInteger value) {
        if (value == null) {
            throw new IllegalArgumentException("Input value cannot be null.");
        }
        return value.mod(TWO).equals(BigInteger.ZERO);
    }

    /**
     * Parses a decimal integer string and returns "Even" or "Odd".
     *
     * @param rawInput decimal string input
     * @return parity classification label
     */
    public static String classify(String rawInput) {
        if (rawInput == null) {
            throw new IllegalArgumentException("Input cannot be blank.");
        }
        String sanitized = rawInput.replace("\uFEFF", "").trim();
        if (sanitized.isEmpty()) {
            throw new IllegalArgumentException("Input cannot be blank.");
        }
        BigInteger value = new BigInteger(sanitized);
        return isEven(value) ? "Even" : "Odd";
    }

    public static void main(String[] args) {
        if (args.length > 0) {
            try {
                String trimmed = args[0].trim();
                System.out.println("The given number " + trimmed + " is " + classify(trimmed));
            } catch (NumberFormatException ex) {
                System.err.println("Invalid integer: '" + args[0] + "'. Please provide a valid whole number.");
                System.exit(1);
            }
            return;
        }

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the number you want to check: ");
            if (!scanner.hasNextLine()) {
                System.err.println("No input provided.");
                return;
            }
            String sanitized = scanner.nextLine().replace("\uFEFF", "").trim();
            try {
                System.out.println("The given number " + sanitized + " is " + classify(sanitized));
            } catch (IllegalArgumentException ex) {
                System.err.println("Invalid integer input: please enter a valid whole number.");
            }
        }
    }
}
