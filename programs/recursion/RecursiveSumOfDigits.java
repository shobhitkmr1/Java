package recursion;

/**
 * Computes digit sum and digital root recursively.
 */
public class RecursiveSumOfDigits {

    /**
     * Recursively sums the base-10 digits of {@code n}.
     */
    public static int sumDigits(long n) {
        long abs = Math.abs(n);
        if (abs < 10) {
            return (int) abs;
        }
        return (int) (abs % 10) + sumDigits(abs / 10);
    }

    /**
     * Recursively reduces {@code n} until a single digit remains (digital root).
     */
    public static int digitalRoot(long n) {
        long abs = Math.abs(n);
        if (abs < 10) {
            return (int) abs;
        }
        return digitalRoot(sumDigits(abs));
    }

    public static void main(String[] args) {
        long n = args.length > 0 ? Long.parseLong(args[0]) : 9875L;
        System.out.println("Sum: " + sumDigits(n) + ", Digital root: " + digitalRoot(n));
    }
}
