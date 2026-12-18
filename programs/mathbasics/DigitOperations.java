package mathbasics;

/**
 * Performs digit extraction operations: count, sum, and signed integer reversal.
 */
public class DigitOperations {

    /**
     * Returns the number of base-10 digits in {@code n}.
     */
    public static int countDigits(long n) {
        if (n == 0) {
            return 1;
        }
        long val = Math.abs(n);
        int count = 0;
        while (val > 0) {
            count++;
            val /= 10;
        }
        return count;
    }

    /**
     * Returns the sum of decimal digits of {@code n}.
     */
    public static int sumDigits(long n) {
        long val = Math.abs(n);
        int sum = 0;
        while (val > 0) {
            sum += (int) (val % 10);
            val /= 10;
        }
        return sum;
    }

    /**
     * Reverses the digits of {@code n}, throwing on 32-bit signed integer overflow.
     */
    public static int reverseNumber(int n) {
        long reversed = 0;
        int current = n;
        while (current != 0) {
            reversed = reversed * 10 + (current % 10);
            current /= 10;
        }
        if (reversed < Integer.MIN_VALUE || reversed > Integer.MAX_VALUE) {
            throw new ArithmeticException("Reversed value overflows 32-bit int.");
        }
        return (int) reversed;
    }

    public static void main(String[] args) {
        int n = args.length > 0 ? Integer.parseInt(args[0]) : 12345;
        System.out.println("Number: " + n + ", Digits: " + countDigits(n)
                + ", Sum: " + sumDigits(n) + ", Reversed: " + reverseNumber(n));
    }
}
