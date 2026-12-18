package mathbasics;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

/**
 * Generates Fibonacci numbers and sequences in O(n) time without recursion overhead.
 */
public class FibonacciGenerator {

    /**
     * Returns the {@code n}-th Fibonacci number (0-indexed: F(0)=0, F(1)=1).
     */
    public static BigInteger nth(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Index cannot be negative: " + n);
        }
        if (n <= 1) {
            return BigInteger.valueOf(n);
        }
        BigInteger prev = BigInteger.ZERO;
        BigInteger curr = BigInteger.ONE;
        for (int i = 2; i <= n; i++) {
            BigInteger next = prev.add(curr);
            prev = curr;
            curr = next;
        }
        return curr;
    }

    /**
     * Generates the first {@code count} Fibonacci numbers.
     */
    public static List<BigInteger> sequence(int count) {
        if (count < 0) {
            throw new IllegalArgumentException("Count cannot be negative: " + count);
        }
        List<BigInteger> result = new ArrayList<>(count);
        for (int i = 0; i < count; i++) {
            result.add(nth(i));
        }
        return result;
    }

    public static void main(String[] args) {
        int count = args.length > 0 ? Integer.parseInt(args[0]) : 10;
        System.out.println("First " + count + " Fibonacci numbers: " + sequence(count));
    }
}
