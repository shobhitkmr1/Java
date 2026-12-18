package mathbasics;

/**
 * Computes Greatest Common Divisor (Euclidean algorithm) and Least Common Multiple.
 */
public class GcdLcmCalculator {

    /**
     * Returns the non-negative GCD of two integers.
     */
    public static long gcd(long a, long b) {
        long x = Math.abs(a);
        long y = Math.abs(b);
        while (y != 0) {
            long tmp = x % y;
            x = y;
            y = tmp;
        }
        return x;
    }

    /**
     * Computes LCM using division-before-multiplication to reduce overflow risk.
     */
    public static long lcm(long a, long b) {
        if (a == 0 || b == 0) {
            return 0;
        }
        return Math.abs((a / gcd(a, b)) * b);
    }

    public static void main(String[] args) {
        long a = args.length > 0 ? Long.parseLong(args[0]) : 48;
        long b = args.length > 1 ? Long.parseLong(args[1]) : 18;
        System.out.println("GCD(" + a + ", " + b + ") = " + gcd(a, b));
        System.out.println("LCM(" + a + ", " + b + ") = " + lcm(a, b));
    }
}
