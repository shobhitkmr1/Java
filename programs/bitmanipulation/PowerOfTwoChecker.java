package bitmanipulation;

/**
 * Checks powers of two and powers of four in O(1) using bitwise identities.
 */
public class PowerOfTwoChecker {

    public static boolean isPowerOfTwo(long n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    public static boolean isPowerOfFour(int n) {
        return n > 0 && (n & (n - 1)) == 0 && (n & 0x55555555) != 0;
    }

    public static void main(String[] args) {
        System.out.println("16 pow2=" + isPowerOfTwo(16) + ", pow4=" + isPowerOfFour(16));
        System.out.println("8 pow2=" + isPowerOfTwo(8) + ", pow4=" + isPowerOfFour(8));
    }
}
