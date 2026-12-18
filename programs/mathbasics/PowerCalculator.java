package mathbasics;

/**
 * Computes fast binary exponentiation and modular exponentiation in O(log exponent) time.
 */
public class PowerCalculator {

    /**
     * Computes {@code base^exponent} using binary exponentiation.
     */
    public static double fastPow(double base, int exponent) {
        long exp = exponent;
        if (exp < 0) {
            base = 1.0 / base;
            exp = -exp;
        }
        double result = 1.0;
        double current = base;
        while (exp > 0) {
            if ((exp & 1L) == 1L) {
                result *= current;
            }
            current *= current;
            exp >>= 1;
        }
        return result;
    }

    /**
     * Computes {@code (base^exponent) mod modulus} cleanly for non-negative exponents.
     */
    public static long modPow(long base, long exponent, long modulus) {
        if (modulus <= 0 || exponent < 0) {
            throw new IllegalArgumentException("Modulus must be positive and exponent non-negative.");
        }
        if (modulus == 1) {
            return 0;
        }
        long result = 1;
        long b = Math.floorMod(base, modulus);
        long e = exponent;
        while (e > 0) {
            if ((e & 1L) == 1L) {
                result = (result * b) % modulus;
            }
            b = (b * b) % modulus;
            e >>= 1;
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println("2^-3 = " + fastPow(2, -3));
        System.out.println("3^13 mod 7 = " + modPow(3, 13, 7));
    }
}
