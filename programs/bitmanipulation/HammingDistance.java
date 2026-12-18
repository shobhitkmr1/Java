package bitmanipulation;

/**
 * Computes Hamming distance (number of differing bit positions) between two integers.
 */
public class HammingDistance {

    /**
     * Returns the count of bit positions where {@code a} and {@code b} differ.
     */
    public static int distance(int a, int b) {
        return Integer.bitCount(a ^ b);
    }

    public static void main(String[] args) {
        System.out.println("Hamming distance(1, 4): " + distance(1, 4));
    }
}
