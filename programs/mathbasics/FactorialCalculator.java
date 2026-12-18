package mathbasics;

import java.math.BigInteger;

/**
 * Computes exact arbitrary-precision factorials iteratively to avoid stack overflow.
 */
public class FactorialCalculator {

    /**
     * Computes {@code n!} for non-negative integers.
     */
    public static BigInteger factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Factorial is undefined for negative integers: " + n);
        }
        BigInteger result = BigInteger.ONE;
        for (int i = 2; i <= n; i++) {
            result = result.multiply(BigInteger.valueOf(i));
        }
        return result;
    }

    public static void main(String[] args) {
        int n = args.length > 0 ? Integer.parseInt(args[0]) : 20;
        System.out.println(n + "! = " + factorial(n));
    }
}
